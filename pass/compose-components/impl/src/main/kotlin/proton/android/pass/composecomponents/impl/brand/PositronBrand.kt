/*
 * Copyright (c) 2026 AltSquad / Positron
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

package proton.android.pass.composecomponents.impl.brand

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Vector-drawn Positron shield-keyhole emblem matching ic_launcher_foreground.xml.
 */
@Composable
fun PositronLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    useSurfaceBadge: Boolean = false
) {
    val colorScheme = MaterialTheme.colorScheme
    val shieldBrush = if (useSurfaceBadge) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFFF3F6FA),
                Color(0xFFDCE2EC),
                Color(0xFFBFC7D5)
            ),
            start = Offset(20f, 80f),
            end = Offset(88f, 20f)
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                colorScheme.primary,
                colorScheme.primary.copy(alpha = 0.85f),
                colorScheme.tertiary
            ),
            start = Offset(20f, 80f),
            end = Offset(88f, 20f)
        )
    }

    val canvas: @Composable (Modifier) -> Unit = { m ->
        Canvas(modifier = m) {
            val scaleFactor = this.size.minDimension / 100f
            scale(scaleX = scaleFactor, scaleY = scaleFactor, pivot = Offset.Zero) {
                val shieldPath = Path().apply {
                    fillType = PathFillType.EvenOdd
                    // Outer rounded hexagonal shield silhouette
                    moveTo(50f, 10f)
                    cubicTo(52.5f, 10f, 54.5f, 10.6f, 57.5f, 12f)
                    lineTo(80f, 22.5f)
                    cubicTo(85f, 24.8f, 87.5f, 28.5f, 87.2f, 34f)
                    lineTo(84.2f, 61f)
                    cubicTo(83.5f, 67.2f, 81.2f, 71.2f, 76f, 75f)
                    lineTo(57.5f, 88f)
                    cubicTo(54.2f, 90.2f, 52.2f, 91f, 50f, 91f)
                    cubicTo(47.8f, 91f, 45.8f, 90.2f, 42.5f, 88f)
                    lineTo(24f, 75f)
                    cubicTo(18.8f, 71.2f, 16.5f, 67.2f, 15.8f, 61f)
                    lineTo(12.8f, 34f)
                    cubicTo(12.5f, 28.5f, 15f, 24.8f, 20f, 22.5f)
                    lineTo(42.5f, 12f)
                    cubicTo(45.5f, 10.6f, 47.5f, 10f, 50f, 10f)
                    close()

                    // Inner keyhole cutout (EvenOdd)
                    moveTo(50f, 31f)
                    cubicTo(56.1f, 31f, 61f, 35.9f, 61f, 42f)
                    cubicTo(61f, 46.2f, 58.6f, 49.9f, 55.1f, 51.7f)
                    lineTo(59.6f, 65.5f)
                    cubicTo(60.2f, 67.5f, 58.8f, 69.5f, 56.7f, 69.5f)
                    lineTo(43.3f, 69.5f)
                    cubicTo(41.2f, 69.5f, 39.8f, 67.5f, 40.4f, 65.5f)
                    lineTo(44.9f, 51.7f)
                    cubicTo(41.4f, 49.9f, 39f, 46.2f, 39f, 42f)
                    cubicTo(39f, 35.9f, 43.9f, 31f, 50f, 31f)
                    close()
                }
                drawPath(path = shieldPath, brush = shieldBrush)
            }
        }
    }

    if (useSurfaceBadge) {
        val badgeCorner = size * 0.28f
        Box(
            modifier = modifier
                .size(size)
                .clip(RoundedCornerShape(badgeCorner))
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF1A2A44),
                            Color(0xFF121C2E),
                            Color(0xFF0C121E)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            canvas(Modifier.size(size * 0.78f))
        }
    } else {
        canvas(modifier.size(size))
    }
}

@Composable
fun PositronWordmark(
    modifier: Modifier = Modifier,
    showTagline: Boolean = false,
    tint: Color = MaterialTheme.colorScheme.onSurface
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Positron",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.W700,
                letterSpacing = (-0.4).sp
            ),
            color = tint
        )
        if (showTagline) {
            Text(
                text = "by AltSquad",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun PositronBrandLockup(
    modifier: Modifier = Modifier,
    logoSize: Dp = 40.dp,
    showTagline: Boolean = false
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PositronLogoMark(
            size = logoSize,
            useSurfaceBadge = true
        )
        PositronWordmark(showTagline = showTagline)
    }
}

@Composable
fun AltSquadFooter(
    modifier: Modifier = Modifier,
    showProtonAttribution: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = "Positron by AltSquad",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (showProtonAttribution) {
            Text(
                text = "Powered by Proton Account",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}
