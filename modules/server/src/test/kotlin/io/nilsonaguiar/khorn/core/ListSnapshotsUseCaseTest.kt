package io.nilsonaguiar.khorn.core

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.ninjasquad.springmockk.MockkBean
import io.fabric8.kubernetes.api.model.GenericKubernetesResource
import io.fabric8.kubernetes.api.model.GenericKubernetesResourceList
import io.fabric8.kubernetes.client.KubernetesClient
import io.mockk.every
import io.mockk.mockk
import io.nilsonaguiar.khorn.PVCInfo
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ListSnapshotsUseCaseTest {
    @Autowired
    lateinit var listSnapshotsUseCase: ListSnapshotsUseCase

    @MockkBean
    lateinit var k8sClient: KubernetesClient

    private val objectMapper = jacksonObjectMapper()

    @Test
    fun `should list snapshots for a PVC`() {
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

        val resource = GenericKubernetesResource()
        resource.setAdditionalProperties(
            mapOf(
                "metadata" to
                    mapOf(
                        "name" to "snap-1",
                        "namespace" to "ns-1",
                        "creationTimestamp" to "2026-03-16T12:00:00Z",
                    ),
                "spec" to
                    mapOf(
                        "volume" to "vol-1",
                    ),
                "status" to
                    mapOf(
                        "readyToUse" to true,
                        "restoreSize" to "1Gi",
                        "boundVolumeSnapshotContentName" to "content-1",
                    ),
            ),
        )

        val list = mockk<GenericKubernetesResourceList>()
        every { list.items } returns listOf(resource)

        every { k8sClient.genericKubernetesResources(any()).inAnyNamespace().list() } returns list

        // When
        val result = listSnapshotsUseCase.execute(pvcInfo, "ns-1")

        // Then
        assertThat(result).hasSize(1)
        assertThat(result[0].name).isEqualTo("snap-1")
        assertThat(result[0].pvcName).isEqualTo("pvc-1")
    }
}
