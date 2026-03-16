package io.nilsonaguiar.khorn.ui

import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class ShortcutsFooterTest {
    @Test
    fun `ShortcutsFooter holds correct shortcuts`() {
        val shortcuts = listOf("? Help", "/ Search", "Esc Back")
        val footer = ShortcutsFooter(shortcuts)
        
        assertThat(footer.shortcuts).containsExactly("? Help", "/ Search", "Esc Back")
    }
}
