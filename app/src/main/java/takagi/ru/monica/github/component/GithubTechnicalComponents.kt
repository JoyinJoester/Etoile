package takagi.ru.monica.github.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor

/** Compact metadata label styled with Material 3 Expressive typography. */
@Composable
fun GithubTechnicalLabel(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.labelMedium,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

/** Section heading with an optional trailing badge or action. */
@Composable
fun GithubTechnicalSectionHeader(
    label: String,
    modifier: Modifier = Modifier,
    trailing: @Composable (RowScope.() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth().heightIn(min = 28.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        if (trailing != null) {
            Spacer(Modifier.width(12.dp))
            trailing()
        }
    }
}

/** Tactile M3E bordered container card. */
@Composable
fun GithubFlatCard(
    modifier: Modifier = Modifier,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = GithubExpressiveShapes.container,
        color = githubCardColor(),
        border = githubCardBorder()
    ) {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
}

/** Tonal pill tag styled for M3E. */
@Composable
fun GithubTechnicalTag(
    label: String,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    count: Int? = null,
    onClick: (() -> Unit)? = null
) {
    val backgroundColor = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh
    val contentColor = if (selected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
    val tagContent: @Composable () -> Unit = {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            GithubTechnicalLabel(label, color = contentColor)
            if (count != null) {
                GithubTechnicalLabel(
                    text = count.toString(),
                    color = contentColor.copy(alpha = 0.7f)
                )
            }
        }
    }
    if (onClick != null) {
        Surface(
            selected = selected,
            onClick = onClick,
            modifier = modifier.heightIn(min = 48.dp),
            shape = CircleShape,
            color = backgroundColor,
            border = githubCardBorder(highlighted = selected),
            content = tagContent
        )
    } else {
        Surface(
            modifier = modifier.heightIn(min = 32.dp),
            shape = CircleShape,
            color = backgroundColor,
            border = githubCardBorder(highlighted = selected),
            content = tagContent
        )
    }
}

@Composable
fun GithubSegmentedBar(
    filled: Int,
    total: Int,
    modifier: Modifier = Modifier,
    segmentHeight: Dp = 6.dp,
    filledColor: Color = MaterialTheme.colorScheme.primary
) {
    val segments = total.coerceAtLeast(1)
    val litSegments = filled.coerceIn(0, segments)
    val emptyColor = MaterialTheme.colorScheme.outlineVariant
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        repeat(segments) { index ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(segmentHeight)
                    .background(if (index < litSegments) filledColor else emptyColor, CircleShape)
            )
        }
    }
}

@Composable
fun GithubTechnicalDot(
    modifier: Modifier = Modifier,
    size: Dp = 4.dp,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    Box(
        modifier = modifier
            .size(size)
            .background(color, CircleShape)
    )
}

@Composable
fun GithubDotMatrix(
    columns: Int,
    rows: Int,
    modifier: Modifier = Modifier,
    litRatio: Float = 0.35f,
    seed: Int = 0,
    litColor: Color = MaterialTheme.colorScheme.primary,
    unlitColor: Color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
    dotSize: Dp = 3.dp,
    spacing: Dp = 4.dp
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(spacing)
    ) {
        repeat(rows) { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(spacing)) {
                repeat(columns) { column ->
                    val index = row * columns + column
                    val lit = ((index * 31 + seed * 17) % 100) < (litRatio * 100).toInt()
                    Box(
                        modifier = Modifier
                            .size(dotSize)
                            .background(if (lit) litColor else unlitColor, CircleShape)
                    )
                }
            }
        }
    }
}
