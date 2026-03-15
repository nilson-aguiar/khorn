package io.nilsonaguiar.longhorn.ui

import org.junit.jupiter.api.Test

class RestoreSnapshotViewTest {

    @Test
    fun `should instantiate RestoreSnapshotView`() {
        val navController = NavigationController(Screen.MainMenu)
        val state = GlobalUIState()
        val view = RestoreSnapshotView(navController, state)
    }
}
