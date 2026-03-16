package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainMenuView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val onExitRequest: () -> Unit,
) : ComposeView {
    @Composable
    override fun content() {
        LaunchedEffect(Unit) {
            state.focusCount = 2
            state.viewShortcuts = listOf("1 Select Namespace", "2 Exit")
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
            state.onBack = {
                // Already at main menu, maybe exit?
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

        Column {
            khornText("Main Menu", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            khornListItem(
                text = "1. Select Namespace",
                isSelected = false,
                isFocused = state.focusIndex == 0,
                state = state,
                onClick = { navController.navigateTo(Screen.NamespaceSelection) },
            )
            khornListItem(
                text = "2. Exit",
                isSelected = false,
                isFocused = state.focusIndex == 1,
                state = state,
                onClick = { onExitRequest() },
            )
            Spacer(modifier = Modifier.height(16.dp))
            khornText("Use Tab to navigate, Enter to select.", style = MonospaceTypography.labelSmall)
        }
    }
}
