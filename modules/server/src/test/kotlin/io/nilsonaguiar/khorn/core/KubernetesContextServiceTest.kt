package io.nilsonaguiar.khorn.core

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class KubernetesContextServiceTest {

    @Autowired
    lateinit var kubernetesContextService: KubernetesContextService

    @Test
    fun `test listContexts returns a list`() {
        val contexts = kubernetesContextService.listContexts()
        assertThat(contexts).isNotNull
    }

    @Test
    fun `test getCurrentContext returns a value or null`() {
        val current = kubernetesContextService.getCurrentContext()
        // It could be null if no kubeconfig is present, but it's fine for now
    }
}
