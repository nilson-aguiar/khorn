package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.BasicWindow
import com.googlecode.lanterna.gui2.Button
import com.googlecode.lanterna.gui2.Direction
import com.googlecode.lanterna.gui2.EmptySpace
import com.googlecode.lanterna.gui2.Label
import com.googlecode.lanterna.gui2.LinearLayout
import com.googlecode.lanterna.gui2.Panel
import com.googlecode.lanterna.gui2.TextBox
import com.googlecode.lanterna.gui2.Window
import io.nilsonaguiar.longhorn.PVCInfo
import io.nilsonaguiar.longhorn.SnapshotInfo

class RestoreSnapshotView(
    private val context: UIContext,
    private val namespace: String,
    private val pvcInfo: PVCInfo,
    private val snapshotInfo: SnapshotInfo,
    private val onComplete: () -> Unit
) {
    fun show() {
        val window = BasicWindow("Restore Snapshot")
        window.setHints(listOf(Window.Hint.CENTERED))

        val panel = Panel()
        panel.layoutManager = LinearLayout(Direction.VERTICAL)

        panel.addComponent(Label("Restore snapshot: $snapshotInfo"))
        panel.addComponent(Label("Original PVC: $pvcInfo"))
        panel.addComponent(EmptySpace(TerminalSize(1, 1)))

        panel.addComponent(Label("Enter name for the new PVC:"))

        val nameInput = TextBox(TerminalSize(40, 1))
        nameInput.text = "${pvcInfo}-restored-${System.currentTimeMillis() / 1000}"
        panel.addComponent(nameInput)

        panel.addComponent(EmptySpace(TerminalSize(1, 1)))

        panel.addComponent(Label("Enter size (optional, press Enter to skip):"))

        val sizeInput = TextBox(TerminalSize(40, 1))
        panel.addComponent(sizeInput)

        panel.addComponent(EmptySpace(TerminalSize(1, 1)))

        val buttonPanel = Panel()
        buttonPanel.layoutManager = LinearLayout(Direction.HORIZONTAL)

        buttonPanel.addComponent(Button("Restore") {
            val newPVCName = nameInput.text.trim()
            val size = sizeInput.text.trim().takeIf { it.isNotEmpty() }

            if (newPVCName.isEmpty()) {
                context.showError("PVC name cannot be empty")
                return@Button
            }

            window.close()

            val success = context.longhornService.restoreSnapshot(
                snapshotInfo.name,
                namespace,
                newPVCName,
                size
            )

            if (success) {
                context.showInfo("Successfully created PVC: $newPVCName\nfrom snapshot: $snapshotInfo")
            } else {
                context.showError("Failed to restore snapshot. Check logs for details.")
            }

            onComplete()
        })

        buttonPanel.addComponent(Button("Cancel") {
            window.close()
            onComplete()
        })

        panel.addComponent(buttonPanel)
        window.component = panel

        context.textGUI.addWindowAndWait(window)
    }
}
