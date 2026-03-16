package io.nilsonaguiar.khorn

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.nilsonaguiar.khorn.core.LonghornService
import io.nilsonaguiar.khorn.ui.GlobalUIState
import io.nilsonaguiar.khorn.ui.NavigationController
import io.nilsonaguiar.khorn.ui.Screen
import io.nilsonaguiar.khorn.ui.khornApp
import org.springframework.boot.builder.SpringApplicationBuilder
import org.springframework.boot.WebApplicationType

fun main() {
    val context = SpringApplicationBuilder(Application::class.java)
        .web(WebApplicationType.NONE)
        .run()

    val longhornService = context.getBean(LonghornService::class.java)

    application {
        val state = remember { GlobalUIState() }
        val navController = remember { NavigationController(Screen.MainMenu, state) }

        Window(onCloseRequest = ::exitApplication, title = "khorn") {
            khornApp(navController, state, longhornService, onExitRequest = ::exitApplication)
        }
    }
}
