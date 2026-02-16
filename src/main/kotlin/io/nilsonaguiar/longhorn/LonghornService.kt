package io.nilsonaguiar.longhorn

import io.fabric8.kubernetes.api.model.PersistentVolumeClaim
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimBuilder
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.dsl.base.CustomResourceDefinitionContext
import org.slf4j.LoggerFactory
import java.time.Instant
import java.time.format.DateTimeFormatter

class LonghornService(private val k8sClient: KubernetesClient) {
    private val logger = LoggerFactory.getLogger(LonghornService::class.java)
    
    // VolumeSnapshot CRD context
    private val volumeSnapshotContext = CustomResourceDefinitionContext.builder()
        .withVersion("v1")
        .withScope("Namespaced")
        .withGroup("snapshot.storage.k8s.io")
        .withPlural("volumesnapshots")
        .withName("volumesnapshot")
        .build()
    
    // VolumeSnapshotContent CRD context
    private val volumeSnapshotContentContext = CustomResourceDefinitionContext.builder()
        .withVersion("v1")
        .withScope("Cluster")
        .withGroup("snapshot.storage.k8s.io")
        .withPlural("volumesnapshotcontents")
        .withName("volumesnapshotcontent")
        .build()
    
    /**
     * List all PVCs in the cluster
     */
    fun listPVCs(namespace: String? = null): List<PVCInfo> {
        return try {
            val pvcs = if (namespace != null) {
                k8sClient.persistentVolumeClaims().inNamespace(namespace).list().items
            } else {
                k8sClient.persistentVolumeClaims().inAnyNamespace().list().items
            }
            
            pvcs.map { pvc ->
                PVCInfo(
                    name = pvc.metadata.name,
                    namespace = pvc.metadata.namespace,
                    storageClass = pvc.spec.storageClassName,
                    size = pvc.spec.resources.requests["storage"]?.toString(),
                    status = pvc.status.phase
                )
            }
        } catch (e: Exception) {
            logger.error("Failed to list PVCs", e)
            emptyList()
        }
    }
    
    /**
     * List all snapshots for a specific PVC
     */
    fun listSnapshotsForPVC(pvcName: String, namespace: String): List<SnapshotInfo> {
        return try {
            val snapshots = k8sClient.customResource(volumeSnapshotContext)
                .inNamespace(namespace)
                .list() as Map<String, Any>
            
            val items = (snapshots["items"] as? List<Map<String, Any>>) ?: emptyList()
            
            items
                .filter { snapshot ->
                    val spec = snapshot["spec"] as? Map<String, Any>
                    val source = spec?.get("source") as? Map<String, Any>
                    val persistentVolumeClaimName = source?.get("persistentVolumeClaimName") as? String
                    persistentVolumeClaimName == pvcName
                }
                .mapNotNull { snapshot ->
                    try {
                        val metadata = snapshot["metadata"] as Map<String, Any>
                        val spec = snapshot["spec"] as Map<String, Any>
                        val status = snapshot["status"] as? Map<String, Any>
                        
                        val name = metadata["name"] as String
                        val ns = metadata["namespace"] as String
                        val creationTimestamp = (metadata["creationTimestamp"] as? String)?.let {
                            Instant.parse(it)
                        }
                        
                        val readyToUse = (status?.get("readyToUse") as? Boolean) ?: false
                        val restoreSize = status?.get("restoreSize") as? String
                        val volumeSnapshotContentName = status?.get("boundVolumeSnapshotContentName") as? String
                        
                        SnapshotInfo(
                            name = name,
                            namespace = ns,
                            pvcName = pvcName,
                            creationTimestamp = creationTimestamp,
                            readyToUse = readyToUse,
                            restoreSize = restoreSize,
                            volumeSnapshotContentName = volumeSnapshotContentName
                        )
                    } catch (e: Exception) {
                        logger.warn("Failed to parse snapshot: ${snapshot["metadata"]}", e)
                        null
                    }
                }
        } catch (e: Exception) {
            logger.error("Failed to list snapshots for PVC $pvcName in namespace $namespace", e)
            emptyList()
        }
    }
    
    /**
     * List all backups (which are also VolumeSnapshots in Longhorn)
     * Note: Longhorn backups are typically stored as VolumeSnapshots with specific labels
     */
    fun listBackupsForPVC(pvcName: String, namespace: String): List<BackupInfo> {
        // In Longhorn, backups are also VolumeSnapshots but may have different labels
        // For now, we'll treat all snapshots as potential backups
        // You can enhance this by checking Longhorn-specific labels or API
        return listSnapshotsForPVC(pvcName, namespace).map { snapshot ->
            BackupInfo(
                name = snapshot.name,
                namespace = snapshot.namespace,
                pvcName = snapshot.pvcName,
                creationTimestamp = snapshot.creationTimestamp,
                readyToUse = snapshot.readyToUse,
                size = snapshot.restoreSize,
                volumeSnapshotContentName = snapshot.volumeSnapshotContentName
            )
        }
    }
    
    /**
     * Restore a snapshot/backup by creating a new PVC from it
     */
    fun restoreSnapshot(
        snapshotName: String,
        namespace: String,
        newPVCName: String,
        newPVCSize: String? = null
    ): Boolean {
        return try {
            // Get the snapshot
            val snapshot = k8sClient.customResource(volumeSnapshotContext)
                .inNamespace(namespace)
                .withName(snapshotName)
                .get() as Map<String, Any>
            
            val spec = snapshot["spec"] as Map<String, Any>
            val source = spec["source"] as Map<String, Any>
            val originalPVCName = source["persistentVolumeClaimName"] as String
            
            // Get original PVC to copy its spec
            val originalPVC = k8sClient.persistentVolumeClaims()
                .inNamespace(namespace)
                .withName(originalPVCName)
                .get()
            
            // Determine size - use provided size or restoreSize from snapshot, or original PVC size
            val status = snapshot["status"] as? Map<String, Any>
            val restoreSize = newPVCSize ?: status?.get("restoreSize") as? String
                ?: originalPVC.spec.resources.requests["storage"]?.toString()
            
            // Create new PVC from snapshot
            val newPVC: PersistentVolumeClaim = PersistentVolumeClaimBuilder()
                .withNewMetadata()
                    .withName(newPVCName)
                    .withNamespace(namespace)
                .endMetadata()
                .withNewSpec()
                    .withAccessModes(originalPVC.spec.accessModes)
                    .withStorageClassName(originalPVC.spec.storageClassName)
                    .withNewResources()
                        .addToRequests("storage", restoreSize)
                    .endResources()
                    .withNewDataSource()
                        .withName(snapshotName)
                        .withKind("VolumeSnapshot")
                        .withApiGroup("snapshot.storage.k8s.io")
                    .endDataSource()
                .endSpec()
                .build()
            
            k8sClient.persistentVolumeClaims()
                .inNamespace(namespace)
                .create(newPVC)
            
            logger.info("Created PVC $newPVCName from snapshot $snapshotName")
            true
        } catch (e: Exception) {
            logger.error("Failed to restore snapshot $snapshotName", e)
            false
        }
    }
    
    /**
     * Get namespaces in the cluster
     */
    fun listNamespaces(): List<String> {
        return try {
            k8sClient.namespaces().list().items.map { it.metadata.name }
        } catch (e: Exception) {
            logger.error("Failed to list namespaces", e)
            emptyList()
        }
    }
}

