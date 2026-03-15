package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class PVCSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState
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

        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Select PVC - Namespace: ${state.selectedNamespace ?: "Unknown"}")
            Text("---------------------------------------------------------")
            Text("")
            if (state.pvcs.isEmpty()) {
                Text("Loading PVCs...")
            } else {
                state.pvcs.forEachIndexed { index, pvc ->
                    Text(if (state.focusIndex == index) "> ${index + 1}. $pvc" else "  ${index + 1}. $pvc")
                }
            }
            Text("")
            Text(if (state.focusIndex == state.pvcs.size) "> B. Back" else "  B. Back")
            Text("")
            Text("Tab: Navigate, Enter: Select, Numbers: Shortcut")
            Text("")
            Text("Current Screen: PVC Selection")
        }
    }
}
