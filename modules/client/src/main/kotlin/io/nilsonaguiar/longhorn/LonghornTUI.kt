package io.nilsonaguiar.longhorn

import androidx.compose.runtime.Composable
import io.nilsonaguiar.longhorn.core.LonghornService
import io.nilsonaguiar.longhorn.ui.*

class LonghornTUI(private val longhornService: LonghornService) {
    private val state = GlobalUIState()
    private val navController = NavigationController(Screen.MainMenu)

    @Composable
    fun Content() {
        when (navController.currentScreen) {
            is Screen.MainMenu -> MainMenuView(navController).Content()
            is Screen.NamespaceSelection -> NamespaceSelectionView(navController, state).Content()
            is Screen.PVCSelection -> PVCSelectionView(navController, state).Content()
            is Screen.SnapshotBackup -> SnapshotBackupView(navController, state).Content()
            is Screen.RestoreSnapshot -> RestoreSnapshotView(navController, state).Content()
        }
    }
}
