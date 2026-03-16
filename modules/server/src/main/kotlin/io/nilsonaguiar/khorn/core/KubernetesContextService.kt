package io.nilsonaguiar.khorn.core

import io.fabric8.kubernetes.client.Config
import io.fabric8.kubernetes.client.internal.KubeConfigUtils
import org.springframework.stereotype.Service
import java.io.File

@Service
class KubernetesContextService(
    private val clientProvider: KubernetesClientProvider,
) {
    fun listContexts(): List<String> {
        return try {
            val kubeconfigPath = Config.getKubeconfigFilename()
            if (kubeconfigPath == null) return emptyList()
            val config = KubeConfigUtils.parseConfig(File(kubeconfigPath))
            config?.contexts?.map { it.name } ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun getCurrentContext(): String? {
        return try {
            val kubeconfigPath = Config.getKubeconfigFilename()
            if (kubeconfigPath == null) return null
            val config = KubeConfigUtils.parseConfig(File(kubeconfigPath))
            config?.currentContext
        } catch (e: Exception) {
            null
        }
    }

    fun switchContext(context: String) {
        clientProvider.switchContext(context)
    }
}
