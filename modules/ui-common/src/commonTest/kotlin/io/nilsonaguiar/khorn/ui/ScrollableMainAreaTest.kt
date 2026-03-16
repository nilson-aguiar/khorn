package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class ScrollableMainAreaTest {
    @Test
    fun `ScrollableMainArea holds content`() {
        val content: @Composable () -> Unit = @Composable { }
        val area = ScrollableMainArea(content)
        
        assertThat(area.mainContent).isEqualTo(content)
    }
}
