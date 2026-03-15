package io.nilsonaguiar.longhorn.ui

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NavigationControllerTest {

    @Test
    fun `should start with the initial screen`() {
        val navController = NavigationController(Screen.MainMenu)
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }

    @Test
    fun `should navigate to a new screen`() {
        val navController = NavigationController(Screen.MainMenu)
        navController.navigateTo(Screen.NamespaceSelection)
        assertEquals(Screen.NamespaceSelection, navController.currentScreen)
    }

    @Test
    fun `should go back to the previous screen`() {
        val navController = NavigationController(Screen.MainMenu)
        navController.navigateTo(Screen.NamespaceSelection)
        navController.goBack()
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }

    @Test
    fun `should not go back if no previous screen exists`() {
        val navController = NavigationController(Screen.MainMenu)
        navController.goBack()
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }
}
