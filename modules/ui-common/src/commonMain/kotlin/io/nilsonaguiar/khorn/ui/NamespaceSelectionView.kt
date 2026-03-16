package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import io.nilsonaguiar.khorn.NamespaceInfo
import io.nilsonaguiar.khorn.core.ListNamespacesUseCase

class NamespaceSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val listNamespacesUseCase: ListNamespacesUseCase,
) : ComposeView {
    @Composable
    override fun content() {
        LaunchedEffect(Unit) {
            state.viewShortcuts = listOf("Enter Select", "Esc Back", "/ Search")
            val info = listNamespacesUseCase.execute()
            state.namespacesInfo = info
            state.namespaces = info.map { it.name }
        }

        LaunchedEffect(state.namespacesInfo, state.searchQuery) {
            val filtered =
                if (state.searchQuery.isEmpty()) {
                    state.namespacesInfo
                } else {
                    state.namespacesInfo.filter {
                        it.name.contains(state.searchQuery, ignoreCase = true)
                    }
                }
            state.focusCount = filtered.size
        }

        LaunchedEffect(state.focusIndex, state.namespacesInfo, state.searchQuery) {
            val filtered =
                if (state.searchQuery.isEmpty()) {
                    state.namespacesInfo
                } else {
                    state.namespacesInfo.filter {
                        it.name.contains(state.searchQuery, ignoreCase = true)
                    }
                }
            state.onEnter = {
                if (state.focusIndex in filtered.indices) {
                    val ns = filtered[state.focusIndex]
                    state.selectedNamespace = ns.name
                    navController.navigateTo(Screen.PVCSelection)
                }
            }
        }

        LaunchedEffect(Unit) {
            state.onBack = {
                if (state.isSearchMode) {
                    state.isSearchMode = false
                    state.searchQuery = ""
                } else {
                    navController.goBack()
                }
            }
        }

        val columns =
            remember {
                listOf(
                    TableColumn<NamespaceInfo>("Namespace", 0.7f) { it.name },
                    TableColumn<NamespaceInfo>("PVCs", 0.3f) { it.pvcCount.toString() },
                )
            }

        val filteredItems =
            if (state.searchQuery.isEmpty()) {
                state.namespacesInfo
            } else {
                state.namespacesInfo.filter {
                    it.name.contains(state.searchQuery, ignoreCase = true)
                }
            }

        Column {
            if (filteredItems.isEmpty()) {
                if (state.namespacesInfo.isEmpty()) {
                    khornText("Loading namespaces...", style = MonospaceTypography.bodyMedium)
                } else {
                    khornText("No namespaces matching '${state.searchQuery}'", style = MonospaceTypography.bodyMedium)
                }
            } else {
                khornResourceTable(
                    columns = columns,
                    items = filteredItems,
                    selectedIndex = state.focusIndex,
                    state = state,
                    onItemSelected = { index, ns ->
                        state.selectedNamespace = ns.name
                        navController.navigateTo(Screen.PVCSelection)
                    },
                )
            }
        }
    }
}
