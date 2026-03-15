package io.nilsonaguiar.khorn

import com.jakewharton.mosaic.runMosaic
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.KubernetesClientBuilder
import io.nilsonaguiar.khorn.core.LonghornService
import org.slf4j.LoggerFactory

suspend fun main(args: Array<String>) {
    val logger = LoggerFactory.getLogger("io.nilsonaguiar.khorn.Main")
    
    // Check for explicit GUI request or non-interactive environment
    val isInteractive = System.console() != null || args.contains("--force-tty")
    
    if (!isInteractive) {
        System.err.println("\n[!] No interactive terminal (TTY) detected.")
        System.err.println("Gradle's 'run' task often fails to provide a TTY.")
        System.err.println("\nTo run khorn effectively, please use the standalone executable:")
        System.err.println("  1. Build: ./gradlew :modules:client:shadowJar")
        System.err.println("  2. Run:   java --enable-native-access=ALL-UNNAMED -jar modules/client/build/libs/khorn-1.0.0.jar\n")
        
        // If you still want to try running via Gradle, we'll attempt it but it will likely fail 
        // with the "Unable to run in non-interactive mode" error from Mosaic.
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
