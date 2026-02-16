package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.*

class NamespaceSelectionView(
    private val context: UIContext,
    private val onNamespaceSelected: (String) -> Unit,
    private val onBack: () -> Unit
) {
    fun show() {
        val namespaces = context.longhornService.listNamespaces()
        if (namespaces.isEmpty()) {
            context.showError("No namespaces found")
            onBack()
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
                onNamespaceSelected(ns)
            }
        }
        listBox.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill))
        panel.addComponent(listBox)

        panel.addComponent(EmptySpace(TerminalSize(1, 1)))

        val buttonPanel = Panel()
        buttonPanel.layoutManager = LinearLayout(Direction.HORIZONTAL)

        buttonPanel.addComponent(Button("Back") {
            window.close()
            onBack()
        })

        panel.addComponent(buttonPanel)
        window.component = panel

        context.textGUI.addWindowAndWait(window)
    }
}
