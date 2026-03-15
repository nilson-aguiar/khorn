package io.nilsonaguiar.khorn.ui

import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.Test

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
    fun `should update namespaces list`() {
        val state = GlobalUIState()
        val namespaces = listOf("default", "kube-system")
        state.namespaces = namespaces
        assertEquals(namespaces, state.namespaces)
    }
}
