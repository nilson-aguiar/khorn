package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class SnapshotBackupView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        val focusCount = state.snapshots.size + state.backups.size + 1
        LaunchedEffect(state.snapshots, state.backups) {
            state.focusCount = focusCount
        }

        LaunchedEffect(state.focusIndex, state.snapshots, state.backups) {
            state.onEnter = {
                val snapshotSize = state.snapshots.size
                val backupSize = state.backups.size
                
                if (state.focusIndex < snapshotSize + backupSize) {
                    navController.navigateTo(Screen.RestoreSnapshot)
                } else {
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
            Text("Snapshots & Backups - PVC: ${state.selectedPVC ?: "Unknown"}")
            Text("---------------------------------------------------------")
            Text("")
            
            Text("Snapshots:")
            if (state.snapshots.isEmpty()) {
                Text("  No snapshots found")
            } else {
                state.snapshots.forEachIndexed { index, snapshot ->
                    Text(if (state.focusIndex == index) "> ${index + 1}. $snapshot" else "  ${index + 1}. $snapshot")
                }
            }
            
            Text("")
            Text("Backups:")
            if (state.backups.isEmpty()) {
                Text("  No backups found")
            } else {
                val snapshotSize = state.snapshots.size
                state.backups.forEachIndexed { index, backup ->
                    Text(if (state.focusIndex == snapshotSize + index) "> $backup" else "  $backup")
                }
            }
            
            Text("")
            Text(if (state.focusIndex == state.snapshots.size + state.backups.size) "> B. Back" else "  B. Back")
            Text("")
            Text("Tab: Navigate, Enter: Select, Esc: Back")
            Text("")
            Text("Current Screen: Snapshots & Backups")
        }
    }
}
