package io.nilsonaguiar.khorn

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jakewharton.mosaic.LocalTerminalState
import com.jakewharton.mosaic.ui.KeyEvent
import io.nilsonaguiar.khorn.core.LonghornService
import io.nilsonaguiar.khorn.ui.*
import kotlinx.coroutines.flow.collectLatest

class Khorn(
    private val longhornService: LonghornService,
    private val onExitRequest: () -> Unit
) {
    private val state = GlobalUIState()
    val navController = NavigationController(Screen.MainMenu)

    @Composable
    fun Content() {
        val terminalState = LocalTerminalState.current
        LaunchedEffect(Unit) {
            terminalState.events.collectLatest { event ->
                if (event is KeyEvent) {
                    // println("DEBUG: Key event: ${event.key}, codepoint: ${event.codepoint}")
                    when (event.key) {
                        "Tab", "ArrowDown", "Down" -> state.navigateFocus(forward = true)
                        "Shift-Tab", "ArrowUp", "Up" -> state.navigateFocus(forward = false)
                        "Enter", "Ctrl-Enter" -> state.handleEnter()
                        "Escape" -> state.handleBack()
                        "q" -> onExitRequest()
                        else -> {
                            val key = event.key
                            if (key != null && key.length == 1 && key[0] in '1'..'9') {
                                state.handleNumber(key.toInt())
                            }
                        }
                    }
                }
            }
        }

        when (navController.currentScreen) {
            is Screen.MainMenu -> MainMenuView(navController, state, onExitRequest).Content()
            is Screen.NamespaceSelection -> NamespaceSelectionView(navController, state).Content()
            is Screen.PVCSelection -> PVCSelectionView(navController, state).Content()
            is Screen.SnapshotBackup -> SnapshotBackupView(navController, state).Content()
            is Screen.RestoreSnapshot -> RestoreSnapshotView(navController, state).Content()
        }
    }
}
