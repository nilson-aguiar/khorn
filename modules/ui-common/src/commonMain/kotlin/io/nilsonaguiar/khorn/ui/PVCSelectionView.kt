package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.nilsonaguiar.khorn.core.LonghornService

class PVCSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val longhornService: LonghornService,
) : ComposeView {
    @Composable
    override fun content() {
        LaunchedEffect(state.selectedNamespace) {
            state.viewShortcuts = listOf("Enter Select", "Esc Back")
            state.pvcs = longhornService.listPVCs(state.selectedNamespace).map { it.name }
        }

        val focusCount = state.pvcs.size + 1
        LaunchedEffect(state.pvcs) {
            state.focusCount = focusCount
        }

        LaunchedEffect(state.focusIndex, state.pvcs) {
            state.onEnter = {
                if (state.focusIndex < state.pvcs.size) {
                    val pvc = state.pvcs[state.focusIndex]
                    state.selectedPVC = pvc
                    navController.navigateTo(Screen.SnapshotBackup)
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

        LaunchedEffect(state.pvcs) {
            state.onNumber = { num ->
                if (num > 0 && num <= state.pvcs.size) {
                    val pvc = state.pvcs[num - 1]
                    state.selectedPVC = pvc
                    navController.navigateTo(Screen.SnapshotBackup)
                }
            }
        }

        Column {
            khornText("Select PVC - Namespace: ${state.selectedNamespace ?: "Unknown"}", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            if (state.pvcs.isEmpty()) {
                khornText("Loading PVCs...")
            } else {
                state.pvcs.forEachIndexed { index, pvc ->
                    khornListItem(
                        text = "${index + 1}. $pvc",
                        isSelected = state.selectedPVC == pvc,
                        isFocused = state.focusIndex == index,
                        onClick = {
                            state.selectedPVC = pvc
                            navController.navigateTo(Screen.SnapshotBackup)
                        },
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            khornButton(
                "Back",
                onClick = { navController.goBack() },
                isFocused = state.focusIndex == state.pvcs.size,
            )
            Spacer(modifier = Modifier.height(8.dp))
            khornText("Tab: Navigate, Enter/Numbers: Select, Esc: Back", style = MonospaceTypography.labelSmall)
        }
    }
}
