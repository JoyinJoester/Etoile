@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.design

import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Material 3 Expressive 形状体系：
 * 20dp/28dp 精致容器圆角、分段卡片圆角（外 20dp / 内 6dp）、微标签圆角（9dp）、
 * 图标方圆（14dp）与官方有机形态（Cookie / SoftBurst / Clover）。
 */
object GithubExpressiveShapes {
    val compact: RoundedCornerShape = RoundedCornerShape(12.dp)
    val iconSquircle: RoundedCornerShape = RoundedCornerShape(14.dp)
    val metaTag: RoundedCornerShape = RoundedCornerShape(9.dp)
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
        @Composable get() = MaterialShapes.Cookie9Sided.toShape()

    val cloverBadge: Shape
        @Composable get() = MaterialShapes.Clover4Leaf.toShape()

    fun segmentedItem(index: Int, count: Int): RoundedCornerShape {
        val outer = 20.dp
        val inner = 6.dp
        return when {
            count <= 1 -> RoundedCornerShape(outer)
            index == 0 -> RoundedCornerShape(topStart = outer, topEnd = outer, bottomStart = inner, bottomEnd = inner)
            index == count - 1 -> RoundedCornerShape(topStart = inner, topEnd = inner, bottomStart = outer, bottomEnd = outer)
            else -> RoundedCornerShape(inner)
        }
    }
}

/**
 * Material 3 Expressive 表面色阶分离：
 * 深色模式下画布使用 surface、卡片使用 surfaceContainer、顶栏/底栏使用 surfaceContainerLow；
 * 浅色模式下画布使用 surfaceContainerLow、卡片使用 surfaceContainerLowest，配合 1dp 精细描边形成清晰层次。
 */
@Composable
fun githubCanvasColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surface else scheme.surfaceContainerLow
}

@Composable
fun githubChromeColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (scheme.surface.luminance() < 0.5f) scheme.surfaceContainerLow else scheme.surfaceContainer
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
fun githubHighlightedCardColor(): Color {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < 0.5f
    return if (isDark) scheme.primaryContainer.copy(alpha = 0.36f) else scheme.primaryContainer.copy(alpha = 0.42f)
}

/** 精致 1dp 卡片描边：选中/高亮态使用 1.5dp primary 强调描边。 */
@Composable
fun githubCardBorder(highlighted: Boolean = false): BorderStroke {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < 0.5f
    return if (highlighted) {
        BorderStroke(1.5.dp, scheme.primary.copy(alpha = if (isDark) 0.62f else 0.55f))
    } else {
        BorderStroke(1.dp, scheme.outlineVariant.copy(alpha = if (isDark) 0.32f else 0.48f))
    }
}

@Composable
fun githubChromeDividerColor(): Color {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < 0.5f
    return scheme.outlineVariant.copy(alpha = if (isDark) 0.28f else 0.42f)
}

/** 标志性图标容器：方圆/有机形态 + 柔和色块 + 极细内描边。 */
@Composable
fun GithubIconShapeContainer(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
    contentColor: Color = MaterialTheme.colorScheme.onSecondaryContainer,
    size: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    shape: Shape = GithubExpressiveShapes.iconSquircle,
    borderColor: Color? = null
) {
    val stroke = borderColor ?: MaterialTheme.colorScheme.outlineVariant.copy(
        alpha = if (MaterialTheme.colorScheme.surface.luminance() < 0.5f) 0.24f else 0.32f
    )
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(containerColor)
            .border(1.dp, stroke, shape),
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

/** 精致微标签（列表项下方带图标/色点的彩色元数据徽章）。 */
@Composable
fun GithubMetaTag(
    text: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    dotColor: Color? = null,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    iconTint: Color = contentColor,
    bordered: Boolean = true
) {
    val shape = GithubExpressiveShapes.metaTag
    val stroke = MaterialTheme.colorScheme.outlineVariant.copy(
        alpha = if (MaterialTheme.colorScheme.surface.luminance() < 0.5f) 0.22f else 0.35f
    )
    Row(
        modifier = modifier
            .clip(shape)
            .background(containerColor)
            .then(if (bordered) Modifier.border(0.75.dp, stroke, shape) else Modifier)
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
            fontWeight = FontWeight.SemiBold,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/** 紧凑胶囊计数/状态徽章（用于顶栏、分区标题与导航项尾部）。 */
@Composable
fun GithubTonalPillBadge(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSecondaryContainer
) {
    val stroke = contentColor.copy(alpha = 0.14f)
    Box(
        modifier = modifier
            .clip(GithubExpressiveShapes.pill)
            .background(containerColor)
            .border(0.75.dp, stroke, GithubExpressiveShapes.pill)
            .padding(horizontal = 9.dp, vertical = 3.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/** Material 3 Expressive 物理弹簧动效规范。 */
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

/** GitHub 常见编程语言的标准识别色点，用于仓库卡片与详情页元数据。 */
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
