/*
 * Copyright (c) 2026 Proton AG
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

package proton.android.pass.features.home.localinappmessages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.domain.inappmessages.InAppMessage
import proton.android.pass.features.home.R
import me.proton.core.presentation.R as CoreR

@Composable
fun LocalInAppMessageBanner(
    modifier: Modifier = Modifier,
    message: InAppMessage.Local,
    onClick: () -> Unit,
    onDismiss: () -> Unit
) {
    val title = when (message) {
        InAppMessage.Local.Autofill -> stringResource(R.string.home_autofill_banner_title)
        InAppMessage.Local.NotificationPermission ->
            stringResource(R.string.home_notification_permission_banner_title)
        is InAppMessage.Local.SLSync -> stringResource(R.string.sl_sync_banner_title)
    }
    val body = when (message) {
        InAppMessage.Local.Autofill -> stringResource(R.string.home_autofill_banner_text)
        InAppMessage.Local.NotificationPermission ->
            stringResource(R.string.home_notification_permission_banner_text)
        is InAppMessage.Local.SLSync ->
            pluralStringResource(R.plurals.sl_sync_banner_text, message.aliasCount, message.aliasCount)
    }

    Box(modifier = modifier) {
        Surface(
            modifier = Modifier
                .padding(
                    start = Spacing.medium,
                    end = Spacing.medium,
                    top = Spacing.mediumSmall
                )
                .clip(RoundedCornerShape(20.dp))
                .clickable { onClick() },
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow
        ) {
            Row(
                modifier = Modifier.padding(Spacing.medium),
                horizontalArrangement = Arrangement.spacedBy(Spacing.medium),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    modifier = Modifier.size(18.dp),
                    painter = painterResource(CoreR.drawable.ic_proton_chevron_right),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        IconButton(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(end = 6.dp),
            onClick = onDismiss
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    modifier = Modifier.size(14.dp),
                    painter = painterResource(CoreR.drawable.ic_proton_cross_small),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    contentDescription = null
                )
            }
        }
    }
}

@Preview
@Composable
fun LocalInAppMessageBannerPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            LocalInAppMessageBanner(
                message = InAppMessage.Local.Autofill,
                onClick = {},
                onDismiss = {}
            )
        }
    }
}
