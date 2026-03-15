package io.nilsonaguiar.khorn.ui

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MainMenuViewTest {

    @Test
    fun `should have the correct title`() {
        val navController = NavigationController(Screen.MainMenu)
        val view = MainMenuView(navController)
        assertEquals("khorn (Longhorn Manager)", view.title)
    }
}
