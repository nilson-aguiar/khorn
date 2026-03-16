package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class GlobalUIState {
    val scrollState = ScrollState(0)
    var selectedNamespace by mutableStateOf<String?>(null)
    var selectedPVC by mutableStateOf<String?>(null)
    var namespaces by mutableStateOf<List<String>>(emptyList())
    var pvcs by mutableStateOf<List<String>>(emptyList())
    var snapshots by mutableStateOf<List<String>>(emptyList())
    var backups by mutableStateOf<List<String>>(emptyList())
    var viewShortcuts by mutableStateOf<List<String>>(emptyList())
    var focusIndex by mutableStateOf(0)
    var focusCount by mutableStateOf(0)
    var onEnter: (() -> Unit)? by mutableStateOf(null)
    var onBack: (() -> Unit)? by mutableStateOf(null)
    var onNumber: ((Int) -> Unit)? by mutableStateOf(null)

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
        // We can't use CoroutineScope here easily as this is not a @Composable
        // But we can reset it to 0 immediately (non-animated)
        // GlobalUIState is not a Composable, but ScrollState.value is not a state itself, 
        // it's a value in a scrollable. Actually ScrollState is not designed to be mutated this way 
        // outside of a Coroutine scope for animations, but we can try to find a way.
        // For now, let's just use the simplest approach.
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
