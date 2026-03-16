package io.nilsonaguiar.khorn.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.key.utf16CodePoint
import io.nilsonaguiar.khorn.core.LonghornService

@Composable
fun khornApp(
    navController: NavigationController,
    state: GlobalUIState,
    longhornService: LonghornService,
    onExitRequest: () -> Unit,
) {
    val focusRequester = remember { FocusRequester() }

    khornTheme {
        khornSurface(
            modifier =
                Modifier
                    .onKeyEvent { event ->
                        if (event.type == KeyEventType.KeyDown) {
                            when (event.key) {
                                Key.Tab -> {
                                    state.navigateFocus(forward = !event.isShiftPressed)
                                    true
                                }

                                Key.DirectionDown -> {
                                    state.navigateFocus(forward = true)
                                    true
                                }

                                Key.DirectionUp -> {
                                    state.navigateFocus(forward = false)
                                    true
                                }

                                Key.Enter -> {
                                    state.handleEnter()
                                    true
                                }

                                Key.Escape -> {
                                    state.handleBack()
                                    true
                                }

                                else -> {
                                    val char = event.utf16CodePoint.toChar()
                                    if (char in '1'..'9') {
                                        state.handleNumber(char.toString().toInt())
                                        true
                                    } else {
                                        false
                                    }
                                }
                            }
                        } else {
                            false
                        }
                    }.focusRequester(focusRequester),
        ) {
            val breadcrumbs = navController.getBreadcrumbs()
            val commonShortcuts = listOf("? Help", "/ Search", "Esc Back", "Q Quit")
            val allShortcuts = state.viewShortcuts + commonShortcuts
            
            MainShell(
                header = {
                    NavigationHeader(
                        context = "minikube", // For now hardcoded, can be improved later
                        namespace = state.selectedNamespace ?: "all",
                        breadcrumbs = breadcrumbs
                    ).content()
                },
                mainContent = {
                    ScrollableMainArea(state) {
                        when (navController.currentScreen) {
                            is Screen.MainMenu -> MainMenuView(navController, state, onExitRequest).content()
                            is Screen.NamespaceSelection -> NamespaceSelectionView(navController, state, longhornService).content()
                            is Screen.PVCSelection -> PVCSelectionView(navController, state, longhornService).content()
                            is Screen.SnapshotBackup -> SnapshotBackupView(navController, state, longhornService).content()
                            is Screen.RestoreSnapshot -> RestoreSnapshotView(navController, state).content()
                        }
                    }.content()
                },
                footer = {
                    ShortcutsFooter(allShortcuts.distinct()).content()
                }
            ).content()
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    LaunchedEffect(navController.currentScreen) {
        state.scrollState.scrollTo(0)
    }
}
