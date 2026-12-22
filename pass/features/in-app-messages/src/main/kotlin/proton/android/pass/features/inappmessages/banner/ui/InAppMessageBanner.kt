/*
 * Copyright (c) 2024-2026 Proton AG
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

package proton.android.pass.features.inappmessages.banner.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.datetime.Instant
import me.proton.core.presentation.R as CoreR
import proton.android.pass.common.api.None
import proton.android.pass.common.api.Some
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.commonui.api.applyIf
import proton.android.pass.domain.UserId
import proton.android.pass.domain.inappmessages.InAppMessage
import proton.android.pass.domain.inappmessages.InAppMessageCTAType
import proton.android.pass.domain.inappmessages.InAppMessageId
import proton.android.pass.domain.inappmessages.InAppMessageKey
import proton.android.pass.domain.inappmessages.InAppMessageRange
import proton.android.pass.domain.inappmessages.InAppMessageStatus

@Composable
fun InAppMessageBanner(
    modifier: Modifier = Modifier,
    inAppMessage: InAppMessage.Remote.Banner,
    onInternalCTAClick: (UserId, InAppMessageId, InAppMessageKey, String) -> Unit,
    onExternalCTAClick: (UserId, InAppMessageId, InAppMessageKey, String) -> Unit,
    onDismiss: (UserId, InAppMessageId, InAppMessageKey) -> Unit,
    onDisplay: (InAppMessageKey) -> Unit
) {
    LaunchedEffect(Unit) {
        onDisplay(inAppMessage.key)
    }
    val colorScheme = MaterialTheme.colorScheme
    Box(modifier = modifier) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = Spacing.medium + Spacing.extraSmall,
                    end = Spacing.medium + Spacing.extraSmall,
                    top = Spacing.medium + Spacing.extraSmall
                )
                .clip(RoundedCornerShape(22.dp))
                .applyIf(
                    condition = inAppMessage.cta is Some,
                    ifTrue = {
                        when (val cta = inAppMessage.cta) {
                            None -> Modifier
                            is Some -> clickable {
                                when (cta.value.type) {
                                    InAppMessageCTAType.Internal -> onInternalCTAClick(
                                        inAppMessage.userId,
                                        inAppMessage.id,
                                        inAppMessage.key,
                                        cta.value.route
                                    )

                                    InAppMessageCTAType.External -> onExternalCTAClick(
                                        inAppMessage.userId,
                                        inAppMessage.id,
                                        inAppMessage.key,
                                        cta.value.route
                                    )

                                    InAppMessageCTAType.Unknown -> Unit
                                }
                            }
                        }
                    }
                ),
            shape = RoundedCornerShape(22.dp),
            color = colorScheme.secondaryContainer
        ) {
            Row(
                modifier = Modifier.padding(Spacing.medium),
                horizontalArrangement = Arrangement.spacedBy(Spacing.mediumSmall),
                verticalAlignment = Alignment.CenterVertically
            ) {
                when (val imageUrl = inAppMessage.imageUrl) {
                    None -> Unit
                    is Some -> if (imageUrl.value.isNotBlank()) {
                        AsyncImage(
                            modifier = Modifier
                                .height(48.dp)
                                .aspectRatio(1f, true)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Fit,
                            model = inAppMessage.imageUrl.value(),
                            placeholder = if (LocalInspectionMode.current) {
                                ColorPainter(Color.Red)
                            } else {
                                null
                            },
                            contentDescription = null
                        )
                    }
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = inAppMessage.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = colorScheme.onSecondaryContainer
                    )
                    when (val message = inAppMessage.message) {
                        None -> Unit
                        is Some -> if (message.value.isNotBlank()) {
                            Text(
                                text = message.value,
                                style = MaterialTheme.typography.bodySmall,
                                color = colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
                Icon(
                    painter = painterResource(CoreR.drawable.ic_proton_chevron_right),
                    contentDescription = null,
                    tint = colorScheme.onSecondaryContainer
                )
            }
        }
        IconButton(
            modifier = Modifier.align(Alignment.TopEnd),
            onClick = { onDismiss(inAppMessage.userId, inAppMessage.id, inAppMessage.key) }
        ) {
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = colorScheme.surfaceContainerHighest
            ) {
                Icon(
                    modifier = Modifier.padding(4.dp),
                    painter = painterResource(CoreR.drawable.ic_proton_cross_small),
                    tint = colorScheme.onSurface,
                    contentDescription = null
                )
            }
        }
    }
}

@Preview
@Composable
fun InAppBannerPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            InAppMessageBanner(
                inAppMessage = InAppMessage.Remote.Banner(
                    id = InAppMessageId("1"),
                    key = InAppMessageKey(""),
                    userId = UserId(""),
                    title = "Title",
                    message = Some("Message"),
                    imageUrl = None,
                    cta = None,
                    state = InAppMessageStatus.Unread,
                    priority = 1,
                    range = InAppMessageRange(
                        start = Instant.DISTANT_PAST,
                        end = None
                    )
                ),
                onInternalCTAClick = { _, _, _, _ -> },
                onExternalCTAClick = { _, _, _, _ -> },
                onDismiss = { _, _, _ -> },
                onDisplay = {}
            )
        }
    }
}
