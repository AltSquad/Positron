/*
 * Copyright (c) 2023-2026 Proton AG
 * This file is part of Proton AG and Positron.
 *
 * Positron is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Positron is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Positron.  If not, see <https://www.gnu.org/licenses/>.
 */

package proton.android.pass.commonui.api

import android.os.Build
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.proton.core.compose.theme.ProtonColors
import me.proton.core.compose.theme.ProtonShapes
import me.proton.core.compose.theme.ProtonTheme
import me.proton.core.compose.theme.ProtonTypography
import me.proton.core.compose.theme.isNightMode

// Harmonious Positron steel-blue / indigo-teal fallback schemes
private val PositronFallbackDarkScheme = darkColorScheme(
    primary = Color(0xFFA9C7FF),
    onPrimary = Color(0xFF0A2F5F),
    primaryContainer = Color(0xFF234678),
    onPrimaryContainer = Color(0xFFD6E3FF),
    secondary = Color(0xFFBAC6DC),
    onSecondary = Color(0xFF243041),
    secondaryContainer = Color(0xFF3B4758),
    onSecondaryContainer = Color(0xFFD6E2F9),
    tertiary = Color(0xFF8CD5CE),
    onTertiary = Color(0xFF003734),
    tertiaryContainer = Color(0xFF0B504B),
    onTertiaryContainer = Color(0xFFA8F2EB),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF111318),
    onBackground = Color(0xFFE2E2E9),
    surface = Color(0xFF111318),
    onSurface = Color(0xFFE2E2E9),
    surfaceVariant = Color(0xFF434750),
    onSurfaceVariant = Color(0xFFC3C6D1),
    surfaceDim = Color(0xFF111318),
    surfaceBright = Color(0xFF37393F),
    surfaceContainerLowest = Color(0xFF0C0E13),
    surfaceContainerLow = Color(0xFF191C22),
    surfaceContainer = Color(0xFF1D2026),
    surfaceContainerHigh = Color(0xFF282A31),
    surfaceContainerHighest = Color(0xFF32353C),
    inverseSurface = Color(0xFFE2E2E9),
    inverseOnSurface = Color(0xFF2E3036),
    inversePrimary = Color(0xFF355E95),
    outline = Color(0xFF8D919A),
    outlineVariant = Color(0xFF434750),
    scrim = Color(0xFF000000)
)

private val PositronFallbackLightScheme = lightColorScheme(
    primary = Color(0xFF355E95),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6E3FF),
    onPrimaryContainer = Color(0xFF001B3E),
    secondary = Color(0xFF525F72),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD6E2F9),
    onSecondaryContainer = Color(0xFF0F1C2C),
    tertiary = Color(0xFF1E6A64),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFA8F2EB),
    onTertiaryContainer = Color(0xFF00201E),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF8F9FD),
    onBackground = Color(0xFF191C22),
    surface = Color(0xFFF8F9FD),
    onSurface = Color(0xFF191C22),
    surfaceVariant = Color(0xFFDFE2EC),
    onSurfaceVariant = Color(0xFF434750),
    surfaceDim = Color(0xFFD8DAE0),
    surfaceBright = Color(0xFFF8F9FD),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F3F8),
    surfaceContainer = Color(0xFFECEDF3),
    surfaceContainerHigh = Color(0xFFE6E8EE),
    surfaceContainerHighest = Color(0xFFE0E2E8),
    inverseSurface = Color(0xFF2E3036),
    inverseOnSurface = Color(0xFFEFF0F7),
    inversePrimary = Color(0xFFA9C7FF),
    outline = Color(0xFF737780),
    outlineVariant = Color(0xFFC3C6D1),
    scrim = Color(0xFF000000)
)

private fun ColorScheme.toAmoled(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceBright = Color(0xFF1D2026),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0B0D12),
    surfaceContainer = Color(0xFF12151C),
    surfaceContainerHigh = Color(0xFF1B1F28),
    surfaceContainerHighest = Color(0xFF252A35)
)

private val PositronExpressiveShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

private val PositronExpressiveTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W700,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.25).sp
    ),
    displayMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W700,
        fontSize = 45.sp,
        lineHeight = 52.sp,
        letterSpacing = (-0.2).sp
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = 0.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W700,
        fontSize = 32.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.2).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.15).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = 0.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.1.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W400,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W400,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.15.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W400,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.25.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W600,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.35.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.W500,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp
    )
)

private fun PassColors.applyMaterial3Expressive(scheme: ColorScheme, isDark: Boolean): PassColors = copy(
    interactionNorm = scheme.primary,
    interactionNormMajor1 = scheme.primary,
    interactionNormMajor2 = if (isDark) scheme.primary else scheme.onPrimaryContainer,
    interactionNormMinor1 = scheme.secondaryContainer,
    interactionNormMinor2 = scheme.primaryContainer,
    interactionNormContrast = scheme.onPrimary,

    loginInteractionNorm = scheme.primary,
    loginInteractionNormMajor1 = scheme.primary,
    loginInteractionNormMajor2 = if (isDark) scheme.primary else scheme.onPrimaryContainer,
    loginInteractionNormMinor1 = scheme.secondaryContainer,
    loginInteractionNormMinor2 = scheme.primaryContainer,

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

    signalDanger = scheme.error,
    signalInfo = scheme.primary,

    searchBarBackground = scheme.surfaceContainerHigh,
    bottomBarBackground = scheme.surfaceContainerHigh,
    bottomSheetBackground = scheme.surfaceContainerLow,
    itemDetailBackground = scheme.surface,
    vaultColor1 = scheme.primary,

    backgroundBrush = Brush.verticalGradient(
        colors = listOf(scheme.surfaceContainerLow, scheme.surface)
    ),
    backgroundWelcomeBrush = Brush.verticalGradient(
        colors = listOf(
            scheme.primaryContainer.copy(alpha = if (isDark) 0.28f else 0.45f),
            scheme.surfaceContainerLow,
            scheme.surface
        )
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
    val useDynamic = appearanceConfig.dynamicColors &&
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
        !isScreenshot
    val useAmoled = isDark && appearanceConfig.amoledDark && !isScreenshot
    val colorScheme = remember(isDark, useDynamic, useAmoled, context) {
        val baseScheme = if (useDynamic) {
            if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        } else {
            if (isDark) PositronFallbackDarkScheme else PositronFallbackLightScheme
        }
        if (useAmoled) baseScheme.toAmoled() else baseScheme
    }
    val resolvedPassColors = remember(passColors, colorScheme, isDark) {
        passColors ?: (if (isDark) PassColors.Dark else PassColors.Light)
            .applyMaterial3Expressive(colorScheme, isDark)
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = PositronExpressiveShapes,
        typography = PositronExpressiveTypography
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
