package io.nilsonaguiar.khorn.ui

import androidx.compose.ui.text.font.FontFamily
import kotlin.test.Test
import kotlin.test.assertEquals

class ThemeTest {
    @Test
    fun `verify typography is monospace`() {
        assertEquals(FontFamily.Monospace, MonospaceTypography.bodyLarge.fontFamily)
        assertEquals(FontFamily.Monospace, MonospaceTypography.titleLarge.fontFamily)
        assertEquals(FontFamily.Monospace, MonospaceTypography.labelSmall.fontFamily)
    }
}
