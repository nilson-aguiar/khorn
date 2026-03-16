package io.nilsonaguiar.khorn.core

import com.ninjasquad.springmockk.MockkBean
import io.fabric8.kubernetes.api.model.NamespaceBuilder
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimBuilder
import io.mockk.every
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ListNamespacesUseCaseTest {
    @Autowired
    lateinit var listNamespacesUseCase: ListNamespacesUseCase

    @MockkBean
    lateinit var longhornResourceRepository: LonghornResourceRepository

    @Test
    fun `should list namespaces with PVC counts`() {
        // Given
        val ns1 =
            NamespaceBuilder()
                .withNewMetadata()
                .withName("ns-1")
                .endMetadata()
                .build()
        val ns2 =
            NamespaceBuilder()
                .withNewMetadata()
                .withName("ns-2")
                .endMetadata()
                .build()

        val pvc1 =
            PersistentVolumeClaimBuilder()
                .withNewMetadata()
                .withName("pvc-1")
                .withNamespace("ns-1")
                .endMetadata()
                .build()
        val pvc2 =
            PersistentVolumeClaimBuilder()
                .withNewMetadata()
                .withName("pvc-2")
                .withNamespace("ns-1")
                .endMetadata()
                .build()

        every { longhornResourceRepository.listNamespaces() } returns listOf(ns1, ns2)
        every { longhornResourceRepository.listPVCs(null) } returns listOf(pvc1, pvc2)

        // When
        val result = listNamespacesUseCase.execute()

        // Then
        assertThat(result).hasSize(2)

        val ns1Info = result.find { it.name == "ns-1" }
        assertThat(ns1Info?.pvcCount).isEqualTo(2)

        val ns2Info = result.find { it.name == "ns-2" }
        assertThat(ns2Info?.pvcCount).isEqualTo(0)
    }
}
