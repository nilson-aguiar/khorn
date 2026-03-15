package io.nilsonaguiar.longhorn.ui

import org.junit.jupiter.api.Test

class NamespaceSelectionViewTest {

    @Test
    fun `should instantiate NamespaceSelectionView`() {
        val navController = NavigationController(Screen.MainMenu)
        val state = GlobalUIState()
        val view = NamespaceSelectionView(navController, state)
        // Similar to MainMenuView, we'll focus on state transitions later.
    }
}
