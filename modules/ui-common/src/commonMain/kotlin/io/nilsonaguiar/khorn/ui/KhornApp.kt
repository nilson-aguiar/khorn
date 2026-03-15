package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable

@Composable
fun KhornApp(
    navController: NavigationController,
    state: GlobalUIState,
    onExitRequest: () -> Unit
) {
    KhornTheme {
        KhornSurface {
            when (navController.currentScreen) {
                is Screen.MainMenu -> MainMenuView(navController, state, onExitRequest).Content()
                is Screen.NamespaceSelection -> NamespaceSelectionView(navController, state).Content()
                is Screen.PVCSelection -> PVCSelectionView(navController, state).Content()
                is Screen.SnapshotBackup -> SnapshotBackupView(navController, state).Content()
                is Screen.RestoreSnapshot -> RestoreSnapshotView(navController, state).Content()
            }
        }
    }
}
