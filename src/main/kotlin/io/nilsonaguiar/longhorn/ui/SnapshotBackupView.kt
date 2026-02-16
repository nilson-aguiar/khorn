package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.*
import com.googlecode.lanterna.gui2.table.Table
import org.slf4j.LoggerFactory

class SnapshotBackupView(
    private val context: UIContext,
    private val namespace: String,
    private val pvcName: String,
    private val onRestore: (String) -> Unit,
    private val onBack: () -> Unit
) {
    private val logger = LoggerFactory.getLogger(SnapshotBackupView::class.java)

    fun show() {
        try {
            val snapshots = context.longhornService.listSnapshotsForPVC(pvcName, namespace)
            val backups = context.longhornService.listBackupsForPVC(pvcName, namespace)

            val window = BasicWindow("Snapshots & Backups - $pvcName")
            window.setHints(listOf(Window.Hint.CENTERED))

            val panel = Panel()
            panel.layoutManager = LinearLayout(Direction.VERTICAL)

            panel.addComponent(Label("PVC: $pvcName (namespace: $namespace)"))
            panel.addComponent(EmptySpace(TerminalSize(1, 1)))

            // Snapshots section
            panel.addComponent(Label("Snapshots:"))
            val snapshotTable = Table<String>("Name", "Created", "Ready", "Size")
            snapshots.forEach { snapshot ->
                val created = snapshot.creationTimestamp?.let { context.dateFormatter.format(it) } ?: "N/A"
                snapshotTable.tableModel.addRow(
                    snapshot.name,
                    created,
                    if (snapshot.readyToUse) "Yes" else "No",
                    snapshot.restoreSize ?: "N/A"
                )
            }
            if (snapshots.isEmpty()) {
                snapshotTable.tableModel.addRow("No snapshots found", "", "", "")
            }
            snapshotTable.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill))
            panel.addComponent(snapshotTable)

            panel.addComponent(EmptySpace(TerminalSize(1, 1)))

            // Backups section
            panel.addComponent(Label("Backups:"))
            val backupTable = Table<String>("Name", "Created", "Ready", "Size")
            backups.forEach { backup ->
                val created = backup.creationTimestamp?.let { context.dateFormatter.format(it) } ?: "N/A"
                backupTable.tableModel.addRow(
                    backup.name,
                    created,
                    if (backup.readyToUse) "Yes" else "No",
                    backup.size ?: "N/A"
                )
            }
            if (backups.isEmpty()) {
                backupTable.tableModel.addRow("No backups found", "", "", "")
            }
            backupTable.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill))
            panel.addComponent(backupTable)

            panel.addComponent(EmptySpace(TerminalSize(1, 1)))

            val buttonPanel = Panel()
            buttonPanel.layoutManager = LinearLayout(Direction.HORIZONTAL)

            buttonPanel.addComponent(Button("Restore Snapshot") {
                val selectedIndex = snapshotTable.selectedRow
                if (selectedIndex >= 0 && selectedIndex < snapshots.size) {
                    val selectedSnapshot = snapshots[selectedIndex]
                    window.close()
                    onRestore(selectedSnapshot.name)
                } else {
                    context.showError("Please select a snapshot first")
                }
            })

            buttonPanel.addComponent(Button("Restore Backup") {
                val selectedIndex = backupTable.selectedRow
                if (selectedIndex >= 0 && selectedIndex < backups.size) {
                    val selectedBackup = backups[selectedIndex]
                    window.close()
                    onRestore(selectedBackup.name)
                } else {
                    context.showError("Please select a backup first")
                }
            })

            buttonPanel.addComponent(Button("Refresh") {
                window.close()
                show()
            })

            buttonPanel.addComponent(Button("Back") {
                window.close()
                onBack()
            })

            panel.addComponent(buttonPanel)
            window.component = panel

            context.textGUI.addWindowAndWait(window)
        } catch (e: Exception) {
            logger.error("Error showing snapshots and backups for PVC $pvcName", e)
            context.showError("Failed to load snapshots and backups: ${e.message}")
            onBack()
        }
    }
}
