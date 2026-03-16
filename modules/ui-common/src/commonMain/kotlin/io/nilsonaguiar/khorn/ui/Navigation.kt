package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

sealed class Screen {
    object ClusterSelection : Screen()

    object MainMenu : Screen()

    object NamespaceSelection : Screen()

    object PVCSelection : Screen()

    object SnapshotBackup : Screen()

    object RestoreSnapshot : Screen()
}

class NavigationController(
    initialScreen: Screen,
    private val state: GlobalUIState,
) {
    private val stack = mutableListOf<Screen>(initialScreen)
    var currentScreen by mutableStateOf<Screen>(initialScreen)
        private set

    fun navigateTo(screen: Screen) {
        stack.add(screen)
        currentScreen = screen
        state.resetFocus()
    }

    fun goBack() {
        if (stack.size > 1) {
            stack.removeAt(stack.size - 1)
            currentScreen = stack.last()
            state.resetFocus()
        }
    }

    fun getBreadcrumbs(): List<String> {
        val crumbs = mutableListOf("Home")
        stack.forEach { screen ->
            when (screen) {
                is Screen.ClusterSelection -> {
                    crumbs.add("Clusters")
                }

                is Screen.NamespaceSelection -> {
                    crumbs.add("Namespaces")
                }

                is Screen.PVCSelection -> {
                    state.selectedNamespace?.let { crumbs.add(it) }
                    crumbs.add("PVCs")
                }

                is Screen.SnapshotBackup -> {
                    state.selectedPVC?.let { crumbs.add(it) }
                    crumbs.add("Snapshots")
                }

                is Screen.RestoreSnapshot -> {
                    crumbs.add("Restore")
                }

                else -> {}
            }
        }
        return crumbs.distinct()
    }
}
