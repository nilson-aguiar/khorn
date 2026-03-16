package io.nilsonaguiar.khorn.ui

import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class NavigationHeaderTest {
    @Test
    fun `NavigationHeader class holds correct state`() {
        val context = "minikube"
        val namespace = "default"
        val breadcrumbs = listOf("Home", "Namespaces")
        
        val header = NavigationHeader(context, namespace, breadcrumbs)
        
        assertThat(header.context).isEqualTo("minikube")
        assertThat(header.namespace).isEqualTo("default")
        assertThat(header.breadcrumbs).containsExactly("Home", "Namespaces")
    }

    @Test
    fun `NavigationHeader integration with NavigationController breadcrumbs`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        
        // Setup state for deeper breadcrumbs
        state.selectedNamespace = "longhorn-system"
        navController.navigateTo(Screen.NamespaceSelection)
        navController.navigateTo(Screen.PVCSelection)
        
        val breadcrumbs = navController.getBreadcrumbs()
        val header = NavigationHeader("minikube", state.selectedNamespace ?: "none", breadcrumbs)
        
        assertThat(header.breadcrumbs).containsExactly("Home", "Namespaces", "longhorn-system", "PVCs")
    }
}
