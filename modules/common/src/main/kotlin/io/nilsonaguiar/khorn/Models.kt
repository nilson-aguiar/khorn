package io.nilsonaguiar.khorn

import java.time.Instant

interface Restoreable

data class SnapshotInfo(
    val name: String,
    val namespace: String,
    val pvcName: String,
    val creationTimestamp: Instant?,
    val readyToUse: Boolean,
    val restoreSize: String?,
    val volumeSnapshotContentName: String?,
) : Restoreable

data class BackupInfo(
    val name: String,
    val namespace: String,
    val pvcName: String,
    val creationTimestamp: Instant?,
    val readyToUse: Boolean,
    val size: String?,
    val volumeSnapshotContentName: String?,
) : Restoreable

data class PVCInfo(
    val name: String,
    val namespace: String,
    val volumeName: String,
    val storageClass: String?,
    val size: String?,
    val status: String?,
)
