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

package proton.android.pass.features.vault.bottomsheet

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.extension.toColor
import proton.android.pass.domain.ShareColor

private const val ITEMS_PER_COLUMN = 5

@Composable
fun ColorSelectionSection(
    modifier: Modifier = Modifier,
    selected: ShareColor,
    onColorSelected: (ShareColor) -> Unit
) {
    Column(modifier = modifier.fillMaxWidth()) {
        ShareColor.entries.chunked(ITEMS_PER_COLUMN).forEach { rowColors ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                rowColors.forEach { shareColor ->
                    ColorSelector(
                        modifier = Modifier.testTag(VaultSelectionTestTag.color(shareColor)),
                        color = shareColor.toColor(),
                        selectedColor = shareColor.toColor(true),
                        isSelected = shareColor == selected,
                        onClick = {
                            onColorSelected(shareColor)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ColorSelector(
    modifier: Modifier = Modifier,
    color: Color,
    selectedColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Canvas(
        modifier = modifier
            .size(52.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
    ) {
        if (isSelected) {
            drawCircle(
                color = selectedColor,
                radius = size.minDimension / 2f - 2.dp.toPx(),
                style = Stroke(width = 4.dp.toPx())
            )
        }
        drawCircle(color = color, radius = 18.dp.toPx())
    }
}

@Preview
@Composable
fun ColorSelectionSectionPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            ColorSelectionSection(
                selected = ShareColor.Color3,
                onColorSelected = {}
            )
        }
    }
}
