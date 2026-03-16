package io.nilsonaguiar.khorn.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.unit.dp

@Composable
fun khornSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Box(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .border(1.dp, MaterialTheme.colorScheme.primary)
                .padding(16.dp)
                .focusable(),
    ) {
        content()
    }
}

@Composable
fun khornText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onBackground,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyLarge,
) {
    Text(
        text = text,
        style = style,
        color = color,
        modifier = modifier,
    )
}

@Composable
fun khornButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isFocused: Boolean = false,
) {
    val backgroundColor =
        when {
            !enabled -> Color.Gray
            isFocused -> MaterialTheme.colorScheme.secondary
            else -> MaterialTheme.colorScheme.primary
        }
    Box(
        modifier =
            modifier
                .background(backgroundColor)
                .clickable(enabled = enabled, onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = if (isFocused) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onPrimary,
        )
    }
}

@Composable
fun khornListItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isFocused: Boolean = false,
    state: GlobalUIState,
) {
    val backgroundColor =
        when {
            isFocused -> MaterialTheme.colorScheme.tertiary
            isSelected -> MaterialTheme.colorScheme.secondary
            else -> Color.Transparent
        }
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .background(backgroundColor)
                .clickable(onClick = onClick)
                .padding(8.dp)
                .onGloballyPositioned {
                    if (isFocused) {
                        state.focusYInRoot = it.positionInRoot().y
                        state.focusHeight = it.size.height.toFloat()
                    }
                },
    ) {
        val prefix =
            when {
                isFocused && isSelected -> ">>"
                isFocused -> "> "
                isSelected -> "* "
                else -> "  "
            }
        khornText(
            text = "$prefix $text",
            color =
                when {
                    isFocused -> MaterialTheme.colorScheme.onTertiary
                    isSelected -> MaterialTheme.colorScheme.onSecondary
                    else -> MaterialTheme.colorScheme.onBackground
                },
        )
    }
}

data class TableColumn<T>(
    val header: String,
    val widthWeight: Float,
    val getValue: (T) -> String,
)

@Composable
fun <T> khornResourceTable(
    columns: List<TableColumn<T>>,
    items: List<T>,
    selectedIndex: Int,
    onItemSelected: (Int, T) -> Unit,
    state: GlobalUIState,
    modifier: Modifier = Modifier,
) {
    DisposableEffect(columns) {
        state.stickyHeaderColumns = columns
        onDispose {
            state.stickyHeaderColumns = null
        }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        // Rows
        items.forEachIndexed { index, item ->
            val isFocused = index == selectedIndex
            val backgroundColor = if (isFocused) MaterialTheme.colorScheme.tertiary else Color.Transparent
            val textColor = if (isFocused) MaterialTheme.colorScheme.onTertiary else MaterialTheme.colorScheme.onBackground

            Row(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .background(backgroundColor)
                        .clickable { onItemSelected(index, item) }
                        .padding(vertical = 2.dp, horizontal = 8.dp)
                        .onGloballyPositioned {
                            if (isFocused) {
                                state.focusYInRoot = it.positionInRoot().y
                                state.focusHeight = it.size.height.toFloat()
                            }
                        },
            ) {
                columns.forEach { col ->
                    Text(
                        text = col.getValue(item),
                        modifier = Modifier.weight(col.widthWeight),
                        style = MaterialTheme.typography.bodyMedium,
                        color = textColor,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}
