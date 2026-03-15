package io.nilsonaguiar.longhorn.ui

import com.googlecode.lanterna.gui2.MultiWindowTextGUI
import com.googlecode.lanterna.gui2.dialogs.MessageDialogBuilder
import com.googlecode.lanterna.gui2.dialogs.MessageDialogButton
import io.nilsonaguiar.longhorn.core.LonghornService
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class UIContext(
    val textGUI: MultiWindowTextGUI,
    val longhornService: LonghornService
) {
    val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault())

    fun showError(message: String) {
        MessageDialogBuilder()
            .setTitle("Error")
            .setText(message)
            .addButton(MessageDialogButton.OK)
            .build()
            .showDialog(textGUI)
    }

    fun showInfo(message: String) {
        MessageDialogBuilder()
            .setTitle("Information")
            .setText(message)
            .addButton(MessageDialogButton.OK)
            .build()
            .showDialog(textGUI)
    }
}
