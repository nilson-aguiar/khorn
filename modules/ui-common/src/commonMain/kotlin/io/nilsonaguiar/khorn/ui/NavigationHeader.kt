package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class NavigationHeader(
    val context: String,
    val namespace: String,
    val breadcrumbs: List<String>,
) : ComposeView {

    @Composable
    override fun content() {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(8.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                khornText(text = "Context: ", color = MaterialTheme.colorScheme.secondary)
                khornText(text = context)
                khornText(text = " | Namespace: ", color = MaterialTheme.colorScheme.secondary)
                khornText(text = namespace)
            }
            Row(modifier = Modifier.fillMaxWidth().padding(top = 4.dp)) {
                khornText(text = breadcrumbs.joinToString(" > "), color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
