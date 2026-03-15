package io.nilsonaguiar.longhorn.ui

import androidx.compose.runtime.Composable
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class RestoreSnapshotView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Restore Snapshot")
            Text("----------------")
            Text("")
            Text("Snapshot: ${state.snapshots.firstOrNull() ?: "None selected"}")
            Text("Original PVC: ${state.selectedPVC ?: "Unknown"}")
            Text("")
            Text("Target PVC Name: [Input not implemented yet]")
            Text("")
            Text("R. Restore")
            Text("C. Cancel")
            Text("")
            Text("Current Screen: Restore Snapshot")
        }
    }
}
