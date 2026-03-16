package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import io.nilsonaguiar.khorn.core.KubernetesContextService
import io.nilsonaguiar.khorn.core.ListBackupsUseCase
import io.nilsonaguiar.khorn.core.ListNamespacesUseCase
import io.nilsonaguiar.khorn.core.ListPVCsUseCase
import io.nilsonaguiar.khorn.core.ListSnapshotsUseCase
import io.nilsonaguiar.khorn.core.RestoreSnapshotUseCase

private fun Char.isPrintable(): Boolean = !this.isISOControl() && this != '\uFFFF'

@Composable
fun khornApp(
    navController: NavigationController,
    state: GlobalUIState,
    listNamespacesUseCase: ListNamespacesUseCase,
    listPVCsUseCase: ListPVCsUseCase,
    listSnapshotsUseCase: ListSnapshotsUseCase,
    listBackupsUseCase: ListBackupsUseCase,
    restoreSnapshotUseCase: RestoreSnapshotUseCase,
    contextService: KubernetesContextService,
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
                                    when {
                                        state.isSearchMode -> {
                                            state.isSearchMode = false
                                        }

                                        state.isCommandMode -> {
                                            if (state.commandQuery == "c") {
                                                navController.navigateTo(Screen.ClusterSelection)
                                            }
                                            state.isCommandMode = false
                                            state.commandQuery = ""
                                        }

                                        else -> {
                                            state.handleEnter()
                                        }
                                    }
                                    true
                                }

                                Key.Escape -> {
                                    when {
                                        state.isSearchMode -> {
                                            state.isSearchMode = false
                                            state.searchQuery = ""
                                        }

                                        state.isCommandMode -> {
                                            state.isCommandMode = false
                                            state.commandQuery = ""
                                        }

                                        else -> {
                                            state.handleBack()
                                        }
                                    }
                                    true
                                }

                                Key.Backspace -> {
                                    when {
                                        state.isSearchMode && state.searchQuery.isNotEmpty() -> {
                                            state.searchQuery = state.searchQuery.dropLast(1)
                                            true
                                        }

                                        state.isCommandMode && state.commandQuery.isNotEmpty() -> {
                                            state.commandQuery = state.commandQuery.dropLast(1)
                                            true
                                        }

                                        else -> {
                                            false
                                        }
                                    }
                                }

                                else -> {
                                    val char = event.utf16CodePoint.toChar()
                                    when {
                                        state.isSearchMode -> {
                                            if (char.isPrintable()) {
                                                state.searchQuery += char
                                                true
                                            } else {
                                                false
                                            }
                                        }

                                        state.isCommandMode -> {
                                            if (char.isPrintable()) {
                                                state.commandQuery += char
                                                true
                                            } else {
                                                false
                                            }
                                        }

                                        else -> {
                                            when {
                                                char == '/' -> {
                                                    state.isSearchMode = true
                                                    true
                                                }

                                                char == ':' -> {
                                                    state.isCommandMode = true
                                                    true
                                                }

                                                char == '0' -> {
                                                    state.handleNumber(0)
                                                    true
                                                }

                                                char == 'd' || char == 'D' -> {
                                                    // Placeholder for Describe
                                                    true
                                                }

                                                char == 'y' || char == 'Y' -> {
                                                    // Placeholder for YAML
                                                    true
                                                }

                                                char in '1'..'9' -> {
                                                    state.handleNumber(char.toString().toInt())
                                                    true
                                                }

                                                char == 'q' || char == 'Q' -> {
                                                    onExitRequest()
                                                    true
                                                }

                                                else -> {
                                                    false
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            false
                        }
                    }.focusRequester(focusRequester),
        ) {
            val breadcrumbs = navController.getBreadcrumbs()
            val commonShortcuts = listOf("? Help", "/ Search", ": Command", "Esc Back", "Q Quit")
            val allShortcuts = state.viewShortcuts + commonShortcuts

            MainShell(
                header = {
                    Column {
                        NavigationHeader(
                            context = state.selectedCluster ?: "unknown",
                            namespace = state.selectedNamespace ?: "all",
                            breadcrumbs = breadcrumbs,
                        ).content()

                        if (state.isSearchMode || state.searchQuery.isNotEmpty()) {
                            Row(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.secondary).padding(4.dp)) {
                                khornText("/", color = MaterialTheme.colorScheme.onSecondary)
                                khornText(state.searchQuery, color = MaterialTheme.colorScheme.onSecondary)
                                if (state.isSearchMode) {
                                    khornText("_", color = MaterialTheme.colorScheme.onSecondary)
                                }
                            }
                        }

                        if (state.isCommandMode || state.commandQuery.isNotEmpty()) {
                            Row(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.secondary).padding(4.dp)) {
                                khornText(":", color = MaterialTheme.colorScheme.onSecondary)
                                khornText(state.commandQuery, color = MaterialTheme.colorScheme.onSecondary)
                                if (state.isCommandMode) {
                                    khornText("_", color = MaterialTheme.colorScheme.onSecondary)
                                }
                            }
                        }
                    }
                },
                mainContent = {
                    ScrollableMainArea(state) {
                        when (navController.currentScreen) {
                            is Screen.ClusterSelection -> {
                                ClusterSelectionView(navController, state, contextService).content()
                            }

                            is Screen.MainMenu -> {
                                MainMenuView(navController, state, onExitRequest).content()
                            }

                            is Screen.NamespaceSelection -> {
                                NamespaceSelectionView(navController, state, listNamespacesUseCase).content()
                            }

                            is Screen.PVCSelection -> {
                                PVCSelectionView(navController, state, listPVCsUseCase).content()
                            }

                            is Screen.SnapshotBackup -> {
                                SnapshotBackupView(
                                    navController,
                                    state,
                                    listSnapshotsUseCase,
                                    listBackupsUseCase,
                                    restoreSnapshotUseCase,
                                    listPVCsUseCase,
                                ).content()
                            }

                            is Screen.RestoreSnapshot -> {
                                RestoreSnapshotView(navController, state, restoreSnapshotUseCase).content()
                            }
                        }
                    }.content()
                },
                footer = {
                    ShortcutsFooter(allShortcuts.distinct()).content()
                },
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
