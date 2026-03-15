package io.nilsonaguiar.longhorn

import com.jakewharton.mosaic.runMosaic
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.KubernetesClientBuilder
import io.nilsonaguiar.longhorn.core.LonghornService
import org.slf4j.LoggerFactory
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val logger = LoggerFactory.getLogger("io.nilsonaguiar.longhorn.Main")
    
    try {
        // Initialize Kubernetes client (uses kubeconfig from default locations)
        val k8sClient: KubernetesClient = KubernetesClientBuilder().build()
        logger.info("Connected to Kubernetes cluster")
        
        // Initialize Longhorn service
        val longhornService = LonghornService(k8sClient)
        
        // Launch Mosaic TUI
        runMosaic {
            val app = LonghornTUI(longhornService)
            app.Content()
        }
        
    } catch (e: Exception) {
        logger.error("Failed to start application", e)
        System.err.println("Error: ${e.message}")
        e.printStackTrace()
        System.exit(1)
    }
}
