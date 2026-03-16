package io.nilsonaguiar.khorn.core

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import io.fabric8.kubernetes.client.KubernetesClient
import io.nilsonaguiar.khorn.PVCInfo
import io.nilsonaguiar.khorn.SnapshotInfo
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class ListSnapshotsUseCase(
    private val k8sClient: KubernetesClient,
    private val longhornInfrastructureService: LonghornInfrastructureService,
) {
    private val logger = LoggerFactory.getLogger(ListSnapshotsUseCase::class.java)
    private val objectMapper = jacksonObjectMapper()

    /**
     * List all snapshots for a specific PVC
     */
    fun execute(
        pvcInfo: PVCInfo,
        namespace: String,
    ): List<SnapshotInfo> {
        val allSnapshots = listAllSnapshotsRaw()

        return allSnapshots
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
    }

    /**
     * List all snapshots in the cluster (raw maps)
     */
    fun listAllSnapshotsRaw(): List<Map<*, *>> =
        try {
            val list =
                k8sClient
                    .genericKubernetesResources(longhornInfrastructureService.longhornSnapshotContextV1)
                    .inAnyNamespace()
                    .list()
            list.items.map { objectMapper.convertValue(it, Map::class.java) }
        } catch (e: Exception) {
            logger.debug("Failed to list Snapshots with ${longhornInfrastructureService.longhornSnapshotContextV1.version}: ${e.message}")
            emptyList()
        }

    private fun getFromSnapshotMap(
        snapshot: Map<*, *>,
        key: String,
    ): Any? = snapshot[key] ?: (snapshot["additionalProperties"] as? Map<*, *>)?.get(key)
}
