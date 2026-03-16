package io.nilsonaguiar.khorn

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.nilsonaguiar.khorn.core.KubernetesContextService
import io.nilsonaguiar.khorn.core.ListBackupsUseCase
import io.nilsonaguiar.khorn.core.ListNamespacesUseCase
import io.nilsonaguiar.khorn.core.ListPVCsUseCase
import io.nilsonaguiar.khorn.core.ListSnapshotsUseCase
import io.nilsonaguiar.khorn.core.RestoreSnapshotUseCase
import io.nilsonaguiar.khorn.ui.GlobalUIState
import io.nilsonaguiar.khorn.ui.NavigationController
import io.nilsonaguiar.khorn.ui.Screen
import io.nilsonaguiar.khorn.ui.khornApp
import org.springframework.beans.factory.getBean
import org.springframework.boot.WebApplicationType
import org.springframework.boot.builder.SpringApplicationBuilder
import java.awt.GraphicsEnvironment

fun main() {
    if (GraphicsEnvironment.isHeadless()) {
        println("No graphical environment detected. Running in console mode.")
        println("Run export JAVA_TOOL_OPTIONS=\"-Djava.awt.ODheadless=false\"")
        println("Then run your application again")
        return
    }

    val context =
        SpringApplicationBuilder(Application::class.java)
            .web(WebApplicationType.NONE)
            .run()

    val contextService = context.getBean<KubernetesContextService>()

    application {
        val state =
            remember {
                GlobalUIState().apply {
                    selectedCluster = contextService.getCurrentContext() ?: "default"
                }
            }
        val navController = remember { NavigationController(Screen.NamespaceSelection, state) }

        Window(onCloseRequest = ::exitApplication, title = "khorn") {
            khornApp(
                navController = navController,
                state = state,
                listNamespacesUseCase = context.getBean<ListNamespacesUseCase>(),
                listPVCsUseCase = context.getBean<ListPVCsUseCase>(),
                listSnapshotsUseCase = context.getBean<ListSnapshotsUseCase>(),
                listBackupsUseCase = context.getBean<ListBackupsUseCase>(),
                restoreSnapshotUseCase = context.getBean<RestoreSnapshotUseCase>(),
                contextService = contextService,
                onExitRequest = ::exitApplication,
            )
        }
    }
}
