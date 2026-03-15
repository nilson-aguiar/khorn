package io.nilsonaguiar.khorn

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.nilsonaguiar.khorn.ui.GlobalUIState
import io.nilsonaguiar.khorn.ui.KhornApp
import io.nilsonaguiar.khorn.ui.NavigationController
import io.nilsonaguiar.khorn.ui.Screen

fun main() =
    application {
        val state = remember { GlobalUIState() }
        val navController = remember { NavigationController(Screen.MainMenu, state) }

        Window(onCloseRequest = ::exitApplication, title = "khorn") {
            KhornApp(navController, state, onExitRequest = ::exitApplication)
        }
    }
