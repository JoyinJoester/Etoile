@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.component

import android.graphics.Color as AndroidColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.FilledTonalToggleButtonDefaults
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.foundation.border
import androidx.compose.material.icons.filled.Schedule
import takagi.ru.monica.github.design.GithubIconShapeContainer
import takagi.ru.monica.github.design.GithubMetaTag
import takagi.ru.monica.github.design.GithubTonalPillBadge
import takagi.ru.monica.github.design.githubCanvasColor
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubChromeColor
import takagi.ru.monica.github.design.githubChromeDividerColor
import takagi.ru.monica.github.design.githubLanguageColor
import takagi.ru.monica.github.design.githubSubtleCardColor
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import takagi.ru.monica.R
import takagi.ru.monica.github.design.GithubAdaptiveLayout
import takagi.ru.monica.github.design.GithubExpressiveMotion
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.GithubExpressiveSizes
import takagi.ru.monica.github.domain.GithubRepository
import takagi.ru.monica.github.domain.GithubIssueLabel

val LocalGithubUserNavigator = staticCompositionLocalOf<(String) -> Unit> { {} }

@Composable
fun GithubUserLink(
    login: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = MaterialTheme.colorScheme.primary,
    avatarUrl: String? = null,
    maxLines: Int = 1
) {
    val navigate = LocalGithubUserNavigator.current
    Row(
        modifier = modifier.clickable { navigate(login) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (avatarUrl != null) {
            GithubAvatar(login = login, avatarUrl = avatarUrl, size = 20.dp)
            Spacer(Modifier.width(6.dp))
        }
        Text(
            text = login,
            color = color,
            style = style,
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GithubUserMetadataLine(
    prefix: String,
    login: String,
    suffix: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.labelMedium,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    avatarUrl: String? = null
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (prefix.isNotEmpty()) {
            Text(prefix.trim(), style = style, color = color)
        }
        GithubUserLink(login = login, style = style, avatarUrl = avatarUrl)
        if (suffix.isNotEmpty()) {
            Text(
                text = suffix.trim(),
                style = style,
                color = color
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GithubModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        content = content
    )
}

@Composable
fun GithubSheetHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    leadingContent: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leadingContent?.invoke()
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GithubDetailScaffold(
    title: String,
    backContentDescription: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
    contentMaxWidth: Dp = GithubAdaptiveLayout.contentMaxWidth,
    snackbarHostState: SnackbarHostState? = null,
    floatingActionButton: @Composable () -> Unit = {},
    showGithubServiceStatus: Boolean = true,
    content: @Composable (PaddingValues) -> Unit
) {
    val separateSubtitle = subtitle != null && LocalDensity.current.fontScale > 1.2f
    val canvasColor = githubCanvasColor()
    val chromeColor = githubChromeColor()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { if (snackbarHostState != null) SnackbarHost(snackbarHostState) },
        floatingActionButton = floatingActionButton,
        topBar = {
            Column(
                modifier = Modifier.fillMaxWidth().background(chromeColor),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TopAppBar(
                    modifier = Modifier.widthIn(max = contentMaxWidth).fillMaxWidth(),
                    scrollBehavior = scrollBehavior,
                    navigationIcon = {
                        FilledTonalIconButton(
                            onClick = onBack,
                            shapes = IconButtonDefaults.shapes(),
                            modifier = Modifier
                                .padding(start = 6.dp)
                                .sizeIn(
                                    minWidth = GithubExpressiveSizes.minimumTouchTarget,
                                    minHeight = GithubExpressiveSizes.minimumTouchTarget
                                ),
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = backContentDescription)
                        }
                    },
                    title = {
                        Column(modifier = Modifier.padding(start = 6.dp)) {
                            Text(
                                title,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            subtitle?.takeUnless { separateSubtitle }?.let {
                                Text(
                                    text = it,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    },
                    actions = actions,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = chromeColor,
                        scrolledContainerColor = chromeColor
                    )
                )
                if (separateSubtitle) {
                    Text(
                        text = subtitle.orEmpty(),
                        modifier = Modifier.widthIn(max = contentMaxWidth).fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (showGithubServiceStatus) GithubServiceStatusNotices(
                    modifier = Modifier.widthIn(max = contentMaxWidth)
                        .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                )
                HorizontalDivider(thickness = 1.dp, color = githubChromeDividerColor())
            }
        },
        containerColor = canvasColor,
        content = { padding ->
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Box(Modifier.widthIn(max = contentMaxWidth).fillMaxSize()) {
                    content(padding)
                }
            }
        }
    )
}

/** Toolbar refresh action sharing the accessible touch target of the other actions. */
@Composable
fun GithubRefreshButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    IconButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .sizeIn(
                minWidth = GithubExpressiveSizes.minimumTouchTarget,
                minHeight = GithubExpressiveSizes.minimumTouchTarget
            )
            .then(modifier)
    ) {
        Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = stringResource(R.string.github_web_refresh),
            modifier = Modifier.size(GithubExpressiveSizes.standardIcon)
        )
    }
}

@Composable
fun GithubOpenOnGithubButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .sizeIn(
                minWidth = GithubExpressiveSizes.minimumTouchTarget,
                minHeight = GithubExpressiveSizes.minimumTouchTarget
            )
            .then(modifier)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
            contentDescription = stringResource(R.string.github_open_on_github),
            modifier = Modifier.size(GithubExpressiveSizes.standardIcon)
        )
    }
}

@Composable
fun GithubSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    action: String? = null,
    onAction: (() -> Unit)? = null,
    compact: Boolean = false,
    actionEnabled: Boolean = true,
    icon: ImageVector? = null,
    iconContainerColor: Color? = null,
    iconTint: Color? = null,
    badgeText: String? = null
) {
    BoxWithConstraints(
        modifier = modifier.fillMaxWidth().padding(top = if (compact) 16.dp else 22.dp, bottom = 10.dp)
    ) {
        val heading: @Composable (Modifier) -> Unit = { rowModifier ->
            Row(
                modifier = rowModifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (icon != null) {
                    GithubIconShapeContainer(
                        icon = icon,
                        containerColor = iconContainerColor ?: MaterialTheme.colorScheme.primaryContainer,
                        contentColor = iconTint ?: MaterialTheme.colorScheme.onPrimaryContainer,
                        size = 30.dp,
                        iconSize = 17.dp,
                        shape = RoundedCornerShape(10.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f, fill = false).semantics { heading() }
                )
                if (!badgeText.isNullOrBlank()) {
                    GithubTonalPillBadge(
                        text = badgeText,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
        val actionContent: @Composable () -> Unit = {
            if (action != null && onAction != null) {
                TextButton(
                    onClick = onAction,
                    enabled = actionEnabled,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(action, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        if (action != null && (maxWidth < 340.dp || LocalDensity.current.fontScale > 1.3f)) {
            Column(modifier = Modifier.fillMaxWidth()) {
                heading(Modifier.fillMaxWidth())
                Box(Modifier.align(Alignment.End)) { actionContent() }
            }
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                heading(Modifier.weight(1f))
                actionContent()
            }
        }
    }
}

@Composable
fun GithubMetric(
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    compact: Boolean = false
) {
    val metricShape = RoundedCornerShape(20.dp)
    val metricColor = githubCardColor()
    val border = githubCardBorder()
    if (onClick != null) {
        Surface(onClick = onClick, modifier = modifier, shape = metricShape, color = metricColor, border = border) {
            GithubMetricContent(value = value, label = label, accent = accent, compact = compact)
        }
    } else {
        Surface(modifier = modifier, shape = metricShape, color = metricColor, border = border) {
            GithubMetricContent(value = value, label = label, accent = accent, compact = compact)
        }
    }
}

@Composable
private fun GithubMetricContent(value: String, label: String, accent: Color, compact: Boolean) {
    Column(modifier = Modifier.padding(horizontal = if (compact) 12.dp else 14.dp, vertical = if (compact) 10.dp else 12.dp)) {
        Text(
            value,
            style = if (compact) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = accent,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = label,
            style = if (compact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun GithubFilterRow(
    labels: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val fontScale = LocalDensity.current.fontScale.coerceAtLeast(1f)
    BoxWithConstraints(modifier.fillMaxWidth()) {
        val requiredWidth = labels.sumOf { it.length.coerceAtLeast(4) * 10 + 44 }.dp * fontScale
        if (labels.size in 2..4 && maxWidth >= requiredWidth) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = GithubExpressiveShapes.pill,
                color = githubSubtleCardColor(),
                border = githubCardBorder()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween)
                ) {
                    labels.forEachIndexed { index, label ->
                        val checked = selectedIndex == index
                        val shapes = when (index) {
                            0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                            labels.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                            else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                        }
                        FilledTonalToggleButton(
                            checked = checked,
                            onCheckedChange = { onSelected(index) },
                            modifier = Modifier.weight(1f).heightIn(min = 42.dp),
                            shapes = shapes,
                            colors = FilledTonalToggleButtonDefaults.colors(
                                containerColor = Color.Transparent,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        ) {
                            if (checked) {
                                Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                            }
                            Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.labelLarge, fontWeight = if (checked) FontWeight.Bold else FontWeight.Medium)
                        }
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                labels.forEachIndexed { index, label ->
                    val selected = selectedIndex == index
                    FilterChip(
                        selected = selected,
                        onClick = { onSelected(index) },
                        label = { Text(label) },
                        leadingIcon = if (selected) {
                            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        } else null,
                        shape = GithubExpressiveShapes.pill,
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = githubCardColor(),
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f),
                            selectedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                            selectedBorderWidth = 1.25.dp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun GithubSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    trailingIcon: (@Composable () -> Unit)? = null,
    compact: Boolean = false,
    enabled: Boolean = true,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    val searchContainer = githubCardColor()
    val searchShape = GithubExpressiveShapes.pill
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .border(githubCardBorder(), searchShape)
            .semantics { contentDescription = label },
        singleLine = true,
        enabled = enabled,
        keyboardActions = keyboardActions,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
        trailingIcon = trailingIcon,
        placeholder = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        shape = searchShape,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = searchContainer,
            unfocusedContainerColor = searchContainer,
            disabledContainerColor = searchContainer,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun GithubMessageState(
    title: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    description: String? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    val cardShape = GithubExpressiveShapes.container
    Column(
        modifier = modifier.fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(cardShape)
            .background(githubCardColor())
            .border(githubCardBorder(), cardShape)
            .padding(18.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(title, style = MaterialTheme.typography.titleSmall, color = color)
        description?.takeIf(String::isNotBlank)?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        if (actionLabel != null && onAction != null) {
            TextButton(onClick = onAction, contentPadding = PaddingValues(horizontal = 0.dp, vertical = 8.dp)) {
                Text(actionLabel)
            }
        }
    }
}

/**
 * Full-width empty or error state for a list surface.
 *
 * [GithubMessageState] stays the right choice for short notes rendered inside a card or a row; this
 * one claims vertical space and centres a tonal icon, so it only suits a surface that has nothing
 * else to show.
 */
@Composable
fun GithubEmptyState(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    description: String? = null,
    accent: Color = MaterialTheme.colorScheme.secondary,
    accentContainer: Color = MaterialTheme.colorScheme.secondaryContainer,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(88.dp)
                .background(accentContainer.copy(alpha = 0.42f), GithubExpressiveShapes.emptyBadge),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(accentContainer, GithubExpressiveShapes.emptyBadge),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 18.dp)
        )
        if (description != null) {
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        if (actionLabel != null && onAction != null) {
            Button(
                onClick = onAction,
                shapes = ButtonDefaults.shapes(),
                modifier = Modifier.padding(top = 20.dp).heightIn(min = 48.dp)
            ) {
                Text(actionLabel)
            }
        }
    }
}

@Composable
fun GithubCenteredProgress(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth().padding(vertical = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        ContainedLoadingIndicator()
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GithubRepositoryRow(
    repository: GithubRepository,
    descriptionFallback: String,
    languageFallback: String,
    updatedFallback: String,
    modifier: Modifier = Modifier,
    trailingContent: (@Composable () -> Unit)? = null,
    leadingContent: (@Composable () -> Unit)? = null,
    showDivider: Boolean = true,
    onLongClick: (() -> Unit)? = null,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .githubCollectionSurface()
            .combinedClickable(
                onLongClick = onLongClick,
                onClick = onClick,
                role = Role.Button
            )
            .githubCollectionPadding()
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (leadingContent != null) {
                leadingContent()
                Spacer(Modifier.width(10.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            GithubIconShapeContainer(
                icon = if (repository.isPrivate) Icons.Default.Lock else Icons.Default.Public,
                containerColor = if (repository.isPrivate) MaterialTheme.colorScheme.tertiaryContainer
                    else MaterialTheme.colorScheme.primaryContainer,
                contentColor = if (repository.isPrivate) MaterialTheme.colorScheme.onTertiaryContainer
                    else MaterialTheme.colorScheme.onPrimaryContainer,
                size = 40.dp,
                iconSize = 19.dp
            )
            Spacer(Modifier.width(12.dp))
            val slashIndex = repository.fullName.indexOf('/')
            if (slashIndex in 1 until repository.fullName.lastIndex) {
                val muted = MaterialTheme.colorScheme.onSurfaceVariant
                val strong = MaterialTheme.colorScheme.onSurface
                val formatted = buildAnnotatedString {
                    withStyle(SpanStyle(color = muted, fontWeight = FontWeight.Medium)) {
                        append(repository.fullName.substring(0, slashIndex + 1))
                    }
                    withStyle(SpanStyle(color = strong, fontWeight = FontWeight.Bold)) {
                        append(repository.fullName.substring(slashIndex + 1))
                    }
                }
                Text(formatted, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
            } else {
                Text(repository.fullName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            if (trailingContent != null) {
                trailingContent()
                Spacer(Modifier.width(8.dp))
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline, modifier = Modifier.size(18.dp))
        }
        Text(
            text = repository.description ?: descriptionFallback,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 10.dp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        FlowRow(
            modifier = Modifier.padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val langColor = githubLanguageColor(repository.language)
            GithubMetaTag(
                text = repository.language ?: languageFallback,
                dotColor = langColor,
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
            GithubMetaTag(
                text = formatStars(repository.stars),
                icon = Icons.Default.Star,
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                iconTint = MaterialTheme.colorScheme.primary
            )
            GithubMetaTag(
                text = githubRelativeTimeOrElse(repository.updatedAt, updatedFallback),
                icon = Icons.Default.Schedule,
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
            }
        }
    }
}

@Composable
fun GithubMetadataRow(
    icon: ImageVector,
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    valueContent: @Composable RowScope.() -> Unit = {
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
        )
    }
) {
    val fontScale = LocalDensity.current.fontScale.coerceAtLeast(1f)
    BoxWithConstraints(modifier = modifier.fillMaxWidth().padding(vertical = 9.dp)) {
        val stacked = maxWidth / fontScale < 320.dp
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GithubIconShapeContainer(
                icon = icon,
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                size = 38.dp,
                iconSize = 19.dp
            )
            if (stacked) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(modifier = Modifier.fillMaxWidth(), content = valueContent)
                }
            } else {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(0.4f)
                )
                Row(
                    modifier = Modifier.weight(0.6f),
                    horizontalArrangement = Arrangement.End,
                    content = valueContent
                )
            }
        }
    }
}

@Composable
fun GithubLabelRow(
    labels: List<GithubIssueLabel>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        labels.forEach { label ->
            val background = githubLabelColor(label.color)
            val foreground = if (background.luminance() > 0.52f) Color.Black else Color.White
            Surface(shape = GithubExpressiveShapes.pill, color = background) {
                Text(
                    text = label.name,
                    style = MaterialTheme.typography.labelMedium,
                    color = foreground,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

private fun githubLabelColor(value: String): Color = runCatching {
    Color(AndroidColor.parseColor("#${value.removePrefix("#")}"))
}.getOrDefault(Color(0xFF6E7781))

private fun formatStars(stars: Int): String = when {
    stars >= 1_000_000 -> "%.1fM".format(stars / 1_000_000f)
    stars >= 1_000 -> "%.1fk".format(stars / 1_000f)
    else -> stars.toString()
}
