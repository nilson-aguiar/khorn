package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainMenuView(private val navController: NavigationController) : ComposeView {
    @Composable
    override fun Content() {
        Column {
            KhornText("Main Menu", style = MonospaceTypography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            KhornListItem(
                text = "1. Select Namespace",
                isSelected = false,
                onClick = { navController.navigateTo(Screen.NamespaceSelection) }
            )
            KhornListItem(
                text = "2. Exit",
                isSelected = false,
                onClick = { /* handled at app level */ }
            )
            Spacer(modifier = Modifier.height(16.dp))
            KhornText("Use mouse or keyboard (coming soon) to navigate.", style = MonospaceTypography.labelSmall)
        }
    }
}
