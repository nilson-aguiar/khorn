package io.nilsonaguiar.khorn.core

import io.nilsonaguiar.khorn.BackupInfo
import io.nilsonaguiar.khorn.PVCInfo
import org.springframework.stereotype.Component

@Component
class ListBackupsUseCase(
    private val listSnapshotsUseCase: ListSnapshotsUseCase,
) {
    /**
     * List all backups (which are also VolumeSnapshots in Longhorn)
     */
    fun execute(
        pvcInfo: PVCInfo,
        namespace: String,
    ): List<BackupInfo> {
        // In Longhorn, backups are also VolumeSnapshots but may have different labels
        // For now, we'll treat all snapshots as potential backups as per original service
        return listSnapshotsUseCase.execute(pvcInfo, namespace).map { snapshot ->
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
}
