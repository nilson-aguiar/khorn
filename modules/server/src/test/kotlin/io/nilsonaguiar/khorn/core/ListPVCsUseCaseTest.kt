package io.nilsonaguiar.khorn.core

import com.ninjasquad.springmockk.MockkBean
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimBuilder
import io.fabric8.kubernetes.api.model.Quantity
import io.mockk.every
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ListPVCsUseCaseTest {
    @Autowired
    lateinit var listPVCsUseCase: ListPVCsUseCase

    @MockkBean
    lateinit var longhornResourceRepository: LonghornResourceRepository

    @MockkBean
    lateinit var listSnapshotsUseCase: ListSnapshotsUseCase

    @Test
    fun `should list PVCs with snapshot counts`() {
        // Given
        val pvc1 =
            PersistentVolumeClaimBuilder()
                .withNewMetadata()
                .withName("pvc-1")
                .withNamespace("ns-1")
                .endMetadata()
                .withNewSpec()
                .withVolumeName("vol-1")
                .withStorageClassName("longhorn")
                .withNewResources()
                .addToRequests("storage", Quantity("1Gi"))
                .endResources()
                .endSpec()
                .withNewStatus()
                .withPhase("Bound")
                .endStatus()
                .build()

        every { longhornResourceRepository.listPVCs("ns-1") } returns listOf(pvc1)

        // Mocking listAllSnapshotsRaw
        every { listSnapshotsUseCase.listAllSnapshotsRaw() } returns
            listOf(
                mapOf(
                    "spec" to mapOf("volume" to "vol-1"),
                ),
                mapOf(
                    "spec" to mapOf("volume" to "vol-1"),
                ),
                mapOf(
                    "spec" to mapOf("volume" to "vol-other"),
                ),
            )

        // When
        val result = listPVCsUseCase.execute("ns-1")

        // Then
        assertThat(result).hasSize(1)
        assertThat(result[0].name).isEqualTo("pvc-1")
        assertThat(result[0].snapshots).isEqualTo(2)
    }
}
