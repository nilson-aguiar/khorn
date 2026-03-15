package io.nilsonaguiar.longhorn.ui

import java.util.Stack

sealed class Screen {
    object MainMenu : Screen()
    object NamespaceSelection : Screen()
    object PVCSelection : Screen()
    object SnapshotBackup : Screen()
    object RestoreSnapshot : Screen()
}

class NavigationController(initialScreen: Screen) {
    private val stack = Stack<Screen>()

    init {
        stack.push(initialScreen)
    }

    val currentScreen: Screen
        get() = stack.peek()

    fun navigateTo(screen: Screen) {
        stack.push(screen)
    }

    fun goBack() {
        if (stack.size > 1) {
            stack.pop()
        }
    }
}
