package io.nilsonaguiar.longhorn.ui

import org.junit.jupiter.api.Test

class SnapshotBackupViewTest {

    @Test
    fun `should instantiate SnapshotBackupView`() {
        val navController = NavigationController(Screen.MainMenu)
        val state = GlobalUIState()
        val view = SnapshotBackupView(navController, state)
    }
}
