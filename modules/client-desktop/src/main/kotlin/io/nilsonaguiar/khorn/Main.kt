package io.nilsonaguiar.khorn

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.nilsonaguiar.khorn.core.KubernetesContextService
import io.nilsonaguiar.khorn.ui.GlobalUIState
import io.nilsonaguiar.khorn.ui.NavigationController
import io.nilsonaguiar.khorn.ui.Screen
import io.nilsonaguiar.khorn.ui.khornApp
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

    val context = SpringApplicationBuilder(Application::class.java)
        .web(WebApplicationType.NONE)
        .run()

    val contextService = context.getBean(KubernetesContextService::class.java)
    
    val listNamespacesUseCase = context.getBean(io.nilsonaguiar.khorn.core.ListNamespacesUseCase::class.java)
    val listPVCsUseCase = context.getBean(io.nilsonaguiar.khorn.core.ListPVCsUseCase::class.java)
    val listSnapshotsUseCase = context.getBean(io.nilsonaguiar.khorn.core.ListSnapshotsUseCase::class.java)
    val listBackupsUseCase = context.getBean(io.nilsonaguiar.khorn.core.ListBackupsUseCase::class.java)
    val restoreSnapshotUseCase = context.getBean(io.nilsonaguiar.khorn.core.RestoreSnapshotUseCase::class.java)

    application {
        val state = remember { 
            GlobalUIState().apply {
                selectedCluster = contextService.getCurrentContext() ?: "default"
            }
        }
        val navController = remember { NavigationController(Screen.NamespaceSelection, state) }

        Window(onCloseRequest = ::exitApplication, title = "khorn") {
            khornApp(
                navController = navController,
                state = state,
                listNamespacesUseCase = listNamespacesUseCase,
                listPVCsUseCase = listPVCsUseCase,
                listSnapshotsUseCase = listSnapshotsUseCase,
                listBackupsUseCase = listBackupsUseCase,
                restoreSnapshotUseCase = restoreSnapshotUseCase,
                contextService = contextService,
                onExitRequest = ::exitApplication
            )
        }
    }
}
