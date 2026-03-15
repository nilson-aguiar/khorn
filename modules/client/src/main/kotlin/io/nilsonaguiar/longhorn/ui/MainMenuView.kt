package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.TerminalSize
import com.googlecode.lanterna.gui2.*

class MainMenuView(private val context: UIContext, private val onNavigate: (View) -> Unit) {
    enum class View {
        SELECT_NAMESPACE, EXIT
    }

    fun show() {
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

        buttonPanel.addComponent(Button("Select PVC") {
            window.close()
            onNavigate(View.SELECT_NAMESPACE)
        })

        buttonPanel.addComponent(Button("Exit") {
            window.close()
            onNavigate(View.EXIT)
        })

        panel.addComponent(buttonPanel)
        window.component = panel

        context.textGUI.addWindowAndWait(window)
    }
}
