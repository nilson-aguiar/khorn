package io.nilsonaguiar.longhorn.ui

import androidx.compose.runtime.Composable
import com.jakewharton.mosaic.layout.padding
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text
import com.jakewharton.mosaic.ui.Box

class MainMenuView(private val navController: NavigationController) : ComposeView {

    @Composable
    override fun Content() {
        Column(modifier = com.jakewharton.mosaic.modifier.Modifier.padding(1)) {
            Text("Longhorn Snapshot & Backup Manager")
            Text("----------------------------------")
            Text("")
            Text("1. Select Namespace")
            Text("2. Exit")
            Text("")
            Text("Current Screen: Main Menu")
        }
    }
}
