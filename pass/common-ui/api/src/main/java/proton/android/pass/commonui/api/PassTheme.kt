/*
 * Copyright (c) 2023-2026 Proton AG
 * This file is part of Proton AG and Proton Pass.
 *
 * Proton Pass is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Proton Pass is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Proton Pass.  If not, see <https://www.gnu.org/licenses/>.
 */

package proton.android.pass.commonui.api

import android.os.Build
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import me.proton.core.compose.theme.ProtonColors
import me.proton.core.compose.theme.ProtonShapes
import me.proton.core.compose.theme.ProtonTheme
import me.proton.core.compose.theme.ProtonTypography
import me.proton.core.compose.theme.isNightMode

private val PositronFallbackDarkScheme = darkColorScheme(
    primary = Color(0xFFB4C5FF),
    onPrimary = Color(0xFF172B5D),
    primaryContainer = Color(0xFF2E4378),
    onPrimaryContainer = Color(0xFFDBE1FF),
    secondary = Color(0xFFC1C6DD),
    onSecondary = Color(0xFF2A3042),
    secondaryContainer = Color(0xFF414659),
    onSecondaryContainer = Color(0xFFDDE2F9),
    tertiary = Color(0xFFE1BADA),
    onTertiary = Color(0xFF422740),
    tertiaryContainer = Color(0xFF5A3D57),
    onTertiaryContainer = Color(0xFFFFD7F6),
    background = Color(0xFF121318),
    onBackground = Color(0xFFE3E2E9),
    surface = Color(0xFF121318),
    onSurface = Color(0xFFE3E2E9),
    surfaceVariant = Color(0xFF45464F),
    onSurfaceVariant = Color(0xFFC5C6D0),
    surfaceContainerLowest = Color(0xFF0D0E13),
    surfaceContainerLow = Color(0xFF1A1B21),
    surfaceContainer = Color(0xFF1E1F25),
    surfaceContainerHigh = Color(0xFF292A30),
    surfaceContainerHighest = Color(0xFF34343B),
    inverseSurface = Color(0xFFE3E2E9),
    inverseOnSurface = Color(0xFF2F3036),
    outline = Color(0xFF8F909A),
    outlineVariant = Color(0xFF45464F)
)

private val PositronFallbackLightScheme = lightColorScheme(
    primary = Color(0xFF465B92),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDBE1FF),
    onPrimaryContainer = Color(0xFF00174B),
    secondary = Color(0xFF585E71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDDE2F9),
    onSecondaryContainer = Color(0xFF151B2C),
    tertiary = Color(0xFF735470),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFD7F6),
    onTertiaryContainer = Color(0xFF2B122A),
    background = Color(0xFFFAF8FF),
    onBackground = Color(0xFF1A1B21),
    surface = Color(0xFFFAF8FF),
    onSurface = Color(0xFF1A1B21),
    surfaceVariant = Color(0xFFE2E2EC),
    onSurfaceVariant = Color(0xFF45464F),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF4F3FA),
    surfaceContainer = Color(0xFFEEEDF4),
    surfaceContainerHigh = Color(0xFFE8E7EF),
    surfaceContainerHighest = Color(0xFFE3E2E9),
    inverseSurface = Color(0xFF2F3036),
    inverseOnSurface = Color(0xFFF1F0F7),
    outline = Color(0xFF757780),
    outlineVariant = Color(0xFFC5C6D0)
)

private val PositronExpressiveShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

private fun PassColors.applyMaterial3Expressive(scheme: ColorScheme, isDark: Boolean): PassColors = copy(
    interactionNorm = scheme.primary,
    interactionNormMajor1 = scheme.primary,
    interactionNormMajor2 = if (isDark) scheme.primary else scheme.onPrimaryContainer,
    interactionNormMinor1 = scheme.secondaryContainer,
    interactionNormMinor2 = scheme.primaryContainer,
    interactionNormContrast = scheme.onPrimary,

    textNorm = scheme.onSurface,
    textWeak = scheme.onSurfaceVariant,
    textHint = scheme.outline,
    textDisabled = scheme.onSurface.copy(alpha = 0.38f),
    textInvert = scheme.onPrimary,

    inputBackgroundNorm = scheme.surfaceContainerLow,
    inputBackgroundStrong = scheme.surfaceContainerHigh,
    inputBorderNorm = scheme.outlineVariant.copy(alpha = 0.45f),
    inputBorderStrong = scheme.outline,
    inputBorderFocused = scheme.primary,

    backgroundNorm = scheme.surface,
    backgroundWeak = scheme.surfaceContainerLow,
    backgroundMedium = scheme.surfaceContainer,
    backgroundStrong = scheme.surfaceContainerHigh,
    backgroundStrongest = scheme.surfaceContainerHighest,

    searchBarBackground = scheme.surfaceContainerHigh,
    bottomBarBackground = scheme.surfaceContainerHigh,
    bottomSheetBackground = scheme.surfaceContainerLow,
    itemDetailBackground = scheme.surface,
    vaultColor1 = scheme.primary,

    backgroundBrush = Brush.verticalGradient(
        colors = listOf(scheme.surface, scheme.surface)
    ),
    backgroundWelcomeBrush = Brush.verticalGradient(
        colors = listOf(scheme.surfaceContainerLow, scheme.surface)
    )
)

@Composable
fun PassTheme(
    isDark: Boolean = isNightMode(),
    protonColors: ProtonColors = if (isDark) ProtonColors.Dark else ProtonColors.Light,
    passColors: PassColors? = null,
    passDimens: PassDimens = PassDimens.Phone,
    passShapes: PassShapes = PassShapes.Default,
    passTypography: PassTypography = PassTypography.Default,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val isScreenshot = LocalIsScreenshotTest.current
    if (!isScreenshot) {
        remember(context) {
            AppearanceStore.init(context)
            true
        }
    }
    val appearanceConfig by AppearanceStore.config.collectAsState()
    val colorScheme = remember(isDark, isScreenshot, context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !isScreenshot) {
            if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        } else {
            if (isDark) PositronFallbackDarkScheme else PositronFallbackLightScheme
        }
    }
    val resolvedPassColors = remember(passColors, colorScheme, isDark) {
        passColors ?: (if (isDark) PassColors.Dark else PassColors.Light)
            .applyMaterial3Expressive(colorScheme, isDark)
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = PositronExpressiveShapes
    ) {
        CompositionLocalProvider(
            LocalPassColors provides resolvedPassColors,
            LocalPassDimens provides passDimens,
            LocalPassShapes provides passShapes,
            LocalPassTypography provides passTypography,
            LocalDark provides isDark,
            LocalAppearanceConfig provides appearanceConfig
        ) {
            ProtonTheme(
                isDark = isDark,
                colors = protonColors.copy(
                    brandNorm = colorScheme.primary,
                    brandLighten20 = colorScheme.primary,
                    brandLighten40 = colorScheme.primaryContainer,
                    brandDarken20 = colorScheme.primary,
                    brandDarken40 = colorScheme.primaryContainer,
                    textAccent = colorScheme.primary,
                    iconAccent = colorScheme.primary,
                    interactionStrongNorm = colorScheme.primary,
                    interactionStrongPressed = colorScheme.primary,
                    interactionWeakNorm = colorScheme.surfaceContainerHigh,
                    interactionWeakPressed = colorScheme.surfaceContainerHighest,
                    backgroundNorm = colorScheme.surface,
                    backgroundSecondary = colorScheme.surfaceContainerLow,
                    interactionNorm = colorScheme.primary,
                    interactionDisabled = colorScheme.onSurface.copy(alpha = 0.12f),
                    textNorm = colorScheme.onSurface,
                    textWeak = colorScheme.onSurfaceVariant,
                    textHint = colorScheme.outline,
                    textDisabled = colorScheme.onSurface.copy(alpha = 0.38f),
                    textInverted = colorScheme.onPrimary,
                    iconNorm = colorScheme.onSurface,
                    iconWeak = colorScheme.onSurfaceVariant,
                    iconInverted = colorScheme.onPrimary,
                    separatorNorm = colorScheme.outlineVariant.copy(alpha = 0.4f),
                    notificationNorm = colorScheme.inverseSurface,
                    notificationError = colorScheme.error
                ),
                typography = ProtonTypography.Default.copy(
                    hero = passTypography.heroUnspecified
                ),
                shapes = ProtonShapes().copy(
                    small = RoundedCornerShape(14.dp),
                    medium = RoundedCornerShape(20.dp),
                    large = RoundedCornerShape(28.dp),
                    bottomSheet = passShapes.bottomsheetShape
                ),
                content = content
            )
        }
    }
}

object PassTheme {
    val colors: PassColors
        @Composable
        @ReadOnlyComposable
        get() = LocalPassColors.current
    val dimens: PassDimens
        @Composable
        @ReadOnlyComposable
        get() = LocalPassDimens.current
    val shapes: PassShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalPassShapes.current
    val typography: PassTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalPassTypography.current
}

val LocalIsScreenshotTest = staticCompositionLocalOf { false }

val LocalDark = staticCompositionLocalOf { false }
