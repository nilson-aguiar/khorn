package io.nilsonaguiar.longhorn.ui

import androidx.compose.runtime.Composable
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class PVCSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Select PVC - Namespace: ${state.selectedNamespace ?: "Unknown"}")
            Text("---------------------------------------------------------")
            Text("")
            if (state.pvcs.isEmpty()) {
                Text("Loading PVCs...")
            } else {
                state.pvcs.forEachIndexed { index, pvc ->
                    Text("${index + 1}. $pvc")
                }
            }
            Text("")
            Text("B. Back")
            Text("")
            Text("Current Screen: PVC Selection")
        }
    }
}
