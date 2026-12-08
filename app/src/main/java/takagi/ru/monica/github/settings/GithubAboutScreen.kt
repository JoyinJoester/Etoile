package takagi.ru.monica.github.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import takagi.ru.monica.BuildConfig
import takagi.ru.monica.R
import takagi.ru.monica.github.component.*
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.GithubMetaTag
import takagi.ru.monica.github.design.GithubTonalPillBadge
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubFocalCardColor
import takagi.ru.monica.ui.components.MarkdownPreviewText

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GithubAboutScreen(onBack: () -> Unit, onOpenDocument: (String) -> Unit, onOpenExternal: (String) -> Unit) {
    val scheme = MaterialTheme.colorScheme
    GithubDetailScaffold(
        title = stringResource(R.string.github_about),
        onBack = onBack,
        backContentDescription = stringResource(R.string.github_back),
        showGithubServiceStatus = false
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = GithubExpressiveShapes.prominent,
                color = githubFocalCardColor(),
                contentColor = scheme.onSurface
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .background(scheme.primaryContainer, GithubExpressiveShapes.heroBadge),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = scheme.onPrimaryContainer,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    stringResource(R.string.app_name),
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                GithubTonalPillBadge(
                                    text = BuildConfig.VERSION_NAME,
                                    containerColor = scheme.secondaryContainer,
                                    contentColor = scheme.onSecondaryContainer
                                )
                            }
                            SelectionContainer {
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        stringResource(R.string.github_about_version, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = scheme.onSurfaceVariant
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        GithubMetaTag(text = BuildConfig.APPLICATION_ID)
                                        GithubMetaTag(text = stringResource(R.string.github_about_build, BuildConfig.GIT_SHA))
                                    }
                                }
                            }
                        }
                    }
                    Text(
                        stringResource(R.string.github_about_unofficial),
                        style = MaterialTheme.typography.bodyMedium,
                        color = scheme.onSurfaceVariant
                    )
                }
            }
            GithubSectionHeader(
                title = stringResource(R.string.github_about),
                compact = true
            )
            GithubSegmentedGroup {
                GithubSegmentedRow(
                    index = 0,
                    count = 5,
                    icon = Icons.Default.PrivacyTip,
                    title = stringResource(R.string.github_privacy),
                    supportingText = stringResource(R.string.github_legal_offline),
                    onClick = { onOpenDocument("privacy") }
                )
                GithubSegmentedRow(
                    index = 1,
                    count = 5,
                    icon = Icons.Default.Description,
                    title = stringResource(R.string.github_license),
                    supportingText = "GNU GPL v3",
                    onClick = { onOpenDocument("license") }
                )
                GithubSegmentedRow(
                    index = 2,
                    count = 5,
                    icon = Icons.Default.Description,
                    title = stringResource(R.string.github_third_party_notices),
                    supportingText = stringResource(R.string.github_legal_offline),
                    onClick = { onOpenDocument("notices") }
                )
                GithubSegmentedRow(
                    index = 3,
                    count = 5,
                    icon = Icons.Default.Code,
                    title = stringResource(R.string.github_source_code),
                    supportingText = "JoyinJoester/Etoile",
                    onClick = { onOpenExternal("https://github.com/JoyinJoester/Etoile") }
                )
                GithubSegmentedRow(
                    index = 4,
                    count = 5,
                    icon = Icons.Default.Feedback,
                    title = stringResource(R.string.github_feedback),
                    supportingText = stringResource(R.string.github_feedback_privacy),
                    onClick = { onOpenExternal("https://github.com/JoyinJoester/Etoile/issues") }
                )
            }
        }
    }
}

@Composable
fun GithubLegalScreen(document: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val chinese = LocalConfiguration.current.locales[0]?.language == "zh"
    val path = when (document) {
        "license" -> "legal/LICENSE.txt"
        "notices" -> "legal/THIRD_PARTY_NOTICES.md"
        else -> if (chinese) "legal/privacy-zh.md" else "legal/privacy-en.md"
    }
    val title = when (document) {
        "license" -> R.string.github_license
        "notices" -> R.string.github_third_party_notices
        else -> R.string.github_privacy
    }
    var attempt by remember(path) { mutableIntStateOf(0) }
    val content by key(path) {
        produceState<Result<String>?>(null, attempt) {
            value = withContext(Dispatchers.IO) {
                runCatching { context.assets.open(path).bufferedReader().use { it.readText() } }
            }
        }
    }
    val scroll = key(path) { rememberScrollState() }
    GithubDetailScaffold(
        title = stringResource(title),
        onBack = onBack,
        backContentDescription = stringResource(R.string.github_back),
        showGithubServiceStatus = false
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(scroll).padding(16.dp)) {
            val result = content
            when {
                result == null -> LinearProgressIndicator(Modifier.fillMaxWidth())
                result.isFailure -> GithubMessageState(
                    stringResource(R.string.github_legal_load_failed),
                    actionLabel = stringResource(R.string.github_retry),
                    onAction = { attempt++ }
                )
                document == "license" -> Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = GithubExpressiveShapes.container,
                    color = githubCardColor()
                ) {
                    SelectionContainer {
                        Text(
                            result.getOrThrow(),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }
                else -> Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = GithubExpressiveShapes.container,
                    color = githubCardColor()
                ) {
                    MarkdownPreviewText(
                        result.getOrThrow(),
                        documentBaseUrl = "https://github.com/JoyinJoester/Etoile/blob/main/THIRD_PARTY_NOTICES.md",
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
        }
    }
}
