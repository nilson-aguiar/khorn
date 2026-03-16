package io.nilsonaguiar.khorn.core

import io.nilsonaguiar.khorn.PVCInfo
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class ListPVCsUseCase(
    private val longhornResourceRepository: LonghornResourceRepository,
    private val listSnapshotsUseCase: ListSnapshotsUseCase,
) {
    private val logger = LoggerFactory.getLogger(ListPVCsUseCase::class.java)

    fun execute(namespace: String? = null): List<PVCInfo> =
        try {
            val pvcs = longhornResourceRepository.listPVCs(namespace)

            val snapshotsByVolume =
                listSnapshotsUseCase
                    .listAllSnapshotsRaw()
                    .groupBy { snapshot ->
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
                    creationTimestamp =
                        (pvc.metadata.creationTimestamp)?.let {
                            try {
                                Instant.parse(it)
                            } catch (_: Exception) {
                                null
                            }
                        },
                    snapshots = snapshotsByVolume[pvc.spec.volumeName] ?: 0,
                )
            }
        } catch (e: Exception) {
            logger.error("Failed to execute ListPVCsUseCase", e)
            emptyList()
        }

    private fun getFromSnapshotMap(
        snapshot: Map<*, *>,
        key: String,
    ): Any? = snapshot[key] ?: (snapshot["additionalProperties"] as? Map<*, *>)?.get(key)
}
