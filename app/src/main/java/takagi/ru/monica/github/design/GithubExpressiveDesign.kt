@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.design

import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.toPath
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.Morph
import androidx.graphics.shapes.RoundedPolygon

/**
 * Authentic Material 3 Expressive shape tokens backed by MaterialShapes.
 */
object GithubExpressiveShapes {
    val compact: RoundedCornerShape = RoundedCornerShape(12.dp)
    val iconSquircle: RoundedCornerShape = RoundedCornerShape(14.dp)
    val metaTag: RoundedCornerShape = RoundedCornerShape(8.dp)
    val control: RoundedCornerShape = RoundedCornerShape(16.dp)
    val pod: RoundedCornerShape = RoundedCornerShape(22.dp)
    val container: RoundedCornerShape = RoundedCornerShape(20.dp)
    val prominent: RoundedCornerShape = RoundedCornerShape(28.dp)
    val pill: RoundedCornerShape = CircleShape

    val heroBadge: Shape
        @Composable get() = MaterialShapes.Cookie9Sided.toShape()

    val emptyBadge: Shape
        @Composable get() = MaterialShapes.SoftBurst.toShape()

    val avatarExpressive: Shape
        @Composable get() = CircleShape

    val cloverBadge: Shape
        @Composable get() = MaterialShapes.Clover4Leaf.toShape()

    fun segmentedItem(index: Int, count: Int): RoundedCornerShape {
        val outer = 20.dp
        val inner = 4.dp
        return when {
            count <= 1 -> RoundedCornerShape(outer)
            index == 0 -> RoundedCornerShape(topStart = outer, topEnd = outer, bottomStart = inner, bottomEnd = inner)
            index == count - 1 -> RoundedCornerShape(topStart = inner, topEnd = inner, bottomStart = outer, bottomEnd = outer)
            else -> RoundedCornerShape(inner)
        }
    }
}

/**
 * Official Material 3 Expressive polygon morph shape driven by androidx.graphics.shapes.Morph.
 */
class GithubMorphingPolygonShape(
    private val morph: Morph,
    private val progress: Float
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = morph.toPath(progress = progress.coerceIn(0f, 1f))
        val matrix = Matrix().apply { scale(size.width, size.height) }
        path.transform(matrix)
        return Outline.Generic(path)
    }
}

@Composable
fun rememberMorphingPolygonShape(
    start: RoundedPolygon,
    end: RoundedPolygon,
    morphed: Boolean
): Shape {
    val morph = remember(start, end) { Morph(start, end) }
    val progress by animateFloatAsState(
        targetValue = if (morphed) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec(),
        label = "m3e-shape-morph"
    )
    return remember(morph, progress) { GithubMorphingPolygonShape(morph, progress) }
}

/**
 * Pure Material 3 Expressive tonal surface hierarchy (no heavy borders or hard divider lines).
 * Dark mode: surface canvas -> surfaceContainer cards -> surfaceContainerHigh focal cards.
 * Light mode: surfaceContainerLow canvas -> surfaceContainerLowest cards -> surfaceContainer focal cards.
 */
@Composable
fun githubCanvasColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surface else scheme.surfaceContainerLow
}

@Composable
fun githubChromeColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surfaceContainer else scheme.surfaceContainer
}

@Composable
fun githubCardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surfaceContainer else scheme.surfaceContainerLowest
}

@Composable
fun githubSubtleCardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surfaceContainerLow else scheme.surfaceContainer
}

@Composable
fun githubFocalCardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surfaceContainerHigh else scheme.surfaceContainerLowest
}

@Composable
fun githubHighlightedCardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return scheme.secondaryContainer.copy(alpha = if (scheme.surface.luminance() < 0.5f) 0.55f else 0.72f)
}

/**
 * Authentic M3E uses tonal elevation rather than card borders; only explicitly highlighted
 * interactive tiles carry a subtle accent stroke when requested.
 */
@Composable
fun githubCardBorder(highlighted: Boolean = false): BorderStroke? {
    if (!highlighted) return null
    val scheme = MaterialTheme.colorScheme
    return BorderStroke(1.5.dp, scheme.primary.copy(alpha = 0.55f))
}

@Composable
fun githubChromeDividerColor(): Color = Color.Transparent

/** Clean tonal icon container without heavy borders. */
@Composable
fun GithubIconShapeContainer(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSecondaryContainer,
    size: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    shape: Shape = CircleShape
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(containerColor),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(iconSize)
        )
    }
}

/** Compact borderless tonal metadata pill. */
@Composable
fun GithubMetaTag(
    text: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    dotColor: Color? = null,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    iconTint: Color = contentColor
) {
    Row(
        modifier = modifier
            .clip(GithubExpressiveShapes.metaTag)
            .background(containerColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        if (dotColor != null) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
        } else if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(13.dp)
            )
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/** Compact tonal pill badge for counts and concise statuses. */
@Composable
fun GithubTonalPillBadge(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSecondaryContainer
) {
    Box(
        modifier = modifier
            .clip(GithubExpressiveShapes.pill)
            .background(containerColor)
            .padding(horizontal = 9.dp, vertical = 3.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/** Material 3 Expressive spring motion spec wrappers. */
object GithubExpressiveMotion {
    const val quick = 160
    const val standard = 240
    const val emphasized = 360

    @Composable
    fun <T> quickTween(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.fastEffectsSpec()

    @Composable
    fun <T> standardTween(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.defaultEffectsSpec()

    @Composable
    fun <T> expressiveSpring(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.defaultSpatialSpec()

    @Composable
    fun <T> fastSpatial(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.fastSpatialSpec()
}

data class GithubSemanticColors(
    val review: Color,
    val mention: Color,
    val assigned: Color,
    val release: Color
)

@Composable
fun githubSemanticColors() = GithubSemanticColors(
    review = MaterialTheme.colorScheme.tertiary,
    mention = MaterialTheme.colorScheme.primary,
    assigned = MaterialTheme.colorScheme.error,
    release = MaterialTheme.colorScheme.secondary
)

/** Standard language dot colors for repository metadata. */
fun githubLanguageColor(language: String?): Color? = when (language?.trim()?.lowercase()) {
    "kotlin" -> Color(0xFFA97BFF)
    "java" -> Color(0xFFB07219)
    "typescript" -> Color(0xFF3178C6)
    "javascript" -> Color(0xFFF1E05A)
    "python" -> Color(0xFF3572A5)
    "rust" -> Color(0xFFDEA584)
    "go" -> Color(0xFF00ADD8)
    "swift" -> Color(0xFFF05138)
    "dart" -> Color(0xFF00B4AB)
    "c" -> Color(0xFF555555)
    "c++" -> Color(0xFFF34B7D)
    "c#" -> Color(0xFF178600)
    "ruby" -> Color(0xFF701516)
    "php" -> Color(0xFF4F5D95)
    "html" -> Color(0xFFE34C26)
    "css", "scss" -> Color(0xFF663399)
    "shell", "bash", "zsh" -> Color(0xFF89E051)
    "vue" -> Color(0xFF41B883)
    "svelte" -> Color(0xFFFF3E00)
    "scala" -> Color(0xFFC22D40)
    "elixir" -> Color(0xFF6E4A7E)
    "lua" -> Color(0xFF000080)
    "zig" -> Color(0xFFEC915C)
    "dockerfile" -> Color(0xFF384D54)
    "groovy" -> Color(0xFF4298B8)
    "objective-c" -> Color(0xFF438EFF)
    else -> null
}

object GithubAdaptiveLayout {
    val expandedWidth = 600.dp
    val detailTwoPaneWidth = 840.dp
    val detailWorkspaceWidth = 960.dp
    val desktopNavigationWidth = 1200.dp
    val contentMaxWidth = 840.dp
    val wideContentMaxWidth = 1200.dp
    val codeContentMaxWidth = 1440.dp
    val formMaxWidth = 640.dp
    val navigationRailWidth = 96.dp
    val compactHorizontalPadding = 16.dp
    val expandedHorizontalPadding = 32.dp
}

object GithubExpressiveSizes {
    val minimumTouchTarget = 48.dp
    val standardIcon = 24.dp
}
