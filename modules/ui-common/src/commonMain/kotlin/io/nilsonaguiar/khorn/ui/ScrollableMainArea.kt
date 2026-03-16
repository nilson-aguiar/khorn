package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class ScrollableMainArea(
    private val state: GlobalUIState,
    val mainContent: @Composable () -> Unit,
) : ComposeView {
    @Composable
    override fun content() {
        var viewportHeight by remember { mutableStateOf(0) }

        LaunchedEffect(state.focusIndex, viewportHeight) {
            state.adjustScroll(viewportHeight)
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize()) {
                state.stickyHeaderColumns?.let { columns ->
                    Row(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(vertical = 4.dp, horizontal = 8.dp),
                    ) {
                        columns.forEach { col ->
                            Text(
                                text = col.header.uppercase(),
                                modifier = Modifier.weight(col.widthWeight),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
                Box(
                    modifier =
                        Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(end = 12.dp)
                            .onGloballyPositioned {
                                viewportHeight = it.size.height
                                state.viewportYInRoot = it.positionInRoot().y
                            }.verticalScroll(state.scrollState),
                ) {
                    mainContent()
                }
            }

            VerticalScrollbar(
                modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight(),
                adapter = rememberScrollbarAdapter(state.scrollState),
            )
        }
    }
}
