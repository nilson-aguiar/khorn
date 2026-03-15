package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.TerminalPosition
import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.BasicWindow
import com.googlecode.lanterna.gui2.Button
import com.googlecode.lanterna.gui2.Direction
import com.googlecode.lanterna.gui2.EmptySpace
import com.googlecode.lanterna.gui2.Label
import com.googlecode.lanterna.gui2.LinearLayout
import com.googlecode.lanterna.gui2.Panel
import com.googlecode.lanterna.gui2.Window
import com.googlecode.lanterna.gui2.WindowListener
import com.googlecode.lanterna.gui2.table.Table
import com.googlecode.lanterna.input.KeyStroke
import com.googlecode.lanterna.input.KeyType
import io.nilsonaguiar.longhorn.PVCInfo
import java.util.concurrent.atomic.AtomicBoolean

class PVCSelectionView(
    private val context: UIContext,
    private val namespace: String,
    private val onPVCSelected: (PVCInfo) -> Unit,
    private val onBack: () -> Unit
) {
    fun show() {
        val pvcs = context.longhornService.listPVCs(namespace)
        if (pvcs.isEmpty()) {
            context.showError("No PVCs found in namespace: $namespace")
            onBack()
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

        buttonPanel.addComponent(Button("Select") {
            val selectedIndex = if (table.selectedRow in 0 until pvcs.size) table.selectedRow else 0
            if (pvcs.isNotEmpty()) {
                val selectedPVC = pvcs[selectedIndex]
                window.close()
                onPVCSelected(selectedPVC)
            }
        })

        buttonPanel.addComponent(Button("Back") {
            window.close()
            onBack()
        })

        panel.addComponent(buttonPanel)
        window.component = panel

        var postCloseAction: (() -> Unit)? = null
        window.addWindowListener(object : WindowListener {
            override fun onInput(basePane: Window, keyStroke: KeyStroke, deliverEvent: AtomicBoolean) {
                when (keyStroke.keyType) {
                    KeyType.Escape -> {
                        deliverEvent.set(false)
                        postCloseAction = { onBack() }
                        window.close()
                    }
                    KeyType.Enter -> {
                        deliverEvent.set(false)
                        val selectedIndex = if (table.selectedRow in 0 until pvcs.size) table.selectedRow else 0
                        if (pvcs.isNotEmpty()) {
                            val selectedPVC = pvcs[selectedIndex]
                            postCloseAction = { onPVCSelected(selectedPVC) }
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

        context.textGUI.addWindowAndWait(window)
        postCloseAction?.invoke()
    }
}
