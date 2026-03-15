package io.nilsonaguiar.khorn

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.nilsonaguiar.khorn.ui.*

fun main() = application {
    val navController = remember { NavigationController(Screen.MainMenu) }
    val state = remember { GlobalUIState() }

    Window(onCloseRequest = ::exitApplication, title = "khorn") {
        KhornApp(navController, state, onExitRequest = ::exitApplication)
    }
}
