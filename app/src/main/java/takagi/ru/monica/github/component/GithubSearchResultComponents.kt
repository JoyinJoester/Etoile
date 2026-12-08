package takagi.ru.monica.github.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CallSplit
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import takagi.ru.monica.R
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.GithubIconShapeContainer
import takagi.ru.monica.github.design.GithubMetaTag
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.domain.GithubIssueSearchResult
import takagi.ru.monica.github.domain.GithubIssueSearchType
import takagi.ru.monica.github.domain.GithubIssueState

@Composable
fun GithubIssueSearchResultRow(
    result: GithubIssueSearchResult,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = if (result.state == GithubIssueState.OPEN) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.tertiary
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .githubCollectionSurface()
            .clickable(role = Role.Button, onClick = onClick)
            .githubCollectionPadding()
    ) {
        Row(verticalAlignment = Alignment.Top) {
            val statusIcon = when (result.type) {
                GithubIssueSearchType.PULL_REQUEST -> Icons.AutoMirrored.Filled.CallSplit
                GithubIssueSearchType.ISSUE -> if (result.state == GithubIssueState.OPEN) {
                    Icons.Default.RadioButtonChecked
                } else {
                    Icons.Default.CheckCircle
                }
            }
            if (LocalDesignStyle.current == DesignStyle.MATERIAL) {
                GithubIconShapeContainer(
                    icon = statusIcon,
                    containerColor = accent.copy(alpha = 0.16f),
                    contentColor = accent,
                    size = 40.dp,
                    iconSize = 19.dp
                )
            } else {
                Icon(
                    imageVector = statusIcon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.padding(top = 2.dp).size(20.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    modifier = Modifier.padding(top = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(
                            R.string.github_search_conversation_location,
                            result.repositoryFullName,
                            result.number
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    SearchResultTypeBadge(result = result, accent = accent)
                }
                GithubUserMetadataLine(
                    prefix = stringResource(R.string.github_search_result_author_prefix),
                    login = result.author.login,
                    avatarUrl = result.author.avatarUrl,
                    suffix = stringResource(
                        R.string.github_search_result_updated_suffix,
                        githubRelativeTime(result.updatedAt)
                    ),
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
            if (result.comments > 0) {
                Row(
                    modifier = Modifier.padding(start = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.ChatBubbleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = result.comments.toString(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.padding(start = 8.dp).size(18.dp)
                )
            }
        }
        if (result.labels.isNotEmpty()) {
            GithubLabelRow(result.labels, modifier = Modifier.padding(start = 32.dp, top = 10.dp))
        }
        GithubCollectionDivider(
            modifier = Modifier.padding(top = 14.dp, start = 32.dp)
        )
    }
}

@Composable
private fun SearchResultTypeBadge(result: GithubIssueSearchResult, accent: Color) {
    val label = when {
        result.type == GithubIssueSearchType.ISSUE -> stringResource(R.string.github_issue_search_badge)
        result.isDraft -> stringResource(R.string.github_pr_draft)
        else -> stringResource(R.string.github_pr_search_badge)
    }
    GithubMetaTag(
        text = label,
        containerColor = accent.copy(alpha = 0.15f),
        contentColor = accent
    )
}
