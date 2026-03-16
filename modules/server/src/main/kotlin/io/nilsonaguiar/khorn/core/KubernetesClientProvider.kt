package io.nilsonaguiar.khorn.core

import io.fabric8.kubernetes.client.Config
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.KubernetesClientBuilder
import org.springframework.stereotype.Component

@Component
class KubernetesClientProvider {
    var currentClient: KubernetesClient = KubernetesClientBuilder().build()

    fun switchContext(context: String) {
        val config = Config.fromKubeconfig(null, null, context)
        currentClient = KubernetesClientBuilder().withConfig(config).build()
    }
}
