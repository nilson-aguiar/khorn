package io.nilsonaguiar.longhorn

import java.time.Instant

data class SnapshotInfo(
    val name: String,
    val namespace: String,
    val pvcName: String,
    val creationTimestamp: Instant?,
    val readyToUse: Boolean,
    val restoreSize: String?,
    val volumeSnapshotContentName: String?
)

data class BackupInfo(
    val name: String,
    val namespace: String,
    val pvcName: String,
    val creationTimestamp: Instant?,
    val readyToUse: Boolean,
    val size: String?,
    val volumeSnapshotContentName: String?
)

data class PVCInfo(
    val name: String,
    val namespace: String,
    val storageClass: String?,
    val size: String?,
    val status: String?
)

