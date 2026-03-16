package io.nilsonaguiar.khorn.core

import com.ninjasquad.springmockk.MockkBean
import io.fabric8.kubernetes.api.model.NamespaceListBuilder
import io.fabric8.kubernetes.client.KubernetesClient
import io.mockk.every
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class LonghornServiceTest {

    @Autowired
    lateinit var longhornService: LonghornService

    @MockkBean
    lateinit var k8sClient: KubernetesClient

    @Test
    fun `test listNamespaces`() {
        // Given
        val namespaceList = NamespaceListBuilder()
            .addNewItem()
                .withNewMetadata().withName("default").endMetadata()
            .endItem()
            .addNewItem()
                .withNewMetadata().withName("longhorn-system").endMetadata()
            .endItem()
            .build()

        every { k8sClient.namespaces().list() } returns namespaceList

        // When
        val result = longhornService.listNamespaces()

        // Then
        assertThat(result)
            .hasSize(2)
            .containsExactly("default", "longhorn-system")
    }
}
