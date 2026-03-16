package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.nilsonaguiar.khorn.PVCInfo
import io.nilsonaguiar.khorn.core.LonghornService
import java.time.Duration
import java.time.Instant

class PVCSelectionView(
    private val navController: NavigationController,
    private val state: GlobalUIState,
    private val longhornService: LonghornService,
) : ComposeView {
    @Composable
    override fun content() {
        LaunchedEffect(state.selectedNamespace) {
            state.viewShortcuts = listOf("Enter Select", "Esc Back", "/ Search", "0 All NS")
            val info = longhornService.listPVCs(state.selectedNamespace)
            state.pvcsInfo = info
            state.pvcs = info.map { it.name }
            state.focusIndex = 0 // Reset focus on namespace change
        }

        LaunchedEffect(state.pvcsInfo, state.searchQuery) {
            val filtered = if (state.searchQuery.isEmpty()) {
                state.pvcsInfo
            } else {
                state.pvcsInfo.filter { 
                    it.name.contains(state.searchQuery, ignoreCase = true) || 
                    it.namespace.contains(state.searchQuery, ignoreCase = true) 
                }
            }
            state.focusCount = filtered.size
        }

        LaunchedEffect(state.focusIndex, state.pvcsInfo, state.searchQuery) {
            val filtered = if (state.searchQuery.isEmpty()) {
                state.pvcsInfo
            } else {
                state.pvcsInfo.filter { 
                    it.name.contains(state.searchQuery, ignoreCase = true) || 
                    it.namespace.contains(state.searchQuery, ignoreCase = true) 
                }
            }
            state.onEnter = {
                if (state.focusIndex in filtered.indices) {
                    val pvc = filtered[state.focusIndex]
                    state.selectedPVC = pvc.name
                    navController.navigateTo(Screen.SnapshotBackup)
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

        LaunchedEffect(Unit) {
            state.onNumber = { num ->
                if (num == 0) {
                    state.selectedNamespace = null
                    // Trigger refresh
                }
            }
        }

        val columns = remember {
            listOf(
                TableColumn<PVCInfo>("Namespace", 0.2f) { it.namespace },
                TableColumn<PVCInfo>("Name", 0.3f) { it.name },
                TableColumn<PVCInfo>("Status", 0.15f) { it.status ?: "Unknown" },
                TableColumn<PVCInfo>("Size", 0.15f) { it.size ?: "N/A" },
                TableColumn<PVCInfo>("Snap", 0.1f) { it.snapshots.toString() },
                TableColumn<PVCInfo>("Age", 0.15f) { formatAge(it.creationTimestamp) }
            )
        }

        val filteredItems = if (state.searchQuery.isEmpty()) {
            state.pvcsInfo
        } else {
            state.pvcsInfo.filter { 
                it.name.contains(state.searchQuery, ignoreCase = true) || 
                it.namespace.contains(state.searchQuery, ignoreCase = true) 
            }
        }

        Column {
            khornText("PersistentVolumeClaims", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            if (filteredItems.isEmpty()) {
                if (state.pvcsInfo.isEmpty()) {
                    khornText("Loading PVCs...", style = MonospaceTypography.bodyMedium)
                } else {
                    khornText("No PVCs matching '${state.searchQuery}'", style = MonospaceTypography.bodyMedium)
                }
            } else {
                khornResourceTable(
                    columns = columns,
                    items = filteredItems,
                    selectedIndex = state.focusIndex,
                    state = state,
                    onItemSelected = { index, pvc ->
                        state.selectedPVC = pvc.name
                        navController.navigateTo(Screen.SnapshotBackup)
                    }
                )
            }
        }
    }

    private fun formatAge(timestamp: Instant?): String {
        if (timestamp == null) return "Unknown"
        val duration = Duration.between(timestamp, Instant.now())
        val days = duration.toDays()
        if (days > 0) return "${days}d"
        val hours = duration.toHours()
        if (hours > 0) return "${hours}h"
        val minutes = duration.toMinutes()
        return "${minutes}m"
    }
}
