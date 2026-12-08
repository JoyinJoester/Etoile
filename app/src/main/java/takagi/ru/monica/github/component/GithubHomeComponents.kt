@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubHighlightedCardColor

/**
 * A small, consistent lead-in used below the app bar. The app bar owns the
 * page title; this component only explains the task and keeps the first
 * actionable control close to it.
 */
@Composable
fun GithubScreenIntro(
    subtitle: String,
    modifier: Modifier = Modifier,
    actions: (@Composable RowScope.() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(top = 4.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        actions?.invoke(this)
    }
}

/** A compact authentication prompt that exposes one clear next action. */
@Composable
fun GithubAuthPromptCard(
    title: String,
    description: String,
    actionLabel: String,
    icon: ImageVector,
    onAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = if (material) GithubExpressiveShapes.prominent else GithubExpressiveShapes.container,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        border = githubCardBorder(highlighted = true)
    ) {
        Column(modifier = Modifier.padding(if (material) 22.dp else 18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(if (material) 52.dp else 44.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            if (material) GithubExpressiveShapes.heroBadge else CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = if (material) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            if (material) {
                Button(
                    onClick = onAction,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp)
                        .heightIn(min = 52.dp)
                ) {
                    Text(actionLabel, style = MaterialTheme.typography.labelLarge)
                }
            } else {
                Button(
                    onClick = onAction,
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(top = 12.dp),
                    shape = GithubExpressiveShapes.control
                ) {
                    Text(actionLabel)
                }
            }
        }
    }
}

/** A grouped surface for settings and account actions. */
@Composable
fun GithubPreferenceGroup(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = GithubExpressiveShapes.container,
        color = githubCardColor(),
        border = githubCardBorder()
    ) {
        Column(
            modifier = Modifier.padding(vertical = 4.dp),
            content = content
        )
    }
}

/**
 * Material 3 Expressive segmented card stack:
 * 列表项各自拥有独立色块卡片与 2dp 间隙，首尾大圆角 24dp、中间微圆角 6dp。
 */
@Composable
fun GithubSegmentedGroup(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    if (material) {
        Column(
            modifier = modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(3.dp),
            content = content
        )
    } else {
        GithubPreferenceGroup(modifier = modifier, content = content)
    }
}

@Composable
fun GithubSegmentedItem(
    index: Int,
    count: Int,
    modifier: Modifier = Modifier,
    color: Color? = null,
    highlighted: Boolean = false,
    content: @Composable () -> Unit
) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    if (material) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.segmentedItem(index, count),
            color = color ?: if (highlighted) githubHighlightedCardColor() else githubCardColor(),
            border = githubCardBorder(highlighted)
        ) {
            content()
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            content()
            if (index < count - 1) {
                GithubPreferenceGroupDivider()
            }
        }
    }
}

@Composable
fun GithubPreferenceGroupDivider(modifier: Modifier = Modifier) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    HorizontalDivider(
        modifier = modifier.padding(
            start = if (material) 68.dp else 72.dp,
            end = if (material) 16.dp else 20.dp
        ),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (material) 0.45f else 0.55f)
    )
}

/** A visible, non-scrolling selector for the five Explore search scopes. */
@Composable
fun GithubSearchScopePicker(
    label: String,
    selectedLabel: String,
    options: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxWidth()) {
        Surface(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth().sizeIn(minHeight = 56.dp),
            shape = GithubExpressiveShapes.container,
            color = githubCardColor(),
            border = githubCardBorder()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = selectedLabel,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEachIndexed { index, option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        expanded = false
                        if (index != selectedIndex) onSelected(index)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GithubWrappedFilterRow(
    labels: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        labels.forEachIndexed { index, label ->
            val selected = selectedIndex == index
            FilterChip(
                selected = selected,
                onClick = { onSelected(index) },
                label = { Text(label) },
                leadingIcon = if (material && selected) {
                    { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                } else null,
                shape = if (material) GithubExpressiveShapes.pill else GithubExpressiveShapes.control,
                colors = if (material) {
                    FilterChipDefaults.filterChipColors(
                        containerColor = githubCardColor(),
                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                } else {
                    FilterChipDefaults.filterChipColors()
                },
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = selected,
                    borderColor = if (material) MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f) else MaterialTheme.colorScheme.outlineVariant,
                    selectedBorderColor = if (material) MaterialTheme.colorScheme.primary.copy(alpha = 0.55f) else Color.Transparent,
                    selectedBorderWidth = if (material) 1.25.dp else 0.dp
                )
            )
        }
    }
}
