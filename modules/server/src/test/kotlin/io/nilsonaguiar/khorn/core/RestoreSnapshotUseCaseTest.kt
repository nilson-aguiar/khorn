package io.nilsonaguiar.khorn.core

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.ninjasquad.springmockk.MockkBean
import io.fabric8.kubernetes.api.model.GenericKubernetesResource
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimBuilder
import io.fabric8.kubernetes.api.model.Quantity
import io.fabric8.kubernetes.client.KubernetesClient
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class RestoreSnapshotUseCaseTest {
    @Autowired
    lateinit var restoreSnapshotUseCase: RestoreSnapshotUseCase

    @MockkBean
    lateinit var k8sClient: KubernetesClient

    private val objectMapper = jacksonObjectMapper()

    @Test
    fun `should restore snapshot by creating a new PVC`() {
        // Given
        val snapshotName = "snap-1"
        val namespace = "ns-1"
        val newPVCName = "pvc-restored"

        val snapshotResource = GenericKubernetesResource()
        snapshotResource.setAdditionalProperties(
            mapOf(
                "spec" to
                    mapOf(
                        "source" to
                            mapOf(
                                "persistentVolumeClaimName" to "pvc-original",
                            ),
                    ),
                "status" to
                    mapOf(
                        "restoreSize" to "1Gi",
                    ),
            ),
        )

        val originalPVC =
            PersistentVolumeClaimBuilder()
                .withNewMetadata()
                .withName("pvc-original")
                .withNamespace(namespace)
                .endMetadata()
                .withNewSpec()
                .withAccessModes("ReadWriteOnce")
                .withStorageClassName("longhorn")
                .withNewResources()
                .addToRequests("storage", Quantity("1Gi"))
                .endResources()
                .endSpec()
                .build()

        every {
            k8sClient
                .genericKubernetesResources(any())
                .inNamespace(namespace)
                .withName(snapshotName)
                .get()
        } returns snapshotResource
        every {
            k8sClient
                .persistentVolumeClaims()
                .inNamespace(namespace)
                .withName("pvc-original")
                .get()
        } returns originalPVC
        every {
            k8sClient
                .persistentVolumeClaims()
                .inNamespace(namespace)
                .resource(any())
                .create()
        } returns originalPVC

        // When
        val result = restoreSnapshotUseCase.execute(snapshotName, namespace, newPVCName)

        // Then
        assertThat(result).isTrue()
        verify {
            k8sClient
                .persistentVolumeClaims()
                .inNamespace(namespace)
                .resource(
                    match {
                        it.metadata.name == newPVCName && it.spec.dataSource.name == snapshotName
                    },
                ).create()
        }
    }
}
