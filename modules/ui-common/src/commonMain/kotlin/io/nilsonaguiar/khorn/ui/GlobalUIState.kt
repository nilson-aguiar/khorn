package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class GlobalUIState {
    var selectedNamespace by mutableStateOf<String?>(null)
    var selectedPVC by mutableStateOf<String?>(null)
    var namespaces by mutableStateOf<List<String>>(emptyList())
    var pvcs by mutableStateOf<List<String>>(emptyList())
    var snapshots by mutableStateOf<List<String>>(emptyList())
    var backups by mutableStateOf<List<String>>(emptyList())
}
