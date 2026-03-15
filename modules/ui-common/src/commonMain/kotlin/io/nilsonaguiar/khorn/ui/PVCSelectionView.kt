package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class PVCSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
) : ComposeView {
    @Composable
    override fun Content() {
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
            KhornText("Select PVC - Namespace: ${state.selectedNamespace ?: "Unknown"}", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            if (state.pvcs.isEmpty()) {
                KhornText("Loading PVCs...")
            } else {
                state.pvcs.forEachIndexed { index, pvc ->
                    KhornListItem(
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
            KhornButton(
                "Back",
                onClick = { navController.goBack() },
                isFocused = state.focusIndex == state.pvcs.size,
            )
            Spacer(modifier = Modifier.height(8.dp))
            KhornText("Tab: Navigate, Enter/Numbers: Select, Esc: Back", style = MonospaceTypography.labelSmall)
        }
    }
}
