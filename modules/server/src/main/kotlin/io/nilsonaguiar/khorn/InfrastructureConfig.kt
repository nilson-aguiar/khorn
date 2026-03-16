package io.nilsonaguiar.khorn

import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.KubernetesClientBuilder
import io.nilsonaguiar.khorn.core.KubernetesClientProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.lang.reflect.Proxy

@Configuration
class InfrastructureConfig {

    @Bean
    fun kubernetesClient(provider: KubernetesClientProvider): KubernetesClient {
        return Proxy.newProxyInstance(
            KubernetesClient::class.java.classLoader,
            arrayOf(KubernetesClient::class.java)
        ) { _, method, args ->
            method.invoke(provider.currentClient, *(args ?: emptyArray()))
        } as KubernetesClient
    }
}
