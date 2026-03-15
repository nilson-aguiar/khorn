package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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
                
                if (state.focusIndex < snapshotSize) {
                    // Selected a snapshot
                    navController.navigateTo(Screen.RestoreSnapshot)
                } else if (state.focusIndex < snapshotSize + backupSize) {
                    // Selected a backup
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

        LaunchedEffect(state.snapshots, state.backups) {
            state.onNumber = { num ->
                val snapshotSize = state.snapshots.size
                if (num > 0 && num <= snapshotSize) {
                    navController.navigateTo(Screen.RestoreSnapshot)
                }
                // Backups usually have many items, maybe numeric shortcuts only for first 9?
            }
        }

        Column {
            KhornText("Snapshots & Backups - PVC: ${state.selectedPVC ?: "Unknown"}", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            KhornText("Snapshots:", style = MonospaceTypography.bodyLarge)
            if (state.snapshots.isEmpty()) {
                KhornText("  No snapshots found")
            } else {
                state.snapshots.forEachIndexed { index, snapshot ->
                    KhornListItem(
                        text = "${index + 1}. $snapshot",
                        isSelected = false,
                        isFocused = state.focusIndex == index,
                        onClick = {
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
                val snapshotSize = state.snapshots.size
                state.backups.forEachIndexed { index, backup ->
                    KhornListItem(
                        text = backup,
                        isSelected = false,
                        isFocused = state.focusIndex == snapshotSize + index,
                        onClick = {
                            navController.navigateTo(Screen.RestoreSnapshot)
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            KhornButton(
                "Back",
                onClick = { navController.goBack() },
                isFocused = state.focusIndex == state.snapshots.size + state.backups.size
            )
            Spacer(modifier = Modifier.height(8.dp))
            KhornText("Tab: Navigate, Enter: Select, Esc: Back", style = MonospaceTypography.labelSmall)
        }
    }
}
