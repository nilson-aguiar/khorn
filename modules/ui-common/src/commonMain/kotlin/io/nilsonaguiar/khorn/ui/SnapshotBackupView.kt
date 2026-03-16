package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.nilsonaguiar.khorn.core.ListSnapshotsUseCase
import io.nilsonaguiar.khorn.core.ListBackupsUseCase
import io.nilsonaguiar.khorn.core.RestoreSnapshotUseCase
import io.nilsonaguiar.khorn.core.ListPVCsUseCase
import io.nilsonaguiar.khorn.PVCInfo

class SnapshotBackupView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val listSnapshotsUseCase: ListSnapshotsUseCase,
    private val listBackupsUseCase: ListBackupsUseCase,
    private val restoreSnapshotUseCase: RestoreSnapshotUseCase,
    private val listPVCsUseCase: ListPVCsUseCase,
) : ComposeView {
    @Composable
    override fun content() {
        LaunchedEffect(state.selectedPVC, state.selectedNamespace) {
            state.viewShortcuts = listOf("Enter Restore", "Esc Back")
            val pvcName = state.selectedPVC
            val ns = state.selectedNamespace
            if (pvcName != null && ns != null) {
                // We need more info about the PVC to list snapshots
                val pvcs = listPVCsUseCase.execute(ns)
                val pvcInfo = pvcs.find { it.name == pvcName }
                if (pvcInfo != null) {
                    state.snapshots = listSnapshotsUseCase.execute(pvcInfo, ns).map { it.name }
                    state.backups = listBackupsUseCase.execute(pvcInfo, ns).map { it.name }
                }
            }
        }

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
            khornText("Snapshots & Backups - PVC: ${state.selectedPVC ?: "Unknown"}", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            khornText("Snapshots:", style = MonospaceTypography.bodyLarge)
            if (state.snapshots.isEmpty()) {
                khornText("  No snapshots found")
            } else {
                state.snapshots.forEachIndexed { index, snapshot ->
                    khornListItem(
                        text = "${index + 1}. $snapshot",
                        isSelected = false,
                        isFocused = state.focusIndex == index,
                        state = state,
                        onClick = {
                            navController.navigateTo(Screen.RestoreSnapshot)
                        },
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            khornText("Backups:", style = MonospaceTypography.bodyLarge)
            if (state.backups.isEmpty()) {
                khornText("  No backups found")
            } else {
                val snapshotSize = state.snapshots.size
                state.backups.forEachIndexed { index, backup ->
                    khornListItem(
                        text = backup,
                        isSelected = false,
                        isFocused = state.focusIndex == snapshotSize + index,
                        state = state,
                        onClick = {
                            navController.navigateTo(Screen.RestoreSnapshot)
                        },
                    )
                }

            }

            Spacer(modifier = Modifier.height(16.dp))
            khornButton(
                "Back",
                onClick = { navController.goBack() },
                isFocused = state.focusIndex == state.snapshots.size + state.backups.size,
            )
            Spacer(modifier = Modifier.height(8.dp))
            khornText("Tab: Navigate, Enter: Select, Esc: Back", style = MonospaceTypography.labelSmall)
        }
    }
}
