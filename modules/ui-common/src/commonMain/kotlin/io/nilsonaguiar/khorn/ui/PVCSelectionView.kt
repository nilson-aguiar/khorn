package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class PVCSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column {
            KhornText("Select PVC - Namespace: ${state.selectedNamespace ?: "Unknown"}", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            if (state.pvcs.isEmpty()) {
                KhornText("Loading PVCs...")
            } else {
                state.pvcs.forEach { pvc ->
                    KhornListItem(
                        text = pvc,
                        isSelected = state.selectedPVC == pvc,
                        onClick = {
                            state.selectedPVC = pvc
                            navController.navigateTo(Screen.SnapshotBackup)
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            KhornButton("Back", onClick = { navController.goBack() })
        }
    }
}
