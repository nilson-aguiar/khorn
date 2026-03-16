package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import org.assertj.core.api.Assertions.assertThat
import kotlin.test.Test

class MainShellTest {
    @Test
    fun `MainShell structure handles slots correctly`() {
        val header: @Composable () -> Unit = @Composable { }
        val content: @Composable () -> Unit = @Composable { }
        val footer: @Composable () -> Unit = @Composable { }
        
        val shell = MainShell(header, content, footer)
        
        assertThat(shell).isNotNull
        assertThat(shell.header).isEqualTo(header)
        assertThat(shell.mainContent).isEqualTo(content)
    }
}
