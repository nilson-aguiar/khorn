package io.nilsonaguiar.khorn.core

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import io.fabric8.kubernetes.api.model.PersistentVolumeClaim
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimBuilder
import io.fabric8.kubernetes.api.model.Quantity
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.dsl.base.CustomResourceDefinitionContext
import io.nilsonaguiar.khorn.BackupInfo
import io.nilsonaguiar.khorn.NamespaceInfo
import io.nilsonaguiar.khorn.PVCInfo
import io.nilsonaguiar.khorn.SnapshotInfo
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class LonghornService(
    private val k8sClient: KubernetesClient,
) {
    private val logger = LoggerFactory.getLogger(LonghornService::class.java)
    private val objectMapper = jacksonObjectMapper()

    // VolumeSnapshot CRD context (v1 - try first)
    private val volumeSnapshotContextV1 =
        CustomResourceDefinitionContext
            .Builder()
            .withVersion("v1")
            .withScope("Namespaced")
            .withGroup("snapshot.storage.k8s.io")
            .withPlural("volumesnapshots")
            .withName("volumesnapshots.snapshot.storage.k8s.io")
            .withKind("VolumeSnapshot")
            .build()

    // VolumeSnapshot CRD context (v1beta1 - fallback for older clusters)
    private val volumeSnapshotContextV1Beta1 =
        CustomResourceDefinitionContext
            .Builder()
            .withVersion("v1beta1")
            .withScope("Namespaced")
            .withGroup("snapshot.storage.k8s.io")
            .withPlural("volumesnapshots")
            .withName("volumesnapshots.snapshot.storage.k8s.io")
            .withKind("VolumeSnapshot")
            .build()

    private val longhornSnapshotContextV1 =
        CustomResourceDefinitionContext
            .Builder()
            .withVersion("longhorn.io/v1beta2")
            .withScope("Namespaced")
            .withGroup("longhorn.io")
            .withPlural("snapshots")
            .withName("snapshots.longhorn.io")
            .withKind("Snapshot")
            .build()

    /**
     * List all PVCs in the cluster
     */
    fun listPVCs(namespace: String? = null): List<PVCInfo> =
        try {
            val pvcs =
                if (namespace != null) {
                    k8sClient
                        .persistentVolumeClaims()
                        .inNamespace(namespace)
                        .list()
                        .items
                } else {
                    k8sClient
                        .persistentVolumeClaims()
                        .inAnyNamespace()
                        .list()
                        .items
                }

            val snapshotsByVolume = listSnapshots().groupBy { snapshot ->
                val spec = getFromSnapshotMap(snapshot, "spec") as? Map<*, *>
                spec?.get("volume") as? String
            }.mapValues { it.value.size }

            pvcs.map { pvc ->
                PVCInfo(
                    name = pvc.metadata.name,
                    namespace = pvc.metadata.namespace,
                    volumeName = pvc.spec.volumeName,
                    storageClass = pvc.spec.storageClassName,
                    size =
                        pvc.spec.resources.requests["storage"]
                            ?.toString(),
                    status = pvc.status.phase,
                    creationTimestamp = (pvc.metadata.creationTimestamp)?.let { 
                        try { Instant.parse(it) } catch (_: Exception) { null }
                    },
                    snapshots = snapshotsByVolume[pvc.spec.volumeName] ?: 0
                )
            }
        } catch (e: Exception) {
            logger.error("Failed to list PVCs", e)
            emptyList()
        }

    /**
     * Get a value from a snapshot map - Fabric8 may put spec/metadata/status in additionalProperties
     */
    private fun getFromSnapshotMap(
        snapshot: Map<*, *>,
        key: String,
    ): Any? = snapshot[key] ?: (snapshot["additionalProperties"] as? Map<*, *>)?.get(key)

    /**
     * List VolumeSnapshot items for a given CRD context (v1 or v1beta1)
     */
    private fun listVolumeSnapshotsRaw(
        context: CustomResourceDefinitionContext,
        namespace: String,
    ): List<Map<*, *>> =
        try {
            val list =
                k8sClient
                    .genericKubernetesResources(context)
                    .inNamespace(namespace)
                    .list()
            list.items.map { objectMapper.convertValue(it, Map::class.java) }
        } catch (e: Exception) {
            logger.debug("Failed to list VolumeSnapshots with ${context.version}: ${e.message}")
            emptyList()
        }

    /**
     * List VolumeSnapshot items for a given CRD context (v1 or v1beta1)
     */
    private fun listSnapshots(): List<Map<*, *>> =
        try {
            val list =
                k8sClient
                    .genericKubernetesResources(longhornSnapshotContextV1)
                    .inAnyNamespace()
                    .list()
            list.items.map { objectMapper.convertValue(it, Map::class.java) }
        } catch (e: Exception) {
            logger.debug("Failed to list Snapshots with ${longhornSnapshotContextV1.version}: ${e.message}")
            emptyList()
        }

    /**
     * List all snapshots for a specific PVC
     */
    fun listSnapshotsForPVC(
        pvcInfo: PVCInfo,
        namespace: String,
    ): List<SnapshotInfo> {
        return try {
            val items = listSnapshots()

            items
                .filter { snapshot ->
                    val spec = getFromSnapshotMap(snapshot, "spec") as? Map<*, *>
                    val volume = spec?.get("volume") as? String
                    volume == pvcInfo.volumeName
                }.mapNotNull { snapshot ->
                    try {
                        val metadata = getFromSnapshotMap(snapshot, "metadata") as? Map<*, *> ?: return@mapNotNull null
                        val status = getFromSnapshotMap(snapshot, "status") as? Map<*, *>

                        val name = metadata["name"] as? String ?: return@mapNotNull null
                        val ns = metadata["namespace"] as? String ?: namespace
                        val creationTimestamp =
                            (metadata["creationTimestamp"] as? String)?.let {
                                try {
                                    Instant.parse(it)
                                } catch (_: Exception) {
                                    null
                                }
                            }

                        val readyToUse = (status?.get("readyToUse") as? Boolean) ?: false
                        val restoreSize = status?.get("restoreSize") as? String
                        val volumeSnapshotContentName = status?.get("boundVolumeSnapshotContentName") as? String

                        SnapshotInfo(
                            name = name,
                            namespace = ns,
                            pvcName = pvcInfo.name,
                            creationTimestamp = creationTimestamp,
                            readyToUse = readyToUse,
                            restoreSize = restoreSize,
                            volumeSnapshotContentName = volumeSnapshotContentName,
                        )
                    } catch (e: Exception) {
                        logger.warn("Failed to parse snapshot: ${getFromSnapshotMap(snapshot, "metadata")}", e)
                        null
                    }
                }
        } catch (e: Exception) {
            logger.error("Failed to list snapshots for PVC $pvcInfo in namespace $namespace", e)
            emptyList()
        }
    }

    /**
     * List all backups (which are also VolumeSnapshots in Longhorn)
     * Note: Longhorn backups are typically stored as VolumeSnapshots with specific labels
     */
    fun listBackupsForPVC(
        pvcInfo: PVCInfo,
        namespace: String,
    ): List<BackupInfo> {
        // In Longhorn, backups are also VolumeSnapshots but may have different labels
        // For now, we'll treat all snapshots as potential backups
        // You can enhance this by checking Longhorn-specific labels or API
        return listSnapshotsForPVC(pvcInfo, namespace).map { snapshot ->
            BackupInfo(
                name = snapshot.name,
                namespace = snapshot.namespace,
                pvcName = snapshot.pvcName,
                creationTimestamp = snapshot.creationTimestamp,
                readyToUse = snapshot.readyToUse,
                size = snapshot.restoreSize,
                volumeSnapshotContentName = snapshot.volumeSnapshotContentName,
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
        newPVCSize: String? = null,
    ): Boolean =
        try {
            // Get the snapshot (try v1 first, then v1beta1 for older clusters)
            val snapshotResource =
                try {
                    k8sClient
                        .genericKubernetesResources(volumeSnapshotContextV1)
                        .inNamespace(namespace)
                        .withName(snapshotName)
                        .get()
                } catch (_: Exception) {
                    k8sClient
                        .genericKubernetesResources(volumeSnapshotContextV1Beta1)
                        .inNamespace(namespace)
                        .withName(snapshotName)
                        .get()
                }
            val snapshot = objectMapper.convertValue(snapshotResource, Map::class.java)

            val spec = getFromSnapshotMap(snapshot, "spec") as? Map<*, *> ?: throw Exception("Missing spec in snapshot")
            val source = spec["source"] as? Map<*, *> ?: throw Exception("Missing source in snapshot spec")
            val originalPVCName =
                source["persistentVolumeClaimName"] as? String ?: throw Exception("Missing persistentVolumeClaimName in snapshot source")

            // Get original PVC to copy its spec
            val originalPVC =
                k8sClient
                    .persistentVolumeClaims()
                    .inNamespace(namespace)
                    .withName(originalPVCName)
                    .get()

            // Determine size - use provided size or restoreSize from snapshot, or original PVC size
            val status = getFromSnapshotMap(snapshot, "status") as? Map<*, *>
            val restoreSizeStr =
                newPVCSize ?: status?.get("restoreSize") as? String
                    ?: originalPVC.spec.resources.requests["storage"]
                        ?.toString()
                    ?: "1Gi"
            val restoreSize = Quantity(restoreSizeStr)

            // Create new PVC from snapshot
            val newPVC: PersistentVolumeClaim =
                PersistentVolumeClaimBuilder()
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

            k8sClient
                .persistentVolumeClaims()
                .inNamespace(namespace)
                .resource(newPVC)
                .create()

            logger.info("Created PVC $newPVCName from snapshot $snapshotName")
            true
        } catch (e: Exception) {
            logger.error("Failed to restore snapshot $snapshotName", e)
            false
        }

    /**
     * Get namespaces with PVC counts
     */
    fun listNamespacesInfo(): List<NamespaceInfo> {
        return try {
            val namespaces = k8sClient.namespaces().list().items.map { it.metadata.name }
            val pvcsByNamespace = k8sClient.persistentVolumeClaims().inAnyNamespace().list().items
                .groupBy { it.metadata.namespace }
                .mapValues { it.value.size }
            
            namespaces.map { ns ->
                NamespaceInfo(name = ns, pvcCount = pvcsByNamespace[ns] ?: 0)
            }
        } catch (e: Exception) {
            logger.error("Failed to list namespaces info", e)
            emptyList()
        }
    }

    /**
     * Get namespaces in the cluster
     */
    fun listNamespaces(): List<String> =
        try {
            k8sClient
                .namespaces()
                .list()
                .items
                .map { it.metadata.name }
        } catch (e: Exception) {
            logger.error("Failed to list namespaces", e)
            emptyList()
        }
}
