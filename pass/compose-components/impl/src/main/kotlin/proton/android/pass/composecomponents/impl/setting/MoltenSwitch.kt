package proton.android.pass.composecomponents.impl.setting

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch as M3Switch
import androidx.compose.material3.SwitchDefaults as M3SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.SwitchStyle

@Composable
fun MoltenSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    styleOverride: SwitchStyle? = null
) {
    val style = styleOverride ?: LocalAppearanceConfig.current.switchStyle
    val haptic = LocalHapticFeedback.current
    val colorScheme = MaterialTheme.colorScheme

    val wrappedOnChange: ((Boolean) -> Unit)? = onCheckedChange?.let { cb ->
        { next: Boolean ->
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            cb(next)
        }
    }

    when (style) {
        SwitchStyle.MD3 -> {
            M3Switch(
                checked = checked,
                onCheckedChange = wrappedOnChange,
                modifier = modifier,
                enabled = enabled,
                colors = M3SwitchDefaults.colors(
                    checkedThumbColor = colorScheme.onPrimary,
                    checkedTrackColor = colorScheme.primary,
                    uncheckedThumbColor = colorScheme.outline,
                    uncheckedTrackColor = colorScheme.surfaceContainerHighest,
                    uncheckedBorderColor = colorScheme.outline
                )
            )
        }

        SwitchStyle.EXPRESSIVE -> {
            val trackColor by animateColorAsState(
                targetValue = when {
                    !enabled && checked -> colorScheme.onSurface.copy(alpha = 0.12f)
                    !enabled -> colorScheme.surfaceContainerHighest.copy(alpha = 0.5f)
                    checked -> colorScheme.primary
                    else -> colorScheme.surfaceContainerHighest
                },
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "ExprSwitchTrack"
            )
            val borderColor by animateColorAsState(
                targetValue = if (checked || !enabled) trackColor else colorScheme.outline,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "ExprSwitchBorder"
            )
            val thumbSize by animateDpAsState(
                targetValue = if (checked) 24.dp else 18.dp,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                ),
                label = "ExprSwitchThumbSize"
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 22.dp else 4.dp,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                ),
                label = "ExprSwitchThumbOffset"
            )
            val thumbColor by animateColorAsState(
                targetValue = if (checked) colorScheme.onPrimary else colorScheme.outline,
                label = "ExprSwitchThumbColor"
            )
            val iconColor = if (checked) colorScheme.primary else colorScheme.surfaceContainerHighest

            val clickMod = if (wrappedOnChange != null) {
                Modifier.clickable(
                    enabled = enabled,
                    role = Role.Switch,
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { wrappedOnChange(!checked) }
            } else {
                Modifier
            }

            Box(
                modifier = modifier
                    .width(52.dp)
                    .height(32.dp)
                    .clip(CircleShape)
                    .background(trackColor)
                    .border(width = if (checked) 0.dp else 1.5.dp, color = borderColor, shape = CircleShape)
                    .then(clickMod),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(thumbSize)
                        .clip(CircleShape)
                        .background(thumbColor),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.size(12.dp)) {
                        if (checked) {
                            drawLine(
                                color = iconColor,
                                start = Offset(size.width * 0.18f, size.height * 0.52f),
                                end = Offset(size.width * 0.42f, size.height * 0.76f),
                                strokeWidth = 2.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                            drawLine(
                                color = iconColor,
                                start = Offset(size.width * 0.42f, size.height * 0.76f),
                                end = Offset(size.width * 0.84f, size.height * 0.26f),
                                strokeWidth = 2.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        } else {
                            drawLine(
                                color = iconColor,
                                start = Offset(size.width * 0.28f, size.height * 0.28f),
                                end = Offset(size.width * 0.72f, size.height * 0.72f),
                                strokeWidth = 1.8.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                            drawLine(
                                color = iconColor,
                                start = Offset(size.width * 0.72f, size.height * 0.28f),
                                end = Offset(size.width * 0.28f, size.height * 0.72f),
                                strokeWidth = 1.8.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }

        SwitchStyle.MOLTEN -> {
            val trackColor by animateColorAsState(
                targetValue = if (checked) colorScheme.primary else colorScheme.surfaceContainerHighest,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "MoltenSwitchTrack"
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 22.dp else 3.dp,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium
                ),
                label = "MoltenSwitchOffset"
            )
            val clickMod = if (wrappedOnChange != null) {
                Modifier.clickable(
                    enabled = enabled,
                    role = Role.Switch,
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { wrappedOnChange(!checked) }
            } else {
                Modifier
            }
            Box(
                modifier = modifier
                    .width(48.dp)
                    .height(28.dp)
                    .clip(CircleShape)
                    .background(trackColor)
                    .then(clickMod),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(if (checked) colorScheme.onPrimary else colorScheme.onSurfaceVariant)
                )
            }
        }

        SwitchStyle.DEFAULT -> {
            val trackColor by animateColorAsState(
                targetValue = if (checked) colorScheme.primary.copy(alpha = 0.5f) else colorScheme.outline.copy(alpha = 0.35f),
                label = "DefaultSwitchTrack"
            )
            val thumbOffset by animateDpAsState(
                targetValue = if (checked) 20.dp else 0.dp,
                label = "DefaultSwitchOffset"
            )
            val clickMod = if (wrappedOnChange != null) {
                Modifier.clickable(
                    enabled = enabled,
                    role = Role.Switch,
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { wrappedOnChange(!checked) }
            } else {
                Modifier
            }
            Box(
                modifier = modifier
                    .width(44.dp)
                    .height(24.dp)
                    .then(clickMod),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 2.dp)
                        .width(40.dp)
                        .height(14.dp)
                        .clip(CircleShape)
                        .background(trackColor)
                )
                Box(
                    modifier = Modifier
                        .offset(x = thumbOffset)
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(if (checked) colorScheme.primary else colorScheme.surfaceContainerHighest)
                        .border(
                            width = if (checked) 0.dp else 1.dp,
                            color = colorScheme.outlineVariant,
                            shape = CircleShape
                        )
                )
            }
        }
    }
}
