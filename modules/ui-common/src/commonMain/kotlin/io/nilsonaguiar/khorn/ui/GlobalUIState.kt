package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.nilsonaguiar.khorn.NamespaceInfo
import io.nilsonaguiar.khorn.PVCInfo

class GlobalUIState {
    val scrollState = ScrollState(0)
    var selectedCluster by mutableStateOf<String?>(null)
    var selectedNamespace by mutableStateOf<String?>(null)
    var selectedPVC by mutableStateOf<String?>(null)
    var clusters by mutableStateOf<List<String>>(emptyList())
    var namespaces by mutableStateOf<List<String>>(emptyList())
    var namespacesInfo by mutableStateOf<List<NamespaceInfo>>(emptyList())
    var pvcs by mutableStateOf<List<String>>(emptyList())
    var pvcsInfo by mutableStateOf<List<PVCInfo>>(emptyList())
    var snapshots by mutableStateOf<List<String>>(emptyList())
    var backups by mutableStateOf<List<String>>(emptyList())
    var viewShortcuts by mutableStateOf<List<String>>(emptyList())
    var searchQuery by mutableStateOf("")
    var isSearchMode by mutableStateOf(false)
    var commandQuery by mutableStateOf("")
    var isCommandMode by mutableStateOf(false)
    var focusIndex by mutableStateOf(0)
    var focusCount by mutableStateOf(0)
    var onEnter: (() -> Unit)? by mutableStateOf(null)
    var onBack: (() -> Unit)? by mutableStateOf(null)
    var onNumber: ((Int) -> Unit)? by mutableStateOf(null)

    // Properties for scroll adjustment
    var focusYInRoot by mutableStateOf(0f)
    var focusHeight by mutableStateOf(0f)
    var viewportYInRoot by mutableStateOf(0f)
    var stickyHeaderColumns by mutableStateOf<List<TableColumn<*>>?>(null)

    suspend fun adjustScroll(viewportHeight: Int) {
        if (viewportHeight <= 0) return
        val currentScroll = scrollState.value
        val itemTopInRoot = focusYInRoot
        val itemBottomInRoot = focusYInRoot + focusHeight

        val viewportTopInRoot = viewportYInRoot
        val viewportBottomInRoot = viewportYInRoot + viewportHeight

        if (itemTopInRoot < viewportTopInRoot) {
            scrollState.scrollTo((currentScroll - (viewportTopInRoot - itemTopInRoot)).toInt().coerceAtLeast(0))
        } else if (itemBottomInRoot > viewportBottomInRoot) {
            scrollState.scrollTo((currentScroll + (itemBottomInRoot - viewportBottomInRoot)).toInt().coerceAtMost(scrollState.maxValue))
        }
    }

    fun navigateFocus(forward: Boolean) {
        if (focusCount <= 0) return
        if (forward) {
            focusIndex = (focusIndex + 1) % focusCount
        } else {
            focusIndex = if (focusIndex - 1 < 0) focusCount - 1 else focusIndex - 1
        }
    }

    fun resetFocus() {
        focusIndex = 0
    }

    fun handleEnter() {
        onEnter?.invoke()
    }

    fun handleBack() {
        onBack?.invoke()
    }

    fun handleNumber(number: Int) {
        onNumber?.invoke(number)
    }
}
