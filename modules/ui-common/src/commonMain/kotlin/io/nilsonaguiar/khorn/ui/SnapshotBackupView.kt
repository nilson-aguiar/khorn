package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class SnapshotBackupView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column {
            KhornText("Snapshots & Backups - PVC: ${state.selectedPVC ?: "Unknown"}", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            KhornText("Snapshots:", style = MonospaceTypography.bodyLarge)
            if (state.snapshots.isEmpty()) {
                KhornText("  No snapshots found")
            } else {
                state.snapshots.forEach { snapshot ->
                    KhornListItem(
                        text = snapshot,
                        isSelected = false,
                        onClick = {
                            // In a real app, maybe select snapshot for restore
                            navController.navigateTo(Screen.RestoreSnapshot)
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            KhornText("Backups:", style = MonospaceTypography.bodyLarge)
            if (state.backups.isEmpty()) {
                KhornText("  No backups found")
            } else {
                state.backups.forEach { backup ->
                    KhornListItem(
                        text = backup,
                        isSelected = false,
                        onClick = {
                            // In a real app, maybe select backup for restore
                            navController.navigateTo(Screen.RestoreSnapshot)
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            KhornButton("Back", onClick = { navController.goBack() })
        }
    }
}
