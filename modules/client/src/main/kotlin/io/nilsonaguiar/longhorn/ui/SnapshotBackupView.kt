package io.nilsonaguiar.longhorn.ui

import androidx.compose.runtime.Composable
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class SnapshotBackupView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Snapshots & Backups - PVC: ${state.selectedPVC ?: "Unknown"}")
            Text("---------------------------------------------------------")
            Text("")
            Text("Snapshots:")
            if (state.snapshots.isEmpty()) {
                Text("  No snapshots found")
            } else {
                state.snapshots.forEach { snapshot ->
                    Text("  - $snapshot")
                }
            }
            Text("")
            Text("Backups:")
            if (state.backups.isEmpty()) {
                Text("  No backups found")
            } else {
                state.backups.forEach { backup ->
                    Text("  - $backup")
                }
            }
            Text("")
            Text("B. Back")
            Text("")
            Text("Current Screen: Snapshots & Backups")
        }
    }
}
