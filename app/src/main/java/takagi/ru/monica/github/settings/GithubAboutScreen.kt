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
import androidx.compose.material.icons.filled.Info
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
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.component.*
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.GithubMetaTag
import takagi.ru.monica.github.design.GithubTonalPillBadge
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.ui.components.MarkdownPreviewText

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GithubAboutScreen(onBack: () -> Unit, onOpenDocument: (String) -> Unit, onOpenExternal: (String) -> Unit) {
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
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
            if (material) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = GithubExpressiveShapes.prominent,
                    color = scheme.primaryContainer,
                    contentColor = scheme.onPrimaryContainer,
                    border = githubCardBorder(highlighted = true)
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
                                    .size(70.dp)
                                    .background(scheme.primary.copy(alpha = 0.22f), GithubExpressiveShapes.heroBadge),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .background(scheme.primary, GithubExpressiveShapes.heroBadge),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Star,
                                        contentDescription = null,
                                        tint = scheme.onPrimary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        stringResource(R.string.app_name),
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    GithubTonalPillBadge(
                                        text = BuildConfig.VERSION_NAME,
                                        containerColor = scheme.primary,
                                        contentColor = scheme.onPrimary
                                    )
                                }
                                SelectionContainer {
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            stringResource(R.string.github_about_version, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = scheme.onPrimaryContainer.copy(alpha = 0.85f)
                                        )
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            GithubMetaTag(
                                                text = BuildConfig.APPLICATION_ID,
                                                containerColor = scheme.surface.copy(alpha = 0.42f),
                                                contentColor = scheme.onPrimaryContainer
                                            )
                                            GithubMetaTag(
                                                text = stringResource(R.string.github_about_build, BuildConfig.GIT_SHA),
                                                containerColor = scheme.surface.copy(alpha = 0.42f),
                                                contentColor = scheme.onPrimaryContainer
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        Text(
                            stringResource(R.string.github_about_unofficial),
                            style = MaterialTheme.typography.bodyMedium,
                            color = scheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                    }
                }
                GithubSectionHeader(
                    title = stringResource(R.string.github_about),
                    icon = Icons.Default.Info,
                    iconContainerColor = scheme.secondaryContainer,
                    iconTint = scheme.onSecondaryContainer,
                    compact = true
                )
                GithubSegmentedGroup {
                    GithubSegmentedItem(index = 0, count = 5) {
                        GithubPreferenceRow(
                            Icons.Default.PrivacyTip,
                            stringResource(R.string.github_privacy),
                            stringResource(R.string.github_legal_offline),
                            iconContainerColor = scheme.primaryContainer,
                            iconTint = scheme.onPrimaryContainer,
                            onClick = { onOpenDocument("privacy") }
                        )
                    }
                    GithubSegmentedItem(index = 1, count = 5) {
                        GithubPreferenceRow(
                            Icons.Default.Description,
                            stringResource(R.string.github_license),
                            "GNU GPL v3",
                            iconContainerColor = scheme.secondaryContainer,
                            iconTint = scheme.onSecondaryContainer,
                            onClick = { onOpenDocument("license") }
                        )
                    }
                    GithubSegmentedItem(index = 2, count = 5) {
                        GithubPreferenceRow(
                            Icons.Default.Description,
                            stringResource(R.string.github_third_party_notices),
                            stringResource(R.string.github_legal_offline),
                            iconContainerColor = scheme.tertiaryContainer,
                            iconTint = scheme.onTertiaryContainer,
                            onClick = { onOpenDocument("notices") }
                        )
                    }
                    GithubSegmentedItem(index = 3, count = 5) {
                        GithubPreferenceRow(
                            Icons.Default.Code,
                            stringResource(R.string.github_source_code),
                            "JoyinJoester/Etoile",
                            iconContainerColor = scheme.primaryContainer,
                            iconTint = scheme.onPrimaryContainer,
                            onClick = { onOpenExternal("https://github.com/JoyinJoester/Etoile") }
                        )
                    }
                    GithubSegmentedItem(index = 4, count = 5) {
                        GithubPreferenceRow(
                            Icons.Default.Feedback,
                            stringResource(R.string.github_feedback),
                            stringResource(R.string.github_feedback_privacy),
                            iconContainerColor = scheme.surfaceContainerHigh,
                            iconTint = scheme.onSurfaceVariant,
                            onClick = { onOpenExternal("https://github.com/JoyinJoester/Etoile/issues") }
                        )
                    }
                }
            } else {
                Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineMedium)
                SelectionContainer {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            stringResource(R.string.github_about_version, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(BuildConfig.APPLICATION_ID, style = MaterialTheme.typography.bodySmall)
                        Text(stringResource(R.string.github_about_build, BuildConfig.GIT_SHA), style = MaterialTheme.typography.bodySmall)
                    }
                }
                Text(stringResource(R.string.github_about_unofficial), style = MaterialTheme.typography.bodyMedium)
                GithubPreferenceGroup {
                    GithubPreferenceRow(
                        Icons.Default.PrivacyTip, stringResource(R.string.github_privacy),
                        stringResource(R.string.github_legal_offline), onClick = { onOpenDocument("privacy") }
                    )
                    GithubPreferenceGroupDivider()
                    GithubPreferenceRow(
                        Icons.Default.Description, stringResource(R.string.github_license), "GNU GPL v3",
                        onClick = { onOpenDocument("license") }
                    )
                    GithubPreferenceGroupDivider()
                    GithubPreferenceRow(
                        Icons.Default.Description, stringResource(R.string.github_third_party_notices),
                        stringResource(R.string.github_legal_offline), onClick = { onOpenDocument("notices") }
                    )
                    GithubPreferenceGroupDivider()
                    GithubPreferenceRow(
                        Icons.Default.Code, stringResource(R.string.github_source_code), "JoyinJoester/Etoile",
                        onClick = { onOpenExternal("https://github.com/JoyinJoester/Etoile") }
                    )
                    GithubPreferenceGroupDivider()
                    GithubPreferenceRow(
                        Icons.Default.Feedback, stringResource(R.string.github_feedback),
                        stringResource(R.string.github_feedback_privacy), onClick = { onOpenExternal("https://github.com/JoyinJoester/Etoile/issues") }
                    )
                }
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
    val material = LocalDesignStyle.current == DesignStyle.MATERIAL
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
                    color = githubCardColor(),
                    border = githubCardBorder()
                ) {
                    SelectionContainer {
                        Text(
                            result.getOrThrow(),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(if (material) 18.dp else 0.dp)
                        )
                    }
                }
                else -> Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = GithubExpressiveShapes.container,
                    color = githubCardColor(),
                    border = githubCardBorder()
                ) {
                    MarkdownPreviewText(
                        result.getOrThrow(),
                        documentBaseUrl = "https://github.com/JoyinJoester/Etoile/blob/main/THIRD_PARTY_NOTICES.md",
                        modifier = Modifier.padding(if (material) 18.dp else 0.dp)
                    )
                }
            }
        }
    }
}
