@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CallSplit
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import takagi.ru.monica.R
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.component.GithubAdaptiveGrid
import takagi.ru.monica.github.component.GithubAvatar
import takagi.ru.monica.github.component.GithubCenteredProgress
import takagi.ru.monica.github.component.GithubContributionHeatmap
import takagi.ru.monica.github.component.GithubMessageState
import takagi.ru.monica.github.component.GithubPreferenceRow
import takagi.ru.monica.github.component.GithubRepositoryRow
import takagi.ru.monica.github.component.GithubScreenIntro
import takagi.ru.monica.github.component.GithubSectionHeader
import takagi.ru.monica.github.component.GithubSegmentedGroup
import takagi.ru.monica.github.component.GithubSegmentedItem
import takagi.ru.monica.github.component.GithubSkeletonList
import takagi.ru.monica.github.component.GithubSkeletonRow
import takagi.ru.monica.github.component.githubFullSpanItem
import takagi.ru.monica.github.design.GithubAdaptiveLayout
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.domain.GithubAccount
import takagi.ru.monica.github.domain.GithubRepository
import takagi.ru.monica.github.domain.GithubSession
import takagi.ru.monica.github.feature.mywork.MyConversationsKind
import takagi.ru.monica.github.feature.starred.StarredUiState
import takagi.ru.monica.github.navigation.GithubWebUrls

@Composable
fun HomeScreen(
    session: GithubSession,
    starredState: StarredUiState,
    contributionsState: HomeContributionsState?,
    onSignIn: () -> Unit,
    onRetrySession: () -> Unit,
    onRetryContributions: () -> Unit,
    onOpenStarred: () -> Unit,
    onOpenRepositories: () -> Unit,
    onOpenOrganizations: () -> Unit,
    onOpenMyConversations: (MyConversationsKind) -> Unit,
    onOpenRepository: (GithubRepository) -> Unit,
    onOpenExternal: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    BoxWithConstraints(modifier) {
        val expanded = maxWidth >= GithubAdaptiveLayout.detailWorkspaceWidth * LocalDensity.current.fontScale.coerceAtLeast(1f)
        GithubAdaptiveGrid(
            modifier = Modifier.fillMaxSize(),
            minimumColumnWidth = 440.dp,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp)
        ) {
            githubFullSpanItem(key = "intro") {
                if (material && session is GithubSession.SignedIn) {
                    HomeSignedInHero(
                        account = session.account,
                        modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                    )
                } else {
                    GithubScreenIntro(
                        subtitle = stringResource(R.string.github_home_subtitle)
                    )
                }
            }
            githubFullSpanItem(key = "my-work") {
                when (session) {
                    GithubSession.Loading -> Box(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        GithubCenteredProgress()
                    }

                    GithubSession.SignedOut -> HomeSignedOutHero(
                        onSignIn = onSignIn,
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    is GithubSession.Error -> GithubMessageState(
                        title = stringResource(R.string.github_session_error),
                        actionLabel = stringResource(R.string.github_retry_session),
                        onAction = onRetrySession,
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    is GithubSession.SignedIn -> MyWorkSection(
                        account = session.account,
                        onOpenStarred = onOpenStarred,
                        onOpenRepositories = onOpenRepositories,
                        onOpenOrganizations = onOpenOrganizations,
                        onOpenMyConversations = onOpenMyConversations,
                        onOpenExternal = onOpenExternal
                    )
                }
            }
            if (session is GithubSession.SignedIn) {
                item(key = "contributions") {
                    ContributionsSection(
                        state = contributionsState,
                        onRetry = onRetryContributions,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
                item(key = "favorites") {
                    Column(Modifier.padding(top = if (expanded) 12.dp else 0.dp)) {
                        FavoritesSection(
                            state = starredState,
                            onOpenStarred = onOpenStarred,
                            onOpenRepository = onOpenRepository
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HomeSignedInHero(
    account: GithubAccount,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = GithubExpressiveShapes.prominent,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        border = githubCardBorder(highlighted = true)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .background(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                        GithubExpressiveShapes.avatarExpressive
                    ),
                contentAlignment = Alignment.Center
            ) {
                GithubAvatar(
                    login = account.login,
                    avatarUrl = account.avatarUrl,
                    size = 58.dp,
                    shape = GithubExpressiveShapes.avatarExpressive,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = account.name?.takeIf(String::isNotBlank) ?: account.login,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(R.string.github_user_handle, account.login),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                FlowRow(
                    modifier = Modifier.padding(top = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    HomeHeroStatChip(
                        value = account.followers.toString(),
                        label = stringResource(R.string.github_followers)
                    )
                    HomeHeroStatChip(
                        value = account.following.toString(),
                        label = stringResource(R.string.github_following)
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeHeroStatChip(value: String, label: String) {
    Surface(
        shape = GithubExpressiveShapes.pill,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.42f),
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        border = githubCardBorder()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(value, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.ExtraBold)
            Text(label, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun MyWorkSection(
    account: GithubAccount,
    onOpenStarred: () -> Unit,
    onOpenRepositories: () -> Unit,
    onOpenOrganizations: () -> Unit,
    onOpenMyConversations: (MyConversationsKind) -> Unit,
    onOpenExternal: (String) -> Unit
) {
    GithubSectionHeader(
        title = stringResource(R.string.github_home_my_work),
        icon = Icons.Default.Work,
        iconContainerColor = MaterialTheme.colorScheme.primaryContainer,
        iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
        compact = true
    )
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    val scheme = MaterialTheme.colorScheme
    val count = 7
    GithubSegmentedGroup {
        GithubSegmentedItem(index = 0, count = count) {
            GithubPreferenceRow(
                icon = Icons.Default.Star,
                title = stringResource(R.string.github_starred),
                value = if (material) "" else stringResource(R.string.github_manage),
                iconContainerColor = scheme.tertiaryContainer,
                iconTint = scheme.onTertiaryContainer,
                onClick = onOpenStarred
            )
        }
        GithubSegmentedItem(index = 1, count = count) {
            GithubPreferenceRow(
                icon = Icons.Default.Folder,
                title = stringResource(R.string.github_repositories),
                value = account.publicRepositories.toString(),
                iconContainerColor = scheme.primaryContainer,
                iconTint = scheme.onPrimaryContainer,
                onClick = onOpenRepositories
            )
        }
        GithubSegmentedItem(index = 2, count = count) {
            GithubPreferenceRow(
                icon = Icons.Default.Public,
                title = stringResource(R.string.github_organizations),
                value = if (material) "" else stringResource(R.string.github_open),
                iconContainerColor = scheme.secondaryContainer,
                iconTint = scheme.onSecondaryContainer,
                onClick = onOpenOrganizations
            )
        }
        GithubSegmentedItem(index = 3, count = count) {
            GithubPreferenceRow(
                icon = Icons.Default.RadioButtonChecked,
                title = stringResource(R.string.github_my_issues),
                value = if (material) "" else stringResource(R.string.github_open),
                iconContainerColor = scheme.primaryContainer,
                iconTint = scheme.onPrimaryContainer,
                onClick = { onOpenMyConversations(MyConversationsKind.ISSUES) }
            )
        }
        GithubSegmentedItem(index = 4, count = count) {
            GithubPreferenceRow(
                icon = Icons.AutoMirrored.Filled.CallSplit,
                title = stringResource(R.string.github_my_pull_requests),
                value = if (material) "" else stringResource(R.string.github_open),
                iconContainerColor = scheme.tertiaryContainer,
                iconTint = scheme.onTertiaryContainer,
                onClick = { onOpenMyConversations(MyConversationsKind.PULL_REQUESTS) }
            )
        }
        GithubSegmentedItem(index = 5, count = count) {
            GithubPreferenceRow(
                icon = Icons.Default.Forum,
                title = stringResource(R.string.github_discussions),
                value = if (material) "" else stringResource(R.string.github_open_on_github),
                iconContainerColor = scheme.secondaryContainer,
                iconTint = scheme.onSecondaryContainer,
                onClick = { onOpenExternal(GithubWebUrls.discussions()) }
            )
        }
        GithubSegmentedItem(index = 6, count = count) {
            GithubPreferenceRow(
                icon = Icons.Default.Dashboard,
                title = stringResource(R.string.github_projects),
                value = if (material) "" else stringResource(R.string.github_open_on_github),
                iconContainerColor = scheme.surfaceContainerHigh,
                iconTint = scheme.onSurfaceVariant,
                onClick = { onOpenExternal(GithubWebUrls.userProjects(account.login)) }
            )
        }
    }
}

@Composable
private fun FavoritesSection(
    state: StarredUiState,
    onOpenStarred: () -> Unit,
    onOpenRepository: (GithubRepository) -> Unit
) {
    GithubSectionHeader(
        title = stringResource(R.string.github_home_favorites),
        icon = Icons.Default.Bookmarks,
        iconContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
        iconTint = MaterialTheme.colorScheme.onTertiaryContainer,
        compact = true
    )
    val labeled = state.repositories.filter { it.labels.isNotEmpty() }
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    when {
        state.isLoading && labeled.isEmpty() ->
            GithubSkeletonList(row = GithubSkeletonRow.LIST, rowCount = 4)

        labeled.isEmpty() -> GithubMessageState(
            title = stringResource(R.string.github_home_favorites_empty),
            actionLabel = stringResource(R.string.github_home_favorites_empty_action),
            onAction = onOpenStarred
        )

        else -> {
            val descriptionFallback = stringResource(R.string.github_no_description)
            val languageFallback = stringResource(R.string.github_unknown_language)
            val updatedFallback = stringResource(R.string.github_updated_recently)
            state.labels.forEach { label ->
                val items = labeled.filter { item -> item.labels.any { it.id == label.id } }
                if (items.isNotEmpty()) {
                    if (material) {
                        Surface(
                            shape = GithubExpressiveShapes.pill,
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.padding(top = 12.dp, bottom = 6.dp)
                        ) {
                            Text(
                                text = label.name,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Column {
                            items.forEach { item ->
                                GithubRepositoryRow(
                                    repository = item.repository,
                                    descriptionFallback = descriptionFallback,
                                    languageFallback = languageFallback,
                                    updatedFallback = updatedFallback,
                                    onClick = { onOpenRepository(item.repository) }
                                )
                            }
                        }
                    } else {
                        Text(
                            text = label.name,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                        )
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = GithubExpressiveShapes.container,
                            color = MaterialTheme.colorScheme.surfaceContainerLow
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 8.dp)) {
                                items.forEach { item ->
                                    GithubRepositoryRow(
                                        repository = item.repository,
                                        descriptionFallback = descriptionFallback,
                                        languageFallback = languageFallback,
                                        updatedFallback = updatedFallback,
                                        onClick = { onOpenRepository(item.repository) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HomeSignedOutHero(onSignIn: () -> Unit, modifier: Modifier = Modifier) {
    if (LocalDesignStyle.current == DesignStyle.MATERIAL) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.prominent,
            color = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            border = githubCardBorder(highlighted = true)
        ) {
            Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.22f), GithubExpressiveShapes.emptyBadge),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .background(MaterialTheme.colorScheme.primary, GithubExpressiveShapes.emptyBadge),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                Text(
                    stringResource(R.string.github_home_welcome_title),
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    stringResource(R.string.github_home_welcome_body),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(
                        Icons.Default.Folder to R.string.github_home_welcome_feature_repositories,
                        Icons.AutoMirrored.Filled.CallSplit to R.string.github_home_welcome_feature_issues,
                        Icons.Default.Public to R.string.github_home_welcome_feature_organizations,
                        Icons.Default.Star to R.string.github_home_welcome_feature_starred
                    ).forEach { (icon, labelRes) ->
                        Row(
                            modifier = Modifier
                                .clip(GithubExpressiveShapes.pill)
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.35f))
                                .padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(stringResource(labelRes), style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
                Button(
                    onClick = onSignIn,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp).heightIn(min = 56.dp)
                ) {
                    Icon(Icons.Default.Person, contentDescription = null)
                    Text(
                        stringResource(R.string.github_sign_in),
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
        return
    }
    Column(modifier = modifier.fillMaxWidth().padding(top = 16.dp)) {
        Text(
            text = stringResource(R.string.github_home_welcome_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.github_home_welcome_body),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp)
        )
        Spacer(Modifier.height(20.dp))
        listOf(
            Icons.Default.Folder to R.string.github_home_welcome_feature_repositories,
            Icons.AutoMirrored.Filled.CallSplit to R.string.github_home_welcome_feature_issues,
            Icons.Default.Public to R.string.github_home_welcome_feature_organizations,
            Icons.Default.Star to R.string.github_home_welcome_feature_starred
        ).forEach { (icon, labelRes) ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = stringResource(labelRes),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(start = 12.dp)
                )
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onSignIn,
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
            shape = GithubExpressiveShapes.control
        ) {
            Icon(Icons.Default.Person, contentDescription = null)
            Text(
                text = stringResource(R.string.github_sign_in),
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
private fun ContributionsSection(
    state: HomeContributionsState?,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
    Column(modifier = modifier) {
        GithubSectionHeader(
            title = stringResource(R.string.github_profile_contributions_title),
            icon = Icons.Default.GridOn,
            iconContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            iconTint = MaterialTheme.colorScheme.onSecondaryContainer,
            compact = true
        )
        Surface(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            shape = GithubExpressiveShapes.container,
            color = githubCardColor(),
            border = githubCardBorder()
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                when {
                    state == null || state.isLoading -> Box(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (material) {
                            ContainedLoadingIndicator()
                        } else {
                            CircularProgressIndicator(modifier = Modifier.size(22.dp))
                        }
                    }
                    state.hasError -> GithubMessageState(
                        title = stringResource(R.string.github_profile_calendar_error),
                        actionLabel = stringResource(R.string.github_retry),
                        onAction = onRetry
                    )
                    state.calendar != null -> GithubContributionHeatmap(
                        calendar = state.calendar
                    )
                    else -> Unit
                }
            }
        }
    }
}
