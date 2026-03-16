package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

class MainShell(
    val header: @Composable () -> Unit,
    val mainContent: @Composable () -> Unit,
    val footer: @Composable () -> Unit,
) : ComposeView {

    @Composable
    override fun content() {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxWidth()) {
                header()
            }
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                mainContent()
            }
            Box(modifier = Modifier.fillMaxWidth()) {
                footer()
            }
        }
    }
}
