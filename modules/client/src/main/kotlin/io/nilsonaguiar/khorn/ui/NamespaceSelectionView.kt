package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text

class NamespaceSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState
) : ComposeView {

    @Composable
    override fun Content() {
        val focusCount = state.namespaces.size + 1
        LaunchedEffect(state.namespaces) {
            state.focusCount = focusCount
        }

        LaunchedEffect(state.focusIndex, state.namespaces) {
            state.onEnter = {
                if (state.focusIndex < state.namespaces.size) {
                    val ns = state.namespaces[state.focusIndex]
                    state.selectedNamespace = ns
                    navController.navigateTo(Screen.PVCSelection)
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

        LaunchedEffect(state.namespaces) {
            state.onNumber = { num ->
                if (num > 0 && num <= state.namespaces.size) {
                    val ns = state.namespaces[num - 1]
                    state.selectedNamespace = ns
                    navController.navigateTo(Screen.PVCSelection)
                }
            }
        }

        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Select Namespace")
            Text("----------------")
            Text("")
            if (state.namespaces.isEmpty()) {
                Text("Loading namespaces...")
            } else {
                state.namespaces.forEachIndexed { index, ns ->
                    Text(if (state.focusIndex == index) "> ${index + 1}. $ns" else "  ${index + 1}. $ns")
                }
            }
            Text("")
            Text(if (state.focusIndex == state.namespaces.size) "> B. Back" else "  B. Back")
            Text("")
            Text("Tab: Navigate, Enter: Select, Numbers: Shortcut")
            Text("")
            Text("Current Screen: Namespace Selection")
        }
    }
}
