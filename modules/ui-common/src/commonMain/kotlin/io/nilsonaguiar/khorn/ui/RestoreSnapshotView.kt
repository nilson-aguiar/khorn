package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class RestoreSnapshotView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
) : ComposeView {
    @Composable
    override fun content() {
        LaunchedEffect(Unit) {
            state.viewShortcuts = listOf("Enter Confirm", "Esc Cancel")
            state.focusCount = 2
        }

        LaunchedEffect(state.focusIndex) {
            state.onEnter = {
                if (state.focusIndex == 0) {
                    // Restore
                    navController.navigateTo(Screen.MainMenu)
                } else {
                    // Cancel
                    navController.goBack()
                }
            }
        }

        LaunchedEffect(Unit) {
            state.onBack = {
                navController.goBack()
            }
        }

        Column {
            khornText("Restore Snapshot", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            khornText("Source PVC: ${state.selectedPVC ?: "Unknown"}")
            khornText("Snapshot: ${state.snapshots.firstOrNull() ?: "None selected"}")

            Spacer(modifier = Modifier.height(24.dp))

            khornText("The snapshot will be restored to a new PVC.")

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                khornButton(
                    "Restore",
                    onClick = { navController.navigateTo(Screen.MainMenu) },
                    isFocused = state.focusIndex == 0,
                )
                Spacer(modifier = Modifier.width(16.dp))
                khornButton(
                    "Cancel",
                    onClick = { navController.goBack() },
                    isFocused = state.focusIndex == 1,
                )
            }
        }
    }
}
