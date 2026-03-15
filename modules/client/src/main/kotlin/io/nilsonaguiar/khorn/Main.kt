package io.nilsonaguiar.khorn

import com.jakewharton.mosaic.runMosaic
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.KubernetesClientBuilder
import io.nilsonaguiar.khorn.core.LonghornService
import io.nilsonaguiar.khorn.ui.runFallbackWindow
import org.slf4j.LoggerFactory

suspend fun main(args: Array<String>) {
    val logger = LoggerFactory.getLogger("io.nilsonaguiar.khorn.Main")
    
    val terminalDetector = TerminalDetector()
    val isInteractive = terminalDetector.isTerminalAvailable() || args.contains("--force-tty")
    
    if (!isInteractive) {
        logger.info("No terminal detected. Launching fallback window.")
        runFallbackWindow()
        return
    }

    try {
        // Initialize Kubernetes client (uses kubeconfig from default locations)
        val k8sClient: KubernetesClient = KubernetesClientBuilder().build()
        logger.info("Connected to Kubernetes cluster")
        
        // Initialize Longhorn service
        val longhornService = LonghornService(k8sClient)
        
        // Launch Mosaic TUI (Requires a real TTY)
        runMosaic {
            val app = Khorn(longhornService)
            app.Content()
        }
    } catch (e: Exception) {
        if (e.message?.contains("non-interactive") == true) {
            System.err.println("\nERROR: Mosaic failed to initialize the terminal.")
            System.err.println("Please run the JAR directly in a standard terminal application.\n")
        } else {
            logger.error("Failed to start application", e)
        }
        System.exit(1)
    }
}
