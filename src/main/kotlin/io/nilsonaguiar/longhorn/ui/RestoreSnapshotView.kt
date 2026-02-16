package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.*

class RestoreSnapshotView(
    private val context: UIContext,
    private val namespace: String,
    private val originalPVCName: String,
    private val snapshotName: String,
    private val onComplete: () -> Unit
) {
    fun show() {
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

        buttonPanel.addComponent(Button("Restore") {
            val newPVCName = nameInput.text.trim()
            val size = sizeInput.text.trim().takeIf { it.isNotEmpty() }

            if (newPVCName.isEmpty()) {
                context.showError("PVC name cannot be empty")
                return@Button
            }

            window.close()

            val success = context.longhornService.restoreSnapshot(
                snapshotName,
                namespace,
                newPVCName,
                size
            )

            if (success) {
                context.showInfo("Successfully created PVC: $newPVCName\nfrom snapshot: $snapshotName")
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
