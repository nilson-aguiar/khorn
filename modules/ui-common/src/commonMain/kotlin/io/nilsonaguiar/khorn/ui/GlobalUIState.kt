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
