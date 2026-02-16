package io.nilsonaguiar.longhorn

import com.googlecode.lanterna.gui2.MultiWindowTextGUI
import io.nilsonaguiar.longhorn.ui.*
import org.slf4j.LoggerFactory

class LonghornTUI(
    textGUI: MultiWindowTextGUI,
    longhornService: LonghornService
) {
    private val logger = LoggerFactory.getLogger(LonghornTUI::class.java)
    private val context = UIContext(textGUI, longhornService)

    fun run() {
        try {
            showMainMenu()
        } catch (e: Exception) {
            logger.error("Error in TUI", e)
            context.showError("Fatal error: ${e.message}")
        }
    }

    private fun showMainMenu() {
        MainMenuView(context) { view ->
            when (view) {
                MainMenuView.View.SELECT_NAMESPACE -> selectNamespace()
                MainMenuView.View.EXIT -> return@MainMenuView
            }
        }.show()
    }

    private fun selectNamespace() {
        NamespaceSelectionView(
            context,
            onNamespaceSelected = { namespace -> selectPVC(namespace) },
            onBack = { showMainMenu() }
        ).show()
    }

    private fun selectPVC(namespace: String) {
        PVCSelectionView(
            context,
            namespace,
            onPVCSelected = { pvcName -> showSnapshotsAndBackups(namespace, pvcName) },
            onBack = { selectNamespace() }
        ).show()
    }

    private fun showSnapshotsAndBackups(namespace: String, pvcName: String) {
        SnapshotBackupView(
            context,
            namespace,
            pvcName,
            onRestore = { snapshotName -> restoreSnapshot(namespace, pvcName, snapshotName) },
            onBack = { selectPVC(namespace) }
        ).show()
    }

    private fun restoreSnapshot(namespace: String, originalPVCName: String, snapshotName: String) {
        RestoreSnapshotView(
            context,
            namespace,
            originalPVCName,
            snapshotName,
            onComplete = { showSnapshotsAndBackups(namespace, originalPVCName) }
        ).show()
    }
}
