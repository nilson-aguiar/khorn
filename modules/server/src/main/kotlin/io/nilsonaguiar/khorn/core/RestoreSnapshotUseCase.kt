package io.nilsonaguiar.khorn.core

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import io.fabric8.kubernetes.api.model.PersistentVolumeClaim
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimBuilder
import io.fabric8.kubernetes.api.model.Quantity
import io.fabric8.kubernetes.client.KubernetesClient
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class RestoreSnapshotUseCase(
    private val k8sClient: KubernetesClient,
    private val longhornInfrastructureService: LonghornInfrastructureService,
) {
    private val logger = LoggerFactory.getLogger(RestoreSnapshotUseCase::class.java)
    private val objectMapper = jacksonObjectMapper()

    /**
     * Restore a snapshot/backup by creating a new PVC from it
     */
    fun execute(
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
                        .genericKubernetesResources(longhornInfrastructureService.volumeSnapshotContextV1)
                        .inNamespace(namespace)
                        .withName(snapshotName)
                        .get()
                } catch (_: Exception) {
                    k8sClient
                        .genericKubernetesResources(longhornInfrastructureService.volumeSnapshotContextV1Beta1)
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

    private fun getFromSnapshotMap(
        snapshot: Map<*, *>,
        key: String,
    ): Any? = snapshot[key] ?: (snapshot["additionalProperties"] as? Map<*, *>)?.get(key)
}
