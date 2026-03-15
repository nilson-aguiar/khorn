package io.nilsonaguiar.longhorn.ui

import androidx.compose.runtime.Composable
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class NamespaceSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Select Namespace")
            Text("----------------")
            Text("")
            if (state.namespaces.isEmpty()) {
                Text("Loading namespaces...")
            } else {
                state.namespaces.forEachIndexed { index, ns ->
                    Text("${index + 1}. $ns")
                }
            }
            Text("")
            Text("B. Back")
            Text("")
            Text("Current Screen: Namespace Selection")
        }
    }
}
