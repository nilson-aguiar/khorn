package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

class ScrollableMainArea(
    val mainContent: @Composable () -> Unit,
) : ComposeView {

    @Composable
    override fun content() {
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
        ) {
            mainContent()
        }
    }
}
