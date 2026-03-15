package io.nilsonaguiar.khorn.ui

import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.Test
import kotlin.test.assertTrue

class GlobalUIStateTest {

    @Test
    fun `should start with default values`() {
        val state = GlobalUIState()
        assertNull(state.selectedNamespace)
        assertNull(state.selectedPVC)
        assertEquals(emptyList<String>(), state.namespaces)
    }

    @Test
    fun `should update selected namespace`() {
        val state = GlobalUIState()
        state.selectedNamespace = "default"
        assertEquals("default", state.selectedNamespace)
    }

    @Test
    fun `should update focusIndex`() {
        val state = GlobalUIState()
        assertEquals(0, state.focusIndex)
        state.focusIndex = 5
        assertEquals(5, state.focusIndex)
    }

    @Test
    fun `should navigate focus forward`() {
        val state = GlobalUIState()
        state.focusCount = 3
        state.focusIndex = 0
        state.navigateFocus(true)
        assertEquals(1, state.focusIndex)
    }

    @Test
    fun `should navigate focus backward`() {
        val state = GlobalUIState()
        state.focusCount = 3
        state.focusIndex = 0
        state.navigateFocus(false)
        assertEquals(2, state.focusIndex)
    }

    @Test
    fun `should invoke onNumber`() {
        val state = GlobalUIState()
        var receivedNumber = -1
        state.onNumber = { receivedNumber = it }
        state.handleNumber(5)
        assertEquals(5, receivedNumber)
    }

    @Test
    fun `should invoke onEnter`() {
        val state = GlobalUIState()
        var invoked = false
        state.onEnter = { invoked = true }
        state.handleEnter()
        assertTrue(invoked)
    }

    @Test
    fun `should invoke onBack`() {
        val state = GlobalUIState()
        var invoked = false
        state.onBack = { invoked = true }
        state.handleBack()
        assertTrue(invoked)
    }
}
