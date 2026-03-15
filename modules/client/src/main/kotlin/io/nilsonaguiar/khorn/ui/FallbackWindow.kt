package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

@Composable
fun FallbackContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("No terminal detected. Fallback window active.")
    }
}

fun runFallbackWindow() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "khorn - Fallback Mode"
    ) {
        FallbackContent()
    }
}
