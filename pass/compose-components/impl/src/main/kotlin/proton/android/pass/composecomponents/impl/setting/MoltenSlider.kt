package proton.android.pass.composecomponents.impl.setting

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp
import kotlin.math.max
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.SliderStyle

@Composable
fun MoltenSlider(
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val sliderStyle = LocalAppearanceConfig.current.sliderStyle
    if (sliderStyle == SliderStyle.STANDARD_MD3) {
        Slider(
            modifier = modifier.fillMaxWidth(),
            value = value,
            valueRange = valueRange,
            onValueChange = onValueChange,
            colors = SliderDefaults.colors(
                thumbColor = colorScheme.primary,
                activeTrackColor = colorScheme.primary,
                inactiveTrackColor = colorScheme.secondaryContainer
            )
        )
        return
    }

    val span = (valueRange.endInclusive - valueRange.start).coerceAtLeast(0.0001f)
    val fraction = ((value - valueRange.start) / span).coerceIn(0f, 1f)
    val latestOnChange by rememberUpdatedState(onValueChange)
    val latestRange by rememberUpdatedState(valueRange)
    var widthPx by remember { mutableFloatStateOf(1f) }

    fun updateFromX(x: Float) {
        val f = (x / max(1f, widthPx)).coerceIn(0f, 1f)
        val mapped = latestRange.start + f * (latestRange.endInclusive - latestRange.start)
        latestOnChange(mapped)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
            .onSizeChanged { widthPx = it.width.toFloat().coerceAtLeast(1f) }
            .pointerInput(Unit) {
                detectTapGestures { offset -> updateFromX(offset.x) }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures { change, _ ->
                    change.consume()
                    updateFromX(change.position.x)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        val activeColor = colorScheme.primary
        val inactiveColor = colorScheme.secondaryContainer
        val handleColor = colorScheme.primary
        Canvas(modifier = Modifier.fillMaxWidth().height(32.dp)) {
            val trackH = 12.dp.toPx()
            val handleW = 4.dp.toPx()
            val handleH = 28.dp.toPx()
            val gap = 6.dp.toPx()
            val centerY = size.height / 2f
            val handleX = (fraction * (size.width - handleW)).coerceIn(0f, size.width - handleW) + handleW / 2f
            val trackRadius = CornerRadius(trackH / 2f, trackH / 2f)

            val activeEnd = (handleX - handleW / 2f - gap).coerceAtLeast(0f)
            if (activeEnd > 2f) {
                drawRoundRect(
                    color = activeColor,
                    topLeft = Offset(0f, centerY - trackH / 2f),
                    size = Size(activeEnd, trackH),
                    cornerRadius = trackRadius
                )
            }

            val inactiveStart = (handleX + handleW / 2f + gap).coerceAtMost(size.width)
            val inactiveWidth = (size.width - inactiveStart).coerceAtLeast(0f)
            if (inactiveWidth > 2f) {
                drawRoundRect(
                    color = inactiveColor,
                    topLeft = Offset(inactiveStart, centerY - trackH / 2f),
                    size = Size(inactiveWidth, trackH),
                    cornerRadius = trackRadius
                )
                drawCircle(
                    color = activeColor,
                    radius = 2.dp.toPx(),
                    center = Offset(size.width - trackH / 2f, centerY)
                )
            }

            drawRoundRect(
                color = handleColor,
                topLeft = Offset(handleX - handleW / 2f, centerY - handleH / 2f),
                size = Size(handleW, handleH),
                cornerRadius = CornerRadius(handleW / 2f, handleW / 2f)
            )
        }
    }
}
