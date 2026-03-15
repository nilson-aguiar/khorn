package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class RestoreSnapshotView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        LaunchedEffect(Unit) {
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

        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Restore Snapshot")
            Text("----------------")
            Text("")
            Text("Snapshot: ${state.snapshots.firstOrNull() ?: "None selected"}")
            Text("Original PVC: ${state.selectedPVC ?: "Unknown"}")
            Text("")
            Text("Target PVC Name: [Input not implemented yet]")
            Text("")
            Text(if (state.focusIndex == 0) "> R. Restore" else "  R. Restore")
            Text(if (state.focusIndex == 1) "> C. Cancel" else "  C. Cancel")
            Text("")
            Text("Tab: Navigate, Enter: Select, Esc: Back")
            Text("")
            Text("Current Screen: Restore Snapshot")
        }
    }
}
