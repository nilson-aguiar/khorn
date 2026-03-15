package io.nilsonaguiar.longhorn

import com.googlecode.lanterna.gui2.MultiWindowTextGUI
import com.googlecode.lanterna.screen.Screen
import com.googlecode.lanterna.terminal.DefaultTerminalFactory
import io.fabric8.kubernetes.client.KubernetesClient
import io.fabric8.kubernetes.client.KubernetesClientBuilder
import io.nilsonaguiar.longhorn.core.LonghornService
import org.slf4j.LoggerFactory

fun main() {
    val logger = LoggerFactory.getLogger("io.nilsonaguiar.longhorn.Main")
    
    try {
        // Initialize Kubernetes client (uses kubeconfig from default locations)
        val k8sClient: KubernetesClient = KubernetesClientBuilder().build()
        logger.info("Connected to Kubernetes cluster")
        
        // Initialize Longhorn service
        val longhornService = LonghornService(k8sClient)
        
        // Initialize TUI
        val terminalFactory = DefaultTerminalFactory()
        val screen: Screen = terminalFactory.createScreen()
        screen.startScreen()
        
        val textGUI = MultiWindowTextGUI(screen)
        val app = LonghornTUI(textGUI, longhornService)
        
        try {
            app.run()
        } finally {
            screen.stopScreen()
        }
        
    } catch (e: Exception) {
        logger.error("Failed to start application", e)
        System.err.println("Error: ${e.message}")
        e.printStackTrace()
        System.exit(1)
    }
}

