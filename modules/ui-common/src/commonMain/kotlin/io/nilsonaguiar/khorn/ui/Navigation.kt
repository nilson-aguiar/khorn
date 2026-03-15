package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

sealed class Screen {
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
}
