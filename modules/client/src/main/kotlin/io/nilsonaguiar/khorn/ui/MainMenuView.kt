package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text
import com.jakewharton.mosaic.ui.Box

class MainMenuView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val onExitRequest: () -> Unit
) : ComposeView {
    val title = "khorn (Longhorn Manager)"

    @Composable
    override fun Content() {
        LaunchedEffect(Unit) {
            state.focusCount = 2
        }

        LaunchedEffect(state.focusIndex) {
            state.onEnter = {
                when (state.focusIndex) {
                    0 -> navController.navigateTo(Screen.NamespaceSelection)
                    1 -> onExitRequest()
                }
            }
        }

        LaunchedEffect(Unit) {
            state.onNumber = { num ->
                when (num) {
                    1 -> navController.navigateTo(Screen.NamespaceSelection)
                    2 -> onExitRequest()
                }
            }
        }

        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text(title)
            Text("-".repeat(title.length))
            Text("")
            Text(if (state.focusIndex == 0) "> 1. Select Namespace" else "  1. Select Namespace")
            Text(if (state.focusIndex == 1) "> 2. Exit" else "  2. Exit")
            Text("")
            Text("Tab: Navigate, Enter: Select, Numbers: Shortcut")
            Text("")
            Text("Current Screen: Main Menu")
        }
    }
}
