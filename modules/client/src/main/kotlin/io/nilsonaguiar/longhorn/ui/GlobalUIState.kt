package io.nilsonaguiar.longhorn.ui

class GlobalUIState {
    var selectedNamespace: String? = null
    var selectedPVC: String? = null
    var namespaces: List<String> = emptyList()
    var pvcs: List<String> = emptyList()
    var snapshots: List<String> = emptyList()
    var backups: List<String> = emptyList()
}
