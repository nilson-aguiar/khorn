package io.nilsonaguiar.khorn.core

import com.ninjasquad.springmockk.MockkBean
import io.fabric8.kubernetes.api.model.NamespaceListBuilder
import io.fabric8.kubernetes.api.model.PersistentVolumeClaimListBuilder
import io.fabric8.kubernetes.client.KubernetesClient
import io.mockk.every
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class LonghornResourceRepositoryTest {
    @Autowired
    lateinit var longhornResourceRepository: LonghornResourceRepository

    @MockkBean
    lateinit var k8sClient: KubernetesClient

    @Test
    fun `should list namespaces`() {
        val namespaceList =
            NamespaceListBuilder()
                .addNewItem()
                .withNewMetadata()
                .withName("default")
                .endMetadata()
                .endItem()
                .build()

        every { k8sClient.namespaces().list() } returns namespaceList

        val result = longhornResourceRepository.listNamespaces()
        assertThat(result).hasSize(1)
        assertThat(result[0].metadata.name).isEqualTo("default")
    }

    @Test
    fun `should list PVCs in namespace`() {
        val pvcList =
            PersistentVolumeClaimListBuilder()
                .addNewItem()
                .withNewMetadata()
                .withName("pvc-1")
                .endMetadata()
                .endItem()
                .build()

        every { k8sClient.persistentVolumeClaims().inNamespace("default").list() } returns pvcList

        val result = longhornResourceRepository.listPVCs("default")
        assertThat(result).hasSize(1)
        assertThat(result[0].metadata.name).isEqualTo("pvc-1")
    }

    @Test
    fun `should list PVCs in all namespaces`() {
        val pvcList =
            PersistentVolumeClaimListBuilder()
                .addNewItem()
                .withNewMetadata()
                .withName("pvc-1")
                .endMetadata()
                .endItem()
                .build()

        every { k8sClient.persistentVolumeClaims().inAnyNamespace().list() } returns pvcList

        val result = longhornResourceRepository.listPVCs(null)
        assertThat(result).hasSize(1)
        assertThat(result[0].metadata.name).isEqualTo("pvc-1")
    }
}
