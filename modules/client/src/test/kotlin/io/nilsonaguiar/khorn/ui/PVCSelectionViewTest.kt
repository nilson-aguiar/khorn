package io.nilsonaguiar.khorn.ui

import org.junit.jupiter.api.Test

class PVCSelectionViewTest {

    @Test
    fun `should instantiate PVCSelectionView`() {
        val navController = NavigationController(Screen.MainMenu)
        val state = GlobalUIState()
        val view = PVCSelectionView(navController, state)
    }
}
