package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.nilsonaguiar.khorn.core.KubernetesContextService

class ClusterSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val contextService: KubernetesContextService,
) : ComposeView {
    @Composable
    override fun content() {
        val clusters = state.clusters

        LaunchedEffect(Unit) {
            val fetched = contextService.listContexts()
            state.clusters = fetched
            state.focusCount = fetched.size
            state.viewShortcuts = fetched.mapIndexed { index, name -> "${index + 1} $name" }
        }

        LaunchedEffect(state.focusIndex, state.clusters) {
            state.onEnter = {
                if (state.focusIndex in state.clusters.indices) {
                    val selected = state.clusters[state.focusIndex]
                    state.selectedCluster = selected
                    contextService.switchContext(selected)
                    navController.navigateTo(Screen.MainMenu)
                }
            }
        }

        LaunchedEffect(Unit) {
            state.onNumber = { num ->
                if (num - 1 in state.clusters.indices) {
                    val selected = state.clusters[num - 1]
                    state.selectedCluster = selected
                    contextService.switchContext(selected)
                    navController.navigateTo(Screen.MainMenu)
                }
            }
        }

        Column {
            khornText("Select Cluster", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            if (clusters.isEmpty()) {
                khornText("No clusters found in kubeconfig.", style = MonospaceTypography.bodyMedium)
            } else {
                clusters.forEachIndexed { index, name ->
                    khornListItem(
                        text = "${index + 1}. $name",
                        isSelected = state.selectedCluster == name,
                        isFocused = state.focusIndex == index,
                        state = state,
                        onClick = {
                            state.selectedCluster = name
                            contextService.switchContext(name)
                            navController.navigateTo(Screen.MainMenu)
                        },
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            khornText("Use Tab/Arrows to navigate, Enter to select.", style = MonospaceTypography.labelSmall)
        }
    }
}
