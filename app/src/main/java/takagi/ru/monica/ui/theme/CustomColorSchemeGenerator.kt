package takagi.ru.monica.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.dynamiccolor.DynamicColor
import com.materialkolor.dynamiccolor.DynamicScheme
import com.materialkolor.dynamiccolor.MaterialDynamicColors
import com.materialkolor.dynamiccolor.Variant
import com.materialkolor.hct.Hct
import com.materialkolor.palettes.TonalPalette

private fun Long.toArgbInt(): Int = toInt()

private fun Int.toComposeColor(): Color = Color(toLong() and 0xFFFFFFFF)

private fun buildCompositeDynamicScheme(
    darkTheme: Boolean,
    primarySeed: Long,
    secondarySeed: Long,
    tertiarySeed: Long,
    neutralSeed: Long,
    neutralVariantSeed: Long
): DynamicScheme {
    val primaryHct = Hct.fromInt(primarySeed.toArgbInt())
    val secondaryHct = Hct.fromInt(secondarySeed.toArgbInt())
    val tertiaryHct = Hct.fromInt(tertiarySeed.toArgbInt())
    val neutralHct = Hct.fromInt(neutralSeed.toArgbInt())
    val neutralVariantHct = Hct.fromInt(neutralVariantSeed.toArgbInt())

    return DynamicScheme(
        sourceColorHct = primaryHct,
        variant = Variant.TONAL_SPOT,
        isDark = darkTheme,
        contrastLevel = 0.0,
        specVersion = ColorSpec.SpecVersion.SPEC_2025,
        primaryPalette = TonalPalette.fromHct(primaryHct),
        secondaryPalette = TonalPalette.fromHct(secondaryHct),
        tertiaryPalette = TonalPalette.fromHct(tertiaryHct),
        neutralPalette = TonalPalette.fromHct(neutralHct),
        neutralVariantPalette = TonalPalette.fromHct(neutralVariantHct)
    )
}

private fun DynamicColor.resolveToColor(scheme: DynamicScheme): Color =
    getArgb(scheme).toComposeColor()

fun generateCustomMaterialColorScheme(
    darkTheme: Boolean,
    primarySeed: Long,
    secondarySeed: Long,
    tertiarySeed: Long,
    neutralSeed: Long = primarySeed,
    neutralVariantSeed: Long = secondarySeed
): ColorScheme {
    val scheme = buildCompositeDynamicScheme(
        darkTheme = darkTheme,
        primarySeed = primarySeed,
        secondarySeed = secondarySeed,
        tertiarySeed = tertiarySeed,
        neutralSeed = neutralSeed,
        neutralVariantSeed = neutralVariantSeed
    )
    val roles = MaterialDynamicColors()

    return if (darkTheme) {
        darkColorScheme(
            primary = roles.primary.resolveToColor(scheme),
            onPrimary = roles.onPrimary.resolveToColor(scheme),
            primaryContainer = roles.primaryContainer.resolveToColor(scheme),
            onPrimaryContainer = roles.onPrimaryContainer.resolveToColor(scheme),
            inversePrimary = roles.inversePrimary.resolveToColor(scheme),
            secondary = roles.secondary.resolveToColor(scheme),
            onSecondary = roles.onSecondary.resolveToColor(scheme),
            secondaryContainer = roles.secondaryContainer.resolveToColor(scheme),
            onSecondaryContainer = roles.onSecondaryContainer.resolveToColor(scheme),
            tertiary = roles.tertiary.resolveToColor(scheme),
            onTertiary = roles.onTertiary.resolveToColor(scheme),
            tertiaryContainer = roles.tertiaryContainer.resolveToColor(scheme),
            onTertiaryContainer = roles.onTertiaryContainer.resolveToColor(scheme),
            background = roles.background.resolveToColor(scheme),
            onBackground = roles.onBackground.resolveToColor(scheme),
            surface = roles.surface.resolveToColor(scheme),
            onSurface = roles.onSurface.resolveToColor(scheme),
            surfaceVariant = roles.surfaceVariant.resolveToColor(scheme),
            onSurfaceVariant = roles.onSurfaceVariant.resolveToColor(scheme),
            surfaceTint = roles.surfaceTint.resolveToColor(scheme),
            inverseSurface = roles.inverseSurface.resolveToColor(scheme),
            inverseOnSurface = roles.inverseOnSurface.resolveToColor(scheme),
            error = roles.error.resolveToColor(scheme),
            onError = roles.onError.resolveToColor(scheme),
            errorContainer = roles.errorContainer.resolveToColor(scheme),
            onErrorContainer = roles.onErrorContainer.resolveToColor(scheme),
            outline = roles.outline.resolveToColor(scheme),
            outlineVariant = roles.outlineVariant.resolveToColor(scheme),
            scrim = roles.scrim.resolveToColor(scheme),
            surfaceBright = roles.surfaceBright.resolveToColor(scheme),
            surfaceContainer = roles.surfaceContainer.resolveToColor(scheme),
            surfaceContainerHigh = roles.surfaceContainerHigh.resolveToColor(scheme),
            surfaceContainerHighest = roles.surfaceContainerHighest.resolveToColor(scheme),
            surfaceContainerLow = roles.surfaceContainerLow.resolveToColor(scheme),
            surfaceContainerLowest = roles.surfaceContainerLowest.resolveToColor(scheme),
            surfaceDim = roles.surfaceDim.resolveToColor(scheme)
        )
    } else {
        lightColorScheme(
            primary = roles.primary.resolveToColor(scheme),
            onPrimary = roles.onPrimary.resolveToColor(scheme),
            primaryContainer = roles.primaryContainer.resolveToColor(scheme),
            onPrimaryContainer = roles.onPrimaryContainer.resolveToColor(scheme),
            inversePrimary = roles.inversePrimary.resolveToColor(scheme),
            secondary = roles.secondary.resolveToColor(scheme),
            onSecondary = roles.onSecondary.resolveToColor(scheme),
            secondaryContainer = roles.secondaryContainer.resolveToColor(scheme),
            onSecondaryContainer = roles.onSecondaryContainer.resolveToColor(scheme),
            tertiary = roles.tertiary.resolveToColor(scheme),
            onTertiary = roles.onTertiary.resolveToColor(scheme),
            tertiaryContainer = roles.tertiaryContainer.resolveToColor(scheme),
            onTertiaryContainer = roles.onTertiaryContainer.resolveToColor(scheme),
            background = roles.background.resolveToColor(scheme),
            onBackground = roles.onBackground.resolveToColor(scheme),
            surface = roles.surface.resolveToColor(scheme),
            onSurface = roles.onSurface.resolveToColor(scheme),
            surfaceVariant = roles.surfaceVariant.resolveToColor(scheme),
            onSurfaceVariant = roles.onSurfaceVariant.resolveToColor(scheme),
            surfaceTint = roles.surfaceTint.resolveToColor(scheme),
            inverseSurface = roles.inverseSurface.resolveToColor(scheme),
            inverseOnSurface = roles.inverseOnSurface.resolveToColor(scheme),
            error = roles.error.resolveToColor(scheme),
            onError = roles.onError.resolveToColor(scheme),
            errorContainer = roles.errorContainer.resolveToColor(scheme),
            onErrorContainer = roles.onErrorContainer.resolveToColor(scheme),
            outline = roles.outline.resolveToColor(scheme),
            outlineVariant = roles.outlineVariant.resolveToColor(scheme),
            scrim = roles.scrim.resolveToColor(scheme),
            surfaceBright = roles.surfaceBright.resolveToColor(scheme),
            surfaceContainer = roles.surfaceContainer.resolveToColor(scheme),
            surfaceContainerHigh = roles.surfaceContainerHigh.resolveToColor(scheme),
            surfaceContainerHighest = roles.surfaceContainerHighest.resolveToColor(scheme),
            surfaceContainerLow = roles.surfaceContainerLow.resolveToColor(scheme),
            surfaceContainerLowest = roles.surfaceContainerLowest.resolveToColor(scheme),
            surfaceDim = roles.surfaceDim.resolveToColor(scheme)
        )
    }
}
