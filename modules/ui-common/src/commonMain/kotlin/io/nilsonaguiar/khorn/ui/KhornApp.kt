package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun KhornApp(navController: NavigationController, state: GlobalUIState) {
    KhornTheme {
        KhornSurface {
            Column {
                KhornText("khorn (Longhorn Manager)", style = MonospaceTypography.titleLarge)
                KhornText("-".repeat(25))
                Spacer(modifier = Modifier.height(16.dp))

                when (navController.currentScreen) {
                    is Screen.MainMenu -> {
                        KhornText("Main Menu", style = MonospaceTypography.bodyLarge)
                        Spacer(modifier = Modifier.height(16.dp))
                        KhornListItem("Select Namespace", isSelected = false, onClick = {
                            navController.navigateTo(Screen.NamespaceSelection)
                        })
                        KhornListItem("Exit", isSelected = false, onClick = { /* exit handled at app level */ })
                    }
                    is Screen.NamespaceSelection -> {
                        KhornText("Select Namespace (COMING SOON)", style = MonospaceTypography.bodyLarge)
                        KhornButton("Back", onClick = { navController.goBack() })
                    }
                    else -> {
                        KhornText("Screen not yet implemented", style = MonospaceTypography.bodyLarge)
                        KhornButton("Back", onClick = { navController.goBack() })
                    }
                }
            }
        }
    }
}
