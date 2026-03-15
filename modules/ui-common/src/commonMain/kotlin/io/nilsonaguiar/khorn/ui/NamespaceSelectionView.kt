package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class NamespaceSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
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

        Column {
            KhornText("Select Namespace", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            if (state.namespaces.isEmpty()) {
                KhornText("Loading namespaces...")
            } else {
                state.namespaces.forEachIndexed { index, ns ->
                    KhornListItem(
                        text = "${index + 1}. $ns",
                        isSelected = state.selectedNamespace == ns,
                        isFocused = state.focusIndex == index,
                        onClick = {
                            state.selectedNamespace = ns
                            navController.navigateTo(Screen.PVCSelection)
                        },
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            KhornButton(
                "Back",
                onClick = { navController.goBack() },
                isFocused = state.focusIndex == state.namespaces.size,
            )
        }
    }
}
