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

package proton.android.pass.features.home.onboardingtips

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.form.SmallCrossIconButton
import proton.android.pass.features.home.R

@Composable
fun SpotlightCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color,
    title: String,
    body: String,
    caption: String? = null,
    titleColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    subtitleColor: Color = titleColor.copy(alpha = 0.88f),
    buttonColor: Color = titleColor,
    crossColor: Color = titleColor,
    buttonText: String?,
    image: (@Composable () -> Unit)? = null,
    onClick: () -> Unit,
    onDismiss: (() -> Unit)?
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = backgroundColor,
        tonalElevation = 1.dp
    ) {
        Box {
            Row(
                modifier = Modifier.padding(horizontal = Spacing.medium, vertical = Spacing.mediumLarge),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.mediumSmall)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = titleColor
                    )
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyMedium,
                        color = subtitleColor
                    )

                    caption?.let {
                        Spacer(modifier = Modifier.height(Spacing.extraSmall))
                        Text(
                            text = it,
                            style = MaterialTheme.typography.labelMedium,
                            color = titleColor
                        )
                    }
                    if (buttonText != null) {
                        Spacer(modifier = Modifier.size(4.dp))
                        Text(
                            text = buttonText,
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                            color = buttonColor
                        )
                    }
                }
                image?.invoke()
            }

            if (onDismiss != null) {
                SmallCrossIconButton(
                    modifier = Modifier.align(Alignment.TopEnd),
                    tint = crossColor,
                    onClick = onDismiss
                )
            }
        }
    }
}

@Preview
@Composable
fun SpotlightCardPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            SpotlightCard(
                backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                title = "A sample card",
                body = "A sample body with a very long text that can go multiline",
                buttonText = "Click me",
                image = {
                    Image(
                        modifier = Modifier.size(60.dp),
                        alignment = Alignment.CenterEnd,
                        painter = painterResource(id = R.drawable.spotlight_illustration),
                        contentDescription = null
                    )
                },
                onClick = {},
                onDismiss = {}
            )
        }
    }
}
