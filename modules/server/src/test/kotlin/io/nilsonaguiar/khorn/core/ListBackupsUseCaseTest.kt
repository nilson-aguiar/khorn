package io.nilsonaguiar.khorn.core

import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import io.nilsonaguiar.khorn.PVCInfo
import io.nilsonaguiar.khorn.SnapshotInfo
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import java.time.Instant

@SpringBootTest
class ListBackupsUseCaseTest {
    @Autowired
    lateinit var listBackupsUseCase: ListBackupsUseCase

    @MockkBean
    lateinit var listSnapshotsUseCase: ListSnapshotsUseCase

    @Test
    fun `should list backups for a PVC`() {
        // Given
        val pvcInfo =
            PVCInfo(
                name = "pvc-1",
                namespace = "ns-1",
                volumeName = "vol-1",
                storageClass = "longhorn",
                size = "1Gi",
                status = "Bound",
            )

        val snapshot =
            SnapshotInfo(
                name = "snap-1",
                namespace = "ns-1",
                pvcName = "pvc-1",
                creationTimestamp = Instant.now(),
                readyToUse = true,
                restoreSize = "1Gi",
                volumeSnapshotContentName = "content-1",
            )

        every { listSnapshotsUseCase.execute(pvcInfo, "ns-1") } returns listOf(snapshot)

        // When
        val result = listBackupsUseCase.execute(pvcInfo, "ns-1")

        // Then
        assertThat(result).hasSize(1)
        assertThat(result[0].name).isEqualTo("snap-1")
    }
}
