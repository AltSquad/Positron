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
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.ripple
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

/**
 * Material 3 Expressive Switch:
 * - Track: 52x32dp, CircleShape, 2dp outline when unchecked
 * - Thumb: 24dp checked (with check icon), 16dp unchecked (or 24dp with close icon), 28dp pressed
 * - Icons: 16dp rounded stroke vectors
 * - State layer: 40dp circular ripple centered on thumb
 */
@Composable
fun MoltenSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() }
) {
    val haptic = LocalHapticFeedback.current
    val colorScheme = MaterialTheme.colorScheme
    val switchStyle = LocalAppearanceConfig.current.switchStyle

    if (switchStyle == SwitchStyle.STANDARD_MD3) {
        Switch(
            modifier = modifier,
            checked = checked,
            onCheckedChange = if (onCheckedChange != null) {
                { next ->
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onCheckedChange(next)
                }
            } else null,
            enabled = enabled,
            interactionSource = interactionSource,
            colors = SwitchDefaults.colors(
                checkedThumbColor = colorScheme.onPrimary,
                checkedTrackColor = colorScheme.primary,
                uncheckedThumbColor = colorScheme.outline,
                uncheckedTrackColor = colorScheme.surfaceContainerHighest,
                uncheckedBorderColor = colorScheme.outline
            )
        )
        return
    }

    val isPressed by interactionSource.collectIsPressedAsState()

    val trackColor by animateColorAsState(
        targetValue = when {
            !enabled && checked -> colorScheme.onSurface.copy(alpha = 0.12f)
            !enabled -> colorScheme.surfaceContainerHighest.copy(alpha = 0.12f)
            checked -> colorScheme.primary
            else -> colorScheme.surfaceContainerHighest
        },
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "SwitchTrack"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            checked -> trackColor
            !enabled -> colorScheme.onSurface.copy(alpha = 0.12f)
            else -> colorScheme.outline
        },
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "SwitchBorder"
    )

    val thumbSize by animateDpAsState(
        targetValue = when {
            isPressed && enabled -> 28.dp
            checked -> 24.dp
            else -> 16.dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "SwitchThumbSize"
    )

    // Centered horizontally within the 32dp circular end caps:
    // Off: (32 - thumbSize) / 2 -> 8dp at 16dp, 2dp at 28dp
    // On: 52 - 32 + (32 - thumbSize) / 2 -> 24dp at 24dp, 22dp at 28dp
    val targetThumbOffset = if (checked) {
        52.dp - 32.dp + (32.dp - thumbSize) / 2f
    } else {
        (32.dp - thumbSize) / 2f
    }
    val thumbOffset by animateDpAsState(
        targetValue = targetThumbOffset,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "SwitchThumbOffset"
    )

    val thumbColor by animateColorAsState(
        targetValue = when {
            !enabled && checked -> colorScheme.surface
            !enabled -> colorScheme.onSurface.copy(alpha = 0.38f)
            checked -> colorScheme.onPrimary
            else -> colorScheme.outline
        },
        label = "SwitchThumbColor"
    )
    val iconColor = when {
        !enabled && checked -> colorScheme.onSurface.copy(alpha = 0.38f)
        checked -> colorScheme.primary
        else -> colorScheme.surfaceContainerHighest
    }

    val clickMod = if (onCheckedChange != null) {
        Modifier.clickable(
            enabled = enabled,
            role = Role.Switch,
            interactionSource = interactionSource,
            indication = ripple(bounded = false, radius = 20.dp)
        ) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onCheckedChange(!checked)
        }
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .width(52.dp)
            .height(32.dp)
            .clip(CircleShape)
            .background(trackColor)
            .border(width = if (checked) 0.dp else 2.dp, color = borderColor, shape = CircleShape)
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
            if (checked) {
                Canvas(modifier = Modifier.size(16.dp)) {
                    drawLine(
                        color = iconColor,
                        start = Offset(size.width * 0.22f, size.height * 0.52f),
                        end = Offset(size.width * 0.43f, size.height * 0.73f),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = iconColor,
                        start = Offset(size.width * 0.43f, size.height * 0.73f),
                        end = Offset(size.width * 0.79f, size.height * 0.29f),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}
