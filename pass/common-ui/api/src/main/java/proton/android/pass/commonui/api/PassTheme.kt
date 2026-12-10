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
    primary = Color(0xFFD0BCFF),
    onPrimary = Color(0xFF381E72),
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFFCCC2DC),
    onSecondary = Color(0xFF332D41),
    secondaryContainer = Color(0xFF4A4458),
    onSecondaryContainer = Color(0xFFE8DEF8),
    tertiary = Color(0xFFEFB8C8),
    onTertiary = Color(0xFF492532),
    background = Color(0xFF141218),
    onBackground = Color(0xFFE6E0E9),
    surface = Color(0xFF141218),
    onSurface = Color(0xFFE6E0E9),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    surfaceContainerLowest = Color(0xFF0F0D13),
    surfaceContainerLow = Color(0xFF1D1B20),
    surfaceContainer = Color(0xFF211F26),
    surfaceContainerHigh = Color(0xFF2B2930),
    surfaceContainerHighest = Color(0xFF36343B),
    outline = Color(0xFF938F99),
    outlineVariant = Color(0xFF49454F)
)

private val PositronFallbackLightScheme = lightColorScheme(
    primary = Color(0xFF6750A4),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF21005D),
    secondary = Color(0xFF625B71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE8DEF8),
    onSecondaryContainer = Color(0xFF1D192B),
    tertiary = Color(0xFF7D5260),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFFEF7FF),
    onBackground = Color(0xFF1D1B20),
    surface = Color(0xFFFEF7FF),
    onSurface = Color(0xFF1D1B20),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF7F2FA),
    surfaceContainer = Color(0xFFF3EDF7),
    surfaceContainerHigh = Color(0xFFECE6F0),
    surfaceContainerHighest = Color(0xFFE6E0E9),
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0)
)

private val PositronExpressiveShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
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
    inputBorderNorm = scheme.outlineVariant,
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

    backgroundBrush = Brush.verticalGradient(
        colors = listOf(scheme.surfaceContainerLow, scheme.surface)
    ),
    backgroundWelcomeBrush = Brush.verticalGradient(
        colors = listOf(scheme.primaryContainer.copy(alpha = 0.35f), scheme.surface)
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
                    brandNorm = resolvedPassColors.interactionNorm,
                    backgroundNorm = resolvedPassColors.backgroundNorm,
                    interactionNorm = resolvedPassColors.interactionNorm
                ),
                typography = ProtonTypography.Default.copy(
                    hero = passTypography.heroUnspecified
                ),
                shapes = ProtonShapes().copy(
                    small = RoundedCornerShape(Radius.mediumSmall),
                    medium = RoundedCornerShape(Radius.medium + 4.dp),
                    large = RoundedCornerShape(Radius.large),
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
