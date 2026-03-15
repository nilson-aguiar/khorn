package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class RestoreSnapshotView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column {
            KhornText("Restore Snapshot", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            KhornText("Source PVC: ${state.selectedPVC ?: "Unknown"}")
            KhornText("Snapshot: ${state.snapshots.firstOrNull() ?: "None selected"}")
            
            Spacer(modifier = Modifier.height(24.dp))
            
            KhornText("The snapshot will be restored to a new PVC.")
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row {
                KhornButton("Restore", onClick = {
                    // In a real app, trigger restore logic here
                    navController.navigateTo(Screen.MainMenu)
                })
                Spacer(modifier = Modifier.width(16.dp))
                KhornButton("Cancel", onClick = {
                    navController.goBack()
                })
            }
        }
    }
}
