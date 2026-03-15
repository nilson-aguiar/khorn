package io.nilsonaguiar.khorn.ui

import kotlin.test.assertEquals
import kotlin.test.Test

class NavigationControllerTest {

    @Test
    fun `should start with the initial screen`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }

    @Test
    fun `should navigate to a new screen`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        navController.navigateTo(Screen.NamespaceSelection)
        assertEquals(Screen.NamespaceSelection, navController.currentScreen)
    }

    @Test
    fun `should go back to the previous screen`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        navController.navigateTo(Screen.NamespaceSelection)
        navController.goBack()
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }

    @Test
    fun `should not go back if no previous screen exists`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        navController.goBack()
        assertEquals(Screen.MainMenu, navController.currentScreen)
    }

    @Test
    fun `should reset focus on navigateTo`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        state.focusIndex = 5
        navController.navigateTo(Screen.NamespaceSelection)
        assertEquals(0, state.focusIndex)
    }

    @Test
    fun `should reset focus on goBack`() {
        val state = GlobalUIState()
        val navController = NavigationController(Screen.MainMenu, state)
        navController.navigateTo(Screen.NamespaceSelection)
        state.focusIndex = 3
        navController.goBack()
        assertEquals(0, state.focusIndex)
    }
}
