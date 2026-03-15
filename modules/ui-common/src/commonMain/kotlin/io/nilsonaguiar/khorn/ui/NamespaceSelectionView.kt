package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class NamespaceSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        Column {
            KhornText("Select Namespace", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            if (state.namespaces.isEmpty()) {
                KhornText("Loading namespaces...")
            } else {
                state.namespaces.forEach { ns ->
                    KhornListItem(
                        text = ns,
                        isSelected = state.selectedNamespace == ns,
                        onClick = {
                            state.selectedNamespace = ns
                            navController.navigateTo(Screen.PVCSelection)
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            KhornButton("Back", onClick = { navController.goBack() })
        }
    }
}
