@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.feature.repository

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CallSplit
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NewReleases
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.LinearWavyProgressIndicator
import takagi.ru.monica.github.component.GithubSegmentedGroup
import takagi.ru.monica.github.component.GithubSegmentedItem
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Description
import androidx.compose.ui.draw.clip
import takagi.ru.monica.github.design.GithubIconShapeContainer
import takagi.ru.monica.github.design.GithubMetaTag
import takagi.ru.monica.github.design.GithubTonalPillBadge
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Button
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import takagi.ru.monica.R
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.component.GithubUserLink
import takagi.ru.monica.github.component.GithubDetailScaffold
import takagi.ru.monica.github.component.GithubMessageState
import takagi.ru.monica.github.component.GithubMetadataRow
import takagi.ru.monica.github.component.GithubOpenOnGithubButton
import takagi.ru.monica.github.component.GithubRefreshButton
import takagi.ru.monica.github.component.GithubSectionHeader
import takagi.ru.monica.github.design.GithubAdaptiveLayout
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.domain.GithubRepository
import takagi.ru.monica.github.domain.GithubRepositoryDetails
import takagi.ru.monica.github.navigation.GithubWebUrls
import takagi.ru.monica.ui.components.MarkdownImageContext
import takagi.ru.monica.ui.components.MarkdownPreviewText

@Composable
fun RepositoryDetailScreen(
    state: RepositoryDetailUiState,
    onAction: (RepositoryDetailAction) -> Unit,
    onBack: () -> Unit,
    onBrowseCode: (GithubRepositoryDetails) -> Unit,
    onOpenIssues: (GithubRepositoryDetails) -> Unit,
    onOpenPullRequests: (GithubRepositoryDetails) -> Unit,
    onOpenReleases: (GithubRepositoryDetails) -> Unit,
    onOpenMore: () -> Unit,
    isSignedIn: Boolean,
    onSignIn: () -> Unit,
    onOpenRepository: (GithubRepository) -> Unit,
    onOpenExternal: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val details = state.details
    GithubDetailScaffold(
        title = state.name,
        subtitle = state.owner,
        backContentDescription = stringResource(R.string.github_back),
        onBack = onBack,
        modifier = modifier,
        contentMaxWidth = GithubAdaptiveLayout.wideContentMaxWidth,
        actions = {
            GithubRefreshButton(
                onClick = { onAction(RepositoryDetailAction.Refresh) },
                enabled = !state.isRefreshing && !state.isLoadingDetails && !state.isUpdatingSettings
            )
            GithubOpenOnGithubButton(onClick = {
                onOpenExternal(details?.repository?.htmlUrl ?: GithubWebUrls.repository(state.fullName))
            })
        }
    ) { padding ->
        BoxWithConstraints(Modifier.fillMaxSize().padding(padding)) {
            when {
                details == null && state.isLoadingDetails -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        if (LocalDesignStyle.current == DesignStyle.MATERIAL) ContainedLoadingIndicator()
                        else CircularProgressIndicator()
                    }
                }
                details == null -> GithubMessageState(
                    title = stringResource(R.string.github_repository_load_error),
                    color = MaterialTheme.colorScheme.error,
                    actionLabel = stringResource(R.string.github_retry),
                    onAction = { onAction(RepositoryDetailAction.RetryDetails) },
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                else -> {
                    val summary: @Composable () -> Unit = {
                        RepositorySummary(
                            details = details,
                            onBrowseCode = onBrowseCode,
                            onOpenIssues = onOpenIssues,
                            onOpenPullRequests = onOpenPullRequests,
                            onOpenReleases = onOpenReleases,
                            onOpenMore = onOpenMore,
                            actions = {
                                RepositoryActionControls(
                                    state = state,
                                    isSignedIn = isSignedIn,
                                    onAction = onAction,
                                    onSignIn = onSignIn,
                                    onOpenRepository = onOpenRepository,
                                    modifier = Modifier.padding(top = 12.dp)
                                )
                            }
                        )
                    }
                    val readme: @Composable () -> Unit = {
                        RepositoryReadme(details, state,
                            onRetry = { onAction(RepositoryDetailAction.RetryReadme) },
                            onOpenExternal = onOpenExternal)
                    }
                    if (maxWidth >= GithubAdaptiveLayout.detailTwoPaneWidth *
                        androidx.compose.ui.platform.LocalDensity.current.fontScale.coerceAtLeast(1f)) {
                        Row(Modifier.fillMaxSize()) {
                            LazyColumn(Modifier.width(360.dp).fillMaxHeight(), contentPadding = PaddingValues(20.dp)) {
                                item { summary() }
                            }
                            VerticalDivider(Modifier.fillMaxHeight())
                            LazyColumn(Modifier.weight(1f).fillMaxHeight(), contentPadding = PaddingValues(horizontal = 28.dp, vertical = 12.dp)) {
                                item { readme() }
                            }
                        }
                    } else {
                        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)) {
                            item { summary() }
                            item { readme() }
                        }
                    }
                }
            }
            if (state.isLoadingDetails && details != null) {
                if (LocalDesignStyle.current == DesignStyle.MATERIAL) {
                    LinearWavyProgressIndicator(Modifier.fillMaxWidth().align(Alignment.TopCenter))
                } else {
                    LinearProgressIndicator(Modifier.fillMaxWidth().align(Alignment.TopCenter))
                }
            }
        }
    }
}

@Composable
private fun RepositorySummary(
    details: GithubRepositoryDetails,
    onBrowseCode: (GithubRepositoryDetails) -> Unit,
    onOpenIssues: (GithubRepositoryDetails) -> Unit,
    onOpenPullRequests: (GithubRepositoryDetails) -> Unit,
    onOpenReleases: (GithubRepositoryDetails) -> Unit,
    onOpenMore: () -> Unit,
    actions: @Composable () -> Unit
) {
    val repository = details.repository
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    Column(modifier = Modifier.fillMaxWidth()) {
        val headerContent: @Composable () -> Unit = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = if (material) GithubExpressiveShapes.heroBadge else GithubExpressiveShapes.control,
                    color = if (repository.isPrivate) MaterialTheme.colorScheme.tertiaryContainer
                        else MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(modifier = Modifier.padding(if (material) 15.dp else 13.dp), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (repository.isPrivate) Icons.Default.Lock else Icons.Default.Public,
                            contentDescription = null,
                            tint = if (repository.isPrivate) MaterialTheme.colorScheme.onTertiaryContainer
                                else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = repository.name,
                        style = if (material) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.headlineSmall,
                        fontWeight = if (material) FontWeight.ExtraBold else FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    GithubUserLink(
                        login = details.ownerLogin,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = repository.description ?: stringResource(R.string.github_no_description),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 14.dp)
            )

            if (details.isArchived || details.isFork || details.topics.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 14.dp).horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (details.isArchived) {
                        RepositoryTag(
                            text = stringResource(R.string.github_archived_repository),
                            icon = Icons.Default.Archive
                        )
                    }
                    if (details.isFork) {
                        RepositoryTag(
                            text = stringResource(R.string.github_fork_repository),
                            icon = Icons.AutoMirrored.Filled.CallSplit
                        )
                    }
                    details.topics.forEach { topic ->
                        RepositoryTag(text = topic)
                    }
                }
            }
            actions()
        }

        if (material) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = GithubExpressiveShapes.prominent,
                color = githubCardColor(),
                border = githubCardBorder()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    headerContent()
                }
            }
        } else {
            headerContent()
        }

        if (material) {
            Button(
                onClick = { onBrowseCode(details) },
                shapes = ButtonDefaults.shapes(),
                modifier = Modifier.fillMaxWidth().padding(top = 14.dp).heightIn(min = 52.dp)
            ) {
                Icon(Icons.Default.Code, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.github_browse_code), style = MaterialTheme.typography.labelLarge)
            }
        } else {
            Button(
                onClick = { onBrowseCode(details) },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                shape = GithubExpressiveShapes.control
            ) {
                Icon(Icons.Default.Code, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.github_browse_code))
            }
        }

        Spacer(Modifier.height(14.dp))
        GithubSegmentedGroup {
            GithubSegmentedItem(index = 0, count = 4) {
                GithubCompactNavRow(
                    icon = Icons.Default.BugReport,
                    iconContainer = GithubSectionTints.issues,
                    label = stringResource(R.string.github_view_issues),
                    count = formatCount(details.openIssues),
                    showDivider = false
                ) { onOpenIssues(details) }
            }
            GithubSegmentedItem(index = 1, count = 4) {
                GithubCompactNavRow(
                    icon = Icons.AutoMirrored.Filled.CallSplit,
                    iconContainer = GithubSectionTints.pulls,
                    label = stringResource(R.string.github_view_pull_requests),
                    showDivider = false
                ) { onOpenPullRequests(details) }
            }
            GithubSegmentedItem(index = 2, count = 4) {
                GithubCompactNavRow(
                    icon = Icons.Default.NewReleases,
                    iconContainer = GithubSectionTints.neutral,
                    label = stringResource(R.string.github_view_releases),
                    showDivider = false
                ) { onOpenReleases(details) }
            }
            GithubSegmentedItem(index = 3, count = 4) {
                GithubCompactNavRow(
                    icon = Icons.Default.MoreHoriz,
                    iconContainer = GithubSectionTints.neutral,
                    label = stringResource(R.string.github_repository_more),
                    showDivider = false
                ) { onOpenMore() }
            }
        }
    }
}

@Composable
internal fun RepositoryBranchProtection(
    state: RepositoryDetailUiState,
    onRetry: () -> Unit
) {
    GithubSectionHeader(title = stringResource(R.string.github_branch_protection))
    when {
        state.isLoadingBranchProtection -> LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        state.branchProtectionError -> GithubMessageState(
            title = stringResource(R.string.github_branch_protection_error),
            color = MaterialTheme.colorScheme.error,
            actionLabel = stringResource(R.string.github_retry),
            onAction = onRetry
        )
        state.branchProtection != null -> Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.container,
            color = MaterialTheme.colorScheme.surfaceContainerLow
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = state.branchProtection.branch,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                GithubMetadataRow(
                    icon = Icons.Default.BugReport,
                    title = stringResource(R.string.github_required_checks),
                    value = state.branchProtection.requiredStatusChecks.toString(),
                    modifier = Modifier.padding(top = 8.dp)
                )
                GithubMetadataRow(
                    icon = Icons.Default.Balance,
                    title = stringResource(R.string.github_required_reviews),
                    value = state.branchProtection.requiredApprovingReviews?.toString()
                        ?: stringResource(R.string.github_not_configured)
                )
                GithubMetadataRow(
                    icon = Icons.Default.Lock,
                    title = stringResource(R.string.github_enforce_admins),
                    value = stringResource(
                        if (state.branchProtection.enforceAdmins) R.string.github_enabled
                        else R.string.github_disabled
                    )
                )
            }
        }
    }
}

internal object GithubSectionTints {
    val issues = Color(0xFF3FB950)
    val pulls = Color(0xFF539BF5)
    val discussions = Color(0xFFAB7DF8)
    val actions = Color(0xFFD4A72C)
    val neutral = Color(0xFF8B949E)
}

@Composable
internal fun GithubCompactNavRow(
    icon: ImageVector,
    iconContainer: Color,
    label: String,
    count: String? = null,
    showDivider: Boolean = true,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val contentAlpha = if (enabled) 1f else 0.38f
    val nothing = LocalDesignStyle.current == DesignStyle.NOTHING
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = if (material) 62.dp else 56.dp)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 15.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (material) {
            GithubIconShapeContainer(
                icon = icon,
                containerColor = iconContainer.copy(alpha = 0.16f * contentAlpha),
                contentColor = iconContainer.copy(alpha = contentAlpha),
                size = 40.dp,
                iconSize = 20.dp
            )
        } else {
            Surface(
                shape = GithubExpressiveShapes.compact,
                color = if (nothing) Color.Transparent else iconContainer.copy(alpha = contentAlpha),
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = if (nothing) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = contentAlpha)
                            else Color.White.copy(alpha = contentAlpha),
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = if (material) FontWeight.SemiBold else FontWeight.Normal,
            color = LocalContentColor.current.copy(alpha = contentAlpha),
            modifier = Modifier
                .weight(1f)
                .padding(start = 14.dp)
        )
        if (count != null) {
            if (material) {
                GithubTonalPillBadge(
                    text = count,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(start = 8.dp)
                )
            } else {
                Text(
                    text = count,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = contentAlpha),
                    modifier = Modifier.padding(start = 14.dp)
                )
            }
        }
        if (material) {
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
    if (showDivider) {
        HorizontalDivider(
            modifier = Modifier.padding(start = 62.dp),
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
        )
    }
}

@Composable
internal fun RepositorySettingsMenu(
    fullName: String,
    onOpenExternal: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier = modifier) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.control
        ) {
            Icon(Icons.Default.Settings, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(stringResource(R.string.github_repository_settings))
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            listOf(
                R.string.github_settings_general to GithubWebUrls.repositorySettings(fullName),
                R.string.github_settings_branches to GithubWebUrls.repositoryBranchesSettings(fullName),
                R.string.github_settings_actions to GithubWebUrls.repositoryActionsSettings(fullName),
                R.string.github_settings_collaborators to GithubWebUrls.repositoryCollaboratorsSettings(fullName),
                R.string.github_settings_webhooks to GithubWebUrls.repositoryWebhooksSettings(fullName)
            ).forEach { (label, url) ->
                DropdownMenuItem(
                    text = { Text(stringResource(label)) },
                    onClick = {
                        expanded = false
                        onOpenExternal(url)
                    }
                )
            }
        }
    }
}

@Composable
internal fun RepositoryTopicsEditor(
    topics: List<String>,
    isUpdating: Boolean,
    failure: RepositoryWriteFailure?,
    enabled: Boolean,
    onUpdate: (List<String>) -> Unit,
    modifier: Modifier = Modifier
) {
    var open by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }
    // A submission stays pending until the repository reply lands, so the dialog can
    // close on success and hold its draft open on failure.
    var pending by remember { mutableStateOf(false) }
    LaunchedEffect(isUpdating, failure) {
        if (pending && !isUpdating && failure == null) {
            pending = false
            open = false
        }
    }
    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedButton(
            onClick = {
                text = topics.joinToString(", ")
                open = true
            },
            enabled = enabled && !isUpdating,
            modifier = Modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.control
        ) {
            Text(stringResource(R.string.github_edit_topics))
        }
        if (failure != null && !open) {
            TopicsFailureNotice(failure = failure, modifier = Modifier.padding(top = 4.dp))
        }
    }
    if (open) {
        AlertDialog(
            onDismissRequest = {
                if (!isUpdating) {
                    pending = false
                    open = false
                }
            },
            title = { Text(stringResource(R.string.github_edit_topics)) },
            text = {
                Column {
                    OutlinedTextField(
                        value = text,
                        onValueChange = { text = it },
                        enabled = !isUpdating,
                        singleLine = false,
                        minLines = 2,
                        label = { Text(stringResource(R.string.github_topics_hint)) }
                    )
                    if (failure != null) {
                        TopicsFailureNotice(failure = failure, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pending = true
                        onUpdate(
                            text.split(',')
                                .map(String::trim)
                                .filter(String::isNotBlank)
                        )
                    },
                    enabled = !isUpdating
                ) {
                    Text(stringResource(R.string.github_save))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        pending = false
                        open = false
                    },
                    enabled = !isUpdating
                ) {
                    Text(stringResource(R.string.github_cancel))
                }
            }
        )
    }
}

@Composable
private fun TopicsFailureNotice(failure: RepositoryWriteFailure, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.github_topics_update_error),
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            text = repositoryActionFailureText(failure),
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun RepositoryTag(text: String, icon: ImageVector? = null) {
    GithubMetaTag(
        text = text,
        icon = icon,
        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    )
}

@Composable
private fun RepositoryReadme(
    details: GithubRepositoryDetails,
    state: RepositoryDetailUiState,
    onRetry: () -> Unit,
    onOpenExternal: (String) -> Unit
) {
    GithubSectionHeader(
        title = stringResource(R.string.github_readme),
        icon = Icons.Default.Description,
        iconContainerColor = MaterialTheme.colorScheme.primaryContainer,
        iconTint = MaterialTheme.colorScheme.onPrimaryContainer
    )
    when {
        state.isLoadingReadme -> {
            Box(
                modifier = Modifier.fillMaxWidth().padding(vertical = 36.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        state.readmeError -> {
            GithubMessageState(
                title = stringResource(R.string.github_readme_load_error),
                color = MaterialTheme.colorScheme.error,
                actionLabel = stringResource(R.string.github_retry),
                onAction = onRetry
            )
        }
        state.readme.isNullOrBlank() -> {
            GithubMessageState(title = stringResource(R.string.github_no_readme))
        }
        else -> {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = GithubExpressiveShapes.container,
                color = githubCardColor(),
                border = githubCardBorder()
            ) {
                MarkdownPreviewText(
                    markdown = state.readme,
                    imageBitmaps = emptyMap(),
                    onOpenExternalLink = { link ->
                        onOpenExternal(
                            GithubWebUrls.resolveMarkdownLink(
                                fullName = details.repository.fullName,
                                ref = details.defaultBranch,
                                sourcePath = "",
                                target = link
                            )
                        )
                    },
                    imageContext = MarkdownImageContext(details.repository.fullName, details.defaultBranch),
                    maxElements = 160,
                    modifier = Modifier.padding(20.dp)
                )
            }
        }
    }
}

private fun formatCount(value: Int): String = when {
    value >= 1_000_000 -> "%.1fM".format(value / 1_000_000f)
    value >= 1_000 -> "%.1fk".format(value / 1_000f)
    else -> value.toString()
}
