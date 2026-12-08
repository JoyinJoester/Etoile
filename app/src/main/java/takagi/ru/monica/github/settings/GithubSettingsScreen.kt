@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package takagi.ru.monica.github.settings

import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import takagi.ru.monica.github.component.GithubSegmentedGroup
import takagi.ru.monica.github.component.GithubSegmentedItem
import androidx.compose.foundation.border
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Style
import takagi.ru.monica.github.design.githubCardBorder
import takagi.ru.monica.github.design.githubCardColor
import takagi.ru.monica.github.design.githubHighlightedCardColor
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import takagi.ru.monica.R
import takagi.ru.monica.data.AppSettings
import takagi.ru.monica.data.ColorScheme
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.data.Language
import takagi.ru.monica.data.ThemeMode
import takagi.ru.monica.utils.DisplayDensity
import takagi.ru.monica.github.component.GithubPreferenceGroup
import takagi.ru.monica.github.component.GithubPreferenceGroupDivider
import takagi.ru.monica.github.component.GithubPreferenceRow
import takagi.ru.monica.github.component.GithubDetailScaffold
import takagi.ru.monica.github.component.GithubSectionHeader
import takagi.ru.monica.github.design.GithubAdaptiveLayout
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.LocalDesignStyle
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun GithubSettingsScreen(
    settings: AppSettings,
    onBack: () -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenLanguage: () -> Unit,
    onOpenDisplayScale: () -> Unit = {},
    modifier: Modifier = Modifier,
    onOpenAbout: () -> Unit = {}
) {
    SettingsPage(
        title = stringResource(R.string.github_settings),
        subtitle = stringResource(R.string.github_settings_subtitle),
        onBack = onBack,
        modifier = modifier
    ) {
        Spacer(Modifier.height(12.dp))
        if (LocalDesignStyle.current == DesignStyle.MATERIAL) {
            val scheme = MaterialTheme.colorScheme
            GithubSegmentedGroup {
                GithubSegmentedItem(index = 0, count = 4) {
                    GithubPreferenceRow(
                        icon = Icons.Default.Palette,
                        title = stringResource(R.string.github_appearance),
                        value = listOf(
                            designStyleLabel(settings.designStyle),
                            themeLabel(settings.themeMode),
                            paletteLabel(settings.colorScheme)
                        ).joinToString(" · "),
                        iconContainerColor = scheme.primaryContainer,
                        iconTint = scheme.onPrimaryContainer,
                        onClick = onOpenAppearance
                    )
                }
                GithubSegmentedItem(index = 1, count = 4) {
                    GithubPreferenceRow(
                        icon = Icons.Default.Language,
                        title = stringResource(R.string.github_language),
                        value = languageLabel(settings.language),
                        iconContainerColor = scheme.secondaryContainer,
                        iconTint = scheme.onSecondaryContainer,
                        onClick = onOpenLanguage
                    )
                }
                GithubSegmentedItem(index = 2, count = 4) {
                    GithubPreferenceRow(
                        icon = Icons.Default.Tune,
                        title = stringResource(R.string.github_display_scale),
                        value = stringResource(R.string.github_display_scale_value, settings.displayScale),
                        iconContainerColor = scheme.tertiaryContainer,
                        iconTint = scheme.onTertiaryContainer,
                        onClick = onOpenDisplayScale
                    )
                }
                GithubSegmentedItem(index = 3, count = 4) {
                    GithubPreferenceRow(
                        icon = Icons.Default.Info,
                        title = stringResource(R.string.github_about),
                        value = stringResource(R.string.github_about_summary),
                        iconContainerColor = scheme.surfaceContainerHigh,
                        iconTint = scheme.onSurfaceVariant,
                        onClick = onOpenAbout
                    )
                }
            }
        } else {
            SettingsDestinationRow(
                title = stringResource(R.string.github_appearance),
                summary = listOfNotNull(
                    designStyleLabel(settings.designStyle),
                    themeLabel(settings.themeMode),
                    paletteLabel(settings.colorScheme).takeUnless { settings.designStyle == DesignStyle.NOTHING }
                ).joinToString(" · "),
                icon = Icons.Default.Palette,
                onClick = onOpenAppearance
            )
            Spacer(Modifier.height(12.dp))
            SettingsDestinationRow(
                title = stringResource(R.string.github_language),
                summary = languageLabel(settings.language),
                icon = Icons.Default.Language,
                onClick = onOpenLanguage
            )
            Spacer(Modifier.height(12.dp))
            SettingsDestinationRow(
                title = stringResource(R.string.github_display_scale),
                summary = stringResource(R.string.github_display_scale_value, settings.displayScale),
                icon = Icons.Default.Tune,
                onClick = onOpenDisplayScale
            )
            Spacer(Modifier.height(12.dp))
            SettingsDestinationRow(
                title = stringResource(R.string.github_about),
                summary = stringResource(R.string.github_about_summary),
                icon = Icons.Default.Info,
                onClick = onOpenAbout
            )
        }
    }
}

@Composable
fun GithubDisplayScaleScreen(
    settings: AppSettings,
    onBack: () -> Unit,
    onScaleSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var scale by remember(settings.displayScale) { mutableFloatStateOf(settings.displayScale.toFloat()) }
    SettingsPage(
        title = stringResource(R.string.github_display_scale),
        subtitle = stringResource(R.string.github_display_scale_subtitle),
        onBack = onBack,
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            shape = GithubExpressiveShapes.prominent,
            color = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            border = githubCardBorder(highlighted = true)
        ) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(R.string.github_display_scale_value, scale.toInt()),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = stringResource(R.string.github_display_scale_description),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth().padding(top = 14.dp),
            shape = GithubExpressiveShapes.container,
            color = githubCardColor(),
            border = githubCardBorder()
        ) {
            Column(Modifier.padding(horizontal = 18.dp, vertical = 14.dp)) {
                Slider(
                    value = scale,
                    onValueChange = { scale = it },
                    onValueChangeFinished = {
                        onScaleSelected(scale.toInt().coerceIn(DisplayDensity.MIN_SCALE, DisplayDensity.MAX_SCALE))
                    },
                    valueRange = DisplayDensity.MIN_SCALE.toFloat()..DisplayDensity.MAX_SCALE.toFloat(),
                    steps = ((DisplayDensity.MAX_SCALE - DisplayDensity.MIN_SCALE) / DisplayDensity.STEP) - 1
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(stringResource(R.string.github_display_scale_small), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(stringResource(R.string.github_display_scale_large), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun GithubAppearanceScreen(
    settings: AppSettings,
    onBack: () -> Unit,
    onThemeSelected: (ThemeMode) -> Unit,
    onPaletteSelected: (ColorScheme) -> Unit,
    onDesignStyleSelected: (DesignStyle) -> Unit,
    modifier: Modifier = Modifier
) {
    val miuixStyled = settings.designStyle == DesignStyle.MIUIX
    SettingsPage(
        title = stringResource(R.string.github_appearance),
        subtitle = stringResource(R.string.github_appearance_subtitle),
        onBack = onBack,
        modifier = modifier
    ) {
        val material = settings.designStyle == DesignStyle.MATERIAL
        if (material) {
            ExpressiveStylePreview()
        }
        GithubSectionHeader(
            title = stringResource(R.string.github_design_style),
            icon = Icons.Default.Style,
            iconContainerColor = MaterialTheme.colorScheme.primaryContainer,
            iconTint = MaterialTheme.colorScheme.onPrimaryContainer
        )
        val styles = listOf(DesignStyle.MATERIAL, DesignStyle.NOTHING, DesignStyle.MIUIX)
        if (material) {
            GithubSegmentedGroup(Modifier.selectableGroup()) {
                styles.forEachIndexed { index, style ->
                    val isSelected = settings.designStyle == style
                    GithubSegmentedItem(index = index, count = styles.size, highlighted = isSelected) {
                        ChoiceRow(false, designStyleLabel(style), isSelected) {
                            onDesignStyleSelected(style)
                        }
                    }
                }
            }
        } else {
            SettingsGroup(miuixStyled) {
                styles.forEach { style ->
                    ChoiceRow(miuixStyled, designStyleLabel(style), settings.designStyle == style) {
                        onDesignStyleSelected(style)
                    }
                }
            }
        }
        GithubSectionHeader(
            title = stringResource(R.string.github_theme),
            icon = Icons.Default.DarkMode,
            iconContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            iconTint = MaterialTheme.colorScheme.onSecondaryContainer
        )
        val themes = ThemeMode.entries
        if (material) {
            GithubSegmentedGroup(Modifier.selectableGroup()) {
                themes.forEachIndexed { index, theme ->
                    val isSelected = settings.themeMode == theme
                    GithubSegmentedItem(index = index, count = themes.size, highlighted = isSelected) {
                        ChoiceRow(false, themeLabel(theme), isSelected) {
                            onThemeSelected(theme)
                        }
                    }
                }
            }
        } else {
            SettingsGroup(miuixStyled) {
                themes.forEach { theme ->
                    ChoiceRow(miuixStyled, themeLabel(theme), settings.themeMode == theme) {
                        onThemeSelected(theme)
                    }
                }
            }
        }
        // Nothing keeps its monochrome palette; the other styles allow color choices.
        if (settings.designStyle != DesignStyle.NOTHING) {
            GithubSectionHeader(
                title = stringResource(R.string.github_palette),
                icon = Icons.Default.Palette,
                iconContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                iconTint = MaterialTheme.colorScheme.onTertiaryContainer
            )
            SettingsGroup(miuixStyled) {
                PaletteRow(settings.colorScheme, onPaletteSelected)
            }
        }
    }
}

@Composable
fun GithubLanguageScreen(
    settings: AppSettings,
    onBack: () -> Unit,
    onLanguageSelected: (Language) -> Unit,
    modifier: Modifier = Modifier
) {
    val miuixStyled = settings.designStyle == DesignStyle.MIUIX
    SettingsPage(
        title = stringResource(R.string.github_language),
        onBack = onBack,
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.github_language_description),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 16.dp, bottom = 20.dp)
        )
        val languages = Language.entries
        if (settings.designStyle == DesignStyle.MATERIAL) {
            GithubSegmentedGroup(Modifier.selectableGroup()) {
                languages.forEachIndexed { index, language ->
                    val isSelected = settings.language == language
                    GithubSegmentedItem(index = index, count = languages.size, highlighted = isSelected) {
                        ChoiceRow(false, languageLabel(language), isSelected) {
                            onLanguageSelected(language)
                        }
                    }
                }
            }
        } else {
            SettingsGroup(miuixStyled) {
                languages.forEach { language ->
                    ChoiceRow(miuixStyled, languageLabel(language), settings.language == language) {
                        onLanguageSelected(language)
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsPage(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    GithubDetailScaffold(
        title = title,
        subtitle = subtitle,
        backContentDescription = stringResource(R.string.github_back),
        onBack = onBack,
        contentMaxWidth = GithubAdaptiveLayout.formMaxWidth,
        modifier = modifier
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding)
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 28.dp),
            content = content
        )
    }
}

@Composable
private fun SettingsDestinationRow(
    title: String,
    summary: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    if (LocalDesignStyle.current == DesignStyle.MIUIX) {
        Card(cornerRadius = 16.dp) {
            BasicComponent(
                title = title,
                summary = summary,
                onClick = onClick,
                endActions = { Icon(Icons.Default.ChevronRight, contentDescription = null) }
            )
        }
    } else {
        Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.container,
            color = if (LocalDesignStyle.current == DesignStyle.NOTHING) Color.Transparent
                else MaterialTheme.colorScheme.surfaceContainerLow
        ) {
            Row(
                modifier = Modifier.heightIn(min = 80.dp).padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun ExpressiveStylePreview() {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        shape = GithubExpressiveShapes.prominent,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        border = githubCardBorder(highlighted = true)
    ) {
        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(
                stringResource(R.string.github_design_material),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                stringResource(R.string.github_appearance_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.86f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                listOf(
                    MaterialTheme.colorScheme.primary to GithubExpressiveShapes.heroBadge,
                    MaterialTheme.colorScheme.secondary to GithubExpressiveShapes.cloverBadge,
                    MaterialTheme.colorScheme.tertiary to GithubExpressiveShapes.emptyBadge
                ).forEach { (tint, shape) ->
                    Box(
                        modifier = Modifier.size(48.dp).background(tint.copy(alpha = 0.22f), shape),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(Modifier.size(36.dp).background(tint, shape))
                    }
                }
            }
        }
    }
}

// Nothing uses spacing; the other styles retain their native containers.
@Composable
private fun SettingsGroup(miuixStyled: Boolean, content: @Composable () -> Unit) {
    if (LocalDesignStyle.current == DesignStyle.NOTHING) {
        Column(Modifier.fillMaxWidth().selectableGroup()) { content() }
    } else if (miuixStyled) {
        Card(cornerRadius = 16.dp) {
            Column(Modifier.selectableGroup()) { content() }
        }
    } else {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = GithubExpressiveShapes.container,
            color = githubCardColor(),
            border = githubCardBorder()
        ) {
            Column(Modifier.selectableGroup()) { content() }
        }
    }
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun ChoiceRow(miuixStyled: Boolean, label: String, selected: Boolean, onClick: () -> Unit) {
    if (miuixStyled) {
        BasicComponent(
            modifier = Modifier.semantics { this.selected = selected; role = Role.RadioButton },
            title = label,
            onClick = onClick,
            endActions = {
                if (selected) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = MiuixTheme.colorScheme.primary
                    )
                }
            }
        )
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp)
                .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            if (LocalDesignStyle.current == DesignStyle.MATERIAL) {
                RadioButton(selected = selected, onClick = null)
            } else if (selected) {
                Icon(Icons.Default.Check, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun PaletteRow(selected: ColorScheme, onSelected: (ColorScheme) -> Unit) {
    val palettes = listOf(
        ColorScheme.DEFAULT to MaterialTheme.colorScheme.primary,
        ColorScheme.OCEAN_BLUE to Color(0xFF1976D2),
        ColorScheme.SUNSET_ORANGE to Color(0xFFF06B3D),
        ColorScheme.FOREST_GREEN to Color(0xFF388E3C),
        ColorScheme.TECH_PURPLE to Color(0xFF7655C9),
        ColorScheme.MIUI_BLUE to Color(0xFF3482FF),
        ColorScheme.NOTHING to Color(0xFFD71921)
    )
    if (LocalDesignStyle.current == DesignStyle.MATERIAL) {
        BoxWithConstraints(Modifier.fillMaxWidth().padding(8.dp).selectableGroup()) {
            val columns = if (maxWidth / LocalDensity.current.fontScale.coerceAtLeast(1f) >= 340.dp) 2 else 1
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                palettes.chunked(columns).forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        row.forEach { (palette, color) ->
                            val isSelected = selected == palette
                            val cardShape = RoundedCornerShape(18.dp)
                            val cardBorder = githubCardBorder(highlighted = isSelected)
                            Row(
                                modifier = Modifier.weight(1f).fillMaxHeight().heightIn(min = 68.dp)
                                    .clip(cardShape)
                                    .background(if (isSelected) githubHighlightedCardColor() else MaterialTheme.colorScheme.surfaceContainerLow)
                                    .then(if (cardBorder != null) Modifier.border(cardBorder, cardShape) else Modifier)
                                    .selectable(selected = isSelected, role = Role.RadioButton) { onSelected(palette) }
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(
                                            color.copy(alpha = if (isSelected) 0.25f else 0.14f),
                                            if (isSelected) GithubExpressiveShapes.heroBadge else CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .background(color, if (isSelected) GithubExpressiveShapes.heroBadge else CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isSelected) {
                                            Icon(
                                                Icons.Default.Check,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        }
                                    }
                                }
                                Text(
                                    paletteLabel(palette),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
            }
        }
        return
    }
    Column(Modifier.fillMaxWidth().selectableGroup()) {
        palettes.forEach { (palette, color) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .selectable(selected = selected == palette, role = Role.RadioButton) { onSelected(palette) }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(modifier = Modifier.size(24.dp), shape = GithubExpressiveShapes.control, color = color) {}
                Text(paletteLabel(palette), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                if (selected == palette) Icon(Icons.Default.Check, contentDescription = null)
            }
        }
    }
}

@Composable
private fun paletteLabel(palette: ColorScheme): String = stringResource(when (palette) {
    ColorScheme.DEFAULT -> R.string.github_palette_default
    ColorScheme.OCEAN_BLUE -> R.string.github_palette_ocean
    ColorScheme.SUNSET_ORANGE -> R.string.github_palette_sunset
    ColorScheme.FOREST_GREEN -> R.string.github_palette_forest
    ColorScheme.TECH_PURPLE -> R.string.github_palette_purple
    ColorScheme.MIUI_BLUE -> R.string.github_palette_miui
    else -> R.string.github_design_nothing
})

@Composable
private fun designStyleLabel(style: DesignStyle): String = stringResource(when (style) {
    DesignStyle.NOTHING -> R.string.github_design_nothing
    DesignStyle.MATERIAL -> R.string.github_design_material
    DesignStyle.MIUIX -> R.string.github_design_miunix
})

@Composable
private fun themeLabel(theme: ThemeMode): String = stringResource(when (theme) {
    ThemeMode.SYSTEM -> R.string.github_system
    ThemeMode.LIGHT -> R.string.github_light
    ThemeMode.DARK -> R.string.github_dark
})

@Composable
private fun languageLabel(language: Language): String = when (language) {
    Language.SYSTEM -> stringResource(R.string.language_system)
    Language.CHINESE -> "中文"
    Language.ENGLISH -> "English"
    Language.JAPANESE -> "日本語"
    Language.RUSSIAN -> "Русский"
    Language.VIETNAMESE -> "Tiếng Việt"
}
