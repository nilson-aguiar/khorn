package io.nilsonaguiar.longhorn

import com.googlecode.lanterna.gui2.MultiWindowTextGUI
import io.nilsonaguiar.longhorn.core.LonghornService
import io.nilsonaguiar.longhorn.ui.MainMenuView
import io.nilsonaguiar.longhorn.ui.NamespaceSelectionView
import io.nilsonaguiar.longhorn.ui.PVCSelectionView
import io.nilsonaguiar.longhorn.ui.RestoreSnapshotView
import io.nilsonaguiar.longhorn.ui.SnapshotBackupView
import io.nilsonaguiar.longhorn.ui.UIContext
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
        // MainMenuView(context) { view ->
        //     when (view) {
        //         MainMenuView.View.SELECT_NAMESPACE -> selectNamespace()
        //         MainMenuView.View.EXIT -> return@MainMenuView
        //     }
        // }.show()
    }

    private fun selectNamespace() {
        // NamespaceSelectionView(
        //     context,
        //     onNamespaceSelected = { namespace -> selectPVC(namespace) },
        //     onBack = { showMainMenu() }
        // ).show()
    }

    private fun selectPVC(namespace: String) {
        // PVCSelectionView(
        //     context,
        //     namespace,
        //     onPVCSelected = { pvcInfo -> showSnapshotsAndBackups(namespace, pvcInfo) },
        //     onBack = { selectNamespace() }
        // ).show()
    }

    private fun showSnapshotsAndBackups(namespace: String, pvcName: PVCInfo) {
        // SnapshotBackupView(
        //     context,
        //     namespace,
        //     pvcName,
        //     onRestore = { pvcInfo, snapshotInfo -> restoreSnapshot(namespace, pvcInfo, snapshotInfo as SnapshotInfo) },
        //     onBack = { selectPVC(namespace) }
        // ).show()
    }

    private fun restoreSnapshot(namespace: String, pvcInfo: PVCInfo, snapshotInfo: SnapshotInfo) {
        // RestoreSnapshotView(
        //     context,
        //     namespace,
        //     pvcInfo,
        //     snapshotInfo,
        //     onComplete = { showSnapshotsAndBackups(namespace, pvcInfo) }
        // ).show()
    }
}
