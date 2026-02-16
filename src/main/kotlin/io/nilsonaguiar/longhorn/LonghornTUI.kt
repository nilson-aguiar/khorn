package io.nilsonaguiar.longhorn

import com.googlecode.lanterna.TerminalPosition
import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.*
import com.googlecode.lanterna.gui2.dialogs.MessageDialogBuilder
import com.googlecode.lanterna.gui2.dialogs.MessageDialogButton
import com.googlecode.lanterna.gui2.dialogs.TextInputDialogBuilder
import com.googlecode.lanterna.gui2.table.Table
import com.googlecode.lanterna.input.KeyStroke
import com.googlecode.lanterna.input.KeyType
import org.slf4j.LoggerFactory
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.concurrent.atomic.AtomicBoolean

class LonghornTUI(
    private val textGUI: MultiWindowTextGUI,
    private val longhornService: LonghornService
) {
    private val logger = LoggerFactory.getLogger(LonghornTUI::class.java)
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault())
    
    fun run() {
        try {
            showMainMenu()
        } catch (e: Exception) {
            logger.error("Error in TUI", e)
            showError("Fatal error: ${e.message}")
        }
    }
    
    private fun showMainMenu() {
        val window = BasicWindow("Longhorn TUI - Main Menu")
        window.setHints(listOf(Window.Hint.CENTERED))
        
        val panel = Panel()
        panel.layoutManager = LinearLayout(Direction.VERTICAL)
        
        val title = Label("Longhorn Snapshot & Backup Manager")
        title.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Center))
        panel.addComponent(title)
        
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        val buttonPanel = Panel()
        buttonPanel.layoutManager = LinearLayout(Direction.VERTICAL)
        
        val selectPVCButton = Button("Select PVC", {
            window.close()
            selectNamespace()
        })
        buttonPanel.addComponent(selectPVCButton)
        
        val exitButton = Button("Exit", {
            window.close()
        })
        buttonPanel.addComponent(exitButton)
        
        panel.addComponent(buttonPanel)
        window.component = panel
        
        textGUI.addWindowAndWait(window)
    }
    
    private fun selectNamespace() {
        val namespaces = longhornService.listNamespaces()
        if (namespaces.isEmpty()) {
            showError("No namespaces found")
            showMainMenu()
            return
        }
        
        val window = BasicWindow("Select Namespace")
        window.setHints(listOf(Window.Hint.CENTERED))
        
        val panel = Panel()
        panel.layoutManager = LinearLayout(Direction.VERTICAL)
        
        panel.addComponent(Label("Select a namespace (Enter to choose):"))
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        val listBox = ActionListBox()
        namespaces.forEach { ns ->
            listBox.addItem(ns) {
                window.close()
                selectPVC(ns)
            }
        }
        listBox.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill))
        panel.addComponent(listBox)
        
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        val buttonPanel = Panel()
        buttonPanel.layoutManager = LinearLayout(Direction.HORIZONTAL)
        
        val backButton = Button("Back", {
            window.close()
            showMainMenu()
        })
        buttonPanel.addComponent(backButton)
        
        panel.addComponent(buttonPanel)
        window.component = panel
        
        textGUI.addWindowAndWait(window)
    }
    
    private fun selectPVC(namespace: String) {
        val pvcs = longhornService.listPVCs(namespace)
        if (pvcs.isEmpty()) {
            showError("No PVCs found in namespace: $namespace")
            selectNamespace()
            return
        }
        
        val window = BasicWindow("Select PVC - $namespace")
        window.setHints(listOf(Window.Hint.CENTERED))
        
        val panel = Panel()
        panel.layoutManager = LinearLayout(Direction.VERTICAL)
        
        panel.addComponent(Label("Select a PVC:"))
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        val table = Table<String>("Name", "Size", "Storage Class", "Status")
        pvcs.forEach { pvc ->
            table.tableModel.addRow(
                pvc.name,
                pvc.size ?: "N/A",
                pvc.storageClass ?: "N/A",
                pvc.status ?: "N/A"
            )
        }
        table.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill))
        panel.addComponent(table)
        
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        val buttonPanel = Panel()
        buttonPanel.layoutManager = LinearLayout(Direction.HORIZONTAL)
        
        val selectButton = Button("Select", {
            val selectedIndex = if (table.selectedRow in 0 until pvcs.size) table.selectedRow else 0
            if (pvcs.isNotEmpty()) {
                val selectedPVC = pvcs[selectedIndex]
                window.close()
                showSnapshotsAndBackups(namespace, selectedPVC.name)
            }
        })
        buttonPanel.addComponent(selectButton)
        
        val backButton = Button("Back", {
            window.close()
            selectNamespace()
        })
        buttonPanel.addComponent(backButton)
        
        panel.addComponent(buttonPanel)
        window.component = panel
        
        var postCloseAction: (() -> Unit)? = null
        window.addWindowListener(object : WindowListener {
            override fun onInput(basePane: Window, keyStroke: KeyStroke, deliverEvent: AtomicBoolean) {
                when (keyStroke.keyType) {
                    KeyType.Escape -> {
                        deliverEvent.set(false)
                        postCloseAction = { selectNamespace() }
                        window.close()
                    }
                    KeyType.Enter -> {
                        deliverEvent.set(false)
                        val selectedIndex = if (table.selectedRow in 0 until pvcs.size) table.selectedRow else 0
                        if (pvcs.isNotEmpty()) {
                            val selectedPVC = pvcs[selectedIndex]
                            postCloseAction = { showSnapshotsAndBackups(namespace, selectedPVC.name) }
                        }
                        window.close()
                    }
                    else -> {}
                }
            }
            override fun onUnhandledInput(basePane: Window, keyStroke: KeyStroke, hasBeenHandled: AtomicBoolean) {}
            override fun onResized(window: Window, oldSize: TerminalSize?, newSize: TerminalSize?) {}
            override fun onMoved(window: Window, oldPosition: TerminalPosition?, newPosition: TerminalPosition?) {}
        })
        
        textGUI.addWindowAndWait(window)
        postCloseAction?.invoke()
    }
    
    private fun showSnapshotsAndBackups(namespace: String, pvcName: String) {
        try {
            val snapshots = longhornService.listSnapshotsForPVC(pvcName, namespace)
            val backups = longhornService.listBackupsForPVC(pvcName, namespace)
        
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
            val created = snapshot.creationTimestamp?.let { dateFormatter.format(it) } ?: "N/A"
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
            val created = backup.creationTimestamp?.let { dateFormatter.format(it) } ?: "N/A"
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
        
        val restoreSnapshotButton = Button("Restore Snapshot", {
            val selectedIndex = snapshotTable.selectedRow
            if (selectedIndex >= 0 && selectedIndex < snapshots.size) {
                val selectedSnapshot = snapshots[selectedIndex]
                window.close()
                restoreSnapshot(namespace, pvcName, selectedSnapshot.name)
            } else {
                showError("Please select a snapshot first")
            }
        })
        buttonPanel.addComponent(restoreSnapshotButton)
        
        val restoreBackupButton = Button("Restore Backup", {
            val selectedIndex = backupTable.selectedRow
            if (selectedIndex >= 0 && selectedIndex < backups.size) {
                val selectedBackup = backups[selectedIndex]
                window.close()
                restoreSnapshot(namespace, pvcName, selectedBackup.name)
            } else {
                showError("Please select a backup first")
            }
        })
        buttonPanel.addComponent(restoreBackupButton)
        
        val refreshButton = Button("Refresh", {
            window.close()
            showSnapshotsAndBackups(namespace, pvcName)
        })
        buttonPanel.addComponent(refreshButton)
        
        val backButton = Button("Back", {
            window.close()
            selectPVC(namespace)
        })
        buttonPanel.addComponent(backButton)
        
        panel.addComponent(buttonPanel)
        window.component = panel
        
        textGUI.addWindowAndWait(window)
        } catch (e: Exception) {
            logger.error("Error showing snapshots and backups for PVC $pvcName", e)
            showError("Failed to load snapshots and backups: ${e.message}")
            selectPVC(namespace)
        }
    }
    
    private fun restoreSnapshot(namespace: String, originalPVCName: String, snapshotName: String) {
        val window = BasicWindow("Restore Snapshot")
        window.setHints(listOf(Window.Hint.CENTERED))
        
        val panel = Panel()
        panel.layoutManager = LinearLayout(Direction.VERTICAL)
        
        panel.addComponent(Label("Restore snapshot: $snapshotName"))
        panel.addComponent(Label("Original PVC: $originalPVCName"))
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        panel.addComponent(Label("Enter name for the new PVC:"))
        
        val nameInput = TextBox(TerminalSize(40, 1))
        nameInput.text = "${originalPVCName}-restored-${System.currentTimeMillis() / 1000}"
        panel.addComponent(nameInput)
        
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        panel.addComponent(Label("Enter size (optional, press Enter to skip):"))
        
        val sizeInput = TextBox(TerminalSize(40, 1))
        panel.addComponent(sizeInput)
        
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))
        
        val buttonPanel = Panel()
        buttonPanel.layoutManager = LinearLayout(Direction.HORIZONTAL)
        
        val restoreButton = Button("Restore", {
            val newPVCName = nameInput.text.trim()
            val size = sizeInput.text.trim().takeIf { it.isNotEmpty() }
            
            if (newPVCName.isEmpty()) {
                showError("PVC name cannot be empty")
                return@Button
            }
            
            window.close()
            
            val success = longhornService.restoreSnapshot(
                snapshotName,
                namespace,
                newPVCName,
                size
            )
            
            if (success) {
                showInfo("Successfully created PVC: $newPVCName\nfrom snapshot: $snapshotName")
            } else {
                showError("Failed to restore snapshot. Check logs for details.")
            }
            
            showSnapshotsAndBackups(namespace, originalPVCName)
        })
        buttonPanel.addComponent(restoreButton)
        
        val cancelButton = Button("Cancel", {
            window.close()
            showSnapshotsAndBackups(namespace, originalPVCName)
        })
        buttonPanel.addComponent(cancelButton)
        
        panel.addComponent(buttonPanel)
        window.component = panel
        
        textGUI.addWindowAndWait(window)
    }
    
    private fun showError(message: String) {
        MessageDialogBuilder()
            .setTitle("Error")
            .setText(message)
            .addButton(MessageDialogButton.OK)
            .build()
            .showDialog(textGUI)
    }
    
    private fun showInfo(message: String) {
        MessageDialogBuilder()
            .setTitle("Information")
            .setText(message)
            .addButton(MessageDialogButton.OK)
            .build()
            .showDialog(textGUI)
    }
}

