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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CallSplit
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import takagi.ru.monica.R
import takagi.ru.monica.github.component.GithubAdaptiveGrid
import takagi.ru.monica.github.component.GithubCenteredProgress
import takagi.ru.monica.github.component.GithubContributionHeatmap
import takagi.ru.monica.github.component.GithubMessageState
import takagi.ru.monica.github.component.GithubRepositoryRow
import takagi.ru.monica.github.component.GithubSectionHeader
import takagi.ru.monica.github.component.GithubSegmentedGroup
import takagi.ru.monica.github.component.GithubSegmentedRow
import takagi.ru.monica.github.component.GithubSkeletonList
import takagi.ru.monica.github.component.GithubSkeletonRow
import takagi.ru.monica.github.component.githubFullSpanItem
import takagi.ru.monica.github.design.GithubAdaptiveLayout
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubFocalCardColor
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
    BoxWithConstraints(modifier) {
        val expanded = maxWidth >= GithubAdaptiveLayout.detailWorkspaceWidth * LocalDensity.current.fontScale.coerceAtLeast(1f)
        GithubAdaptiveGrid(
            modifier = Modifier.fillMaxSize(),
            minimumColumnWidth = 440.dp,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 28.dp)
        ) {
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
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
                item(key = "favorites") {
                    Column(Modifier.padding(top = if (expanded) 8.dp else 0.dp)) {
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
        compact = true
    )
    val count = 7
    GithubSegmentedGroup {
        GithubSegmentedRow(
            index = 0,
            count = count,
            icon = Icons.Default.Star,
            title = stringResource(R.string.github_starred),
            onClick = onOpenStarred
        )
        GithubSegmentedRow(
            index = 1,
            count = count,
            icon = Icons.Default.Folder,
            title = stringResource(R.string.github_repositories),
            trailingText = account.publicRepositories.toString(),
            onClick = onOpenRepositories
        )
        GithubSegmentedRow(
            index = 2,
            count = count,
            icon = Icons.Default.Public,
            title = stringResource(R.string.github_organizations),
            onClick = onOpenOrganizations
        )
        GithubSegmentedRow(
            index = 3,
            count = count,
            icon = Icons.Default.RadioButtonChecked,
            title = stringResource(R.string.github_my_issues),
            onClick = { onOpenMyConversations(MyConversationsKind.ISSUES) }
        )
        GithubSegmentedRow(
            index = 4,
            count = count,
            icon = Icons.AutoMirrored.Filled.CallSplit,
            title = stringResource(R.string.github_my_pull_requests),
            onClick = { onOpenMyConversations(MyConversationsKind.PULL_REQUESTS) }
        )
        GithubSegmentedRow(
            index = 5,
            count = count,
            icon = Icons.Default.Forum,
            title = stringResource(R.string.github_discussions),
            onClick = { onOpenExternal(GithubWebUrls.discussions()) }
        )
        GithubSegmentedRow(
            index = 6,
            count = count,
            icon = Icons.Default.Dashboard,
            title = stringResource(R.string.github_projects),
            onClick = { onOpenExternal(GithubWebUrls.userProjects(account.login)) }
        )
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
        action = stringResource(R.string.github_manage),
        onAction = onOpenStarred,
        compact = true
    )
    val labeled = state.repositories.filter { it.labels.isNotEmpty() }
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
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HomeSignedOutHero(onSignIn: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = GithubExpressiveShapes.prominent,
        color = githubFocalCardColor(),
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, GithubExpressiveShapes.emptyBadge),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Star,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                stringResource(R.string.github_home_welcome_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                stringResource(R.string.github_home_welcome_body),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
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
                    Surface(
                        shape = GithubExpressiveShapes.pill,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(stringResource(labelRes), style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
            Button(
                onClick = onSignIn,
                shapes = ButtonDefaults.shapes(),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp).heightIn(min = 52.dp)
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
}

@Composable
private fun ContributionsSection(
    state: HomeContributionsState?,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        GithubSectionHeader(
            title = stringResource(R.string.github_profile_contributions_title),
            compact = true
        )
        Surface(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            shape = GithubExpressiveShapes.container,
            color = githubCardColor()
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                when {
                    state == null || state.isLoading -> Box(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        ContainedLoadingIndicator()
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
