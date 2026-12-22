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

package proton.android.pass.features.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.dialogs.DialogCancelConfirmSection

@Composable
internal fun NotificationPermissionDialogContent(
    dontAskAgain: Boolean,
    onDontAskAgainChange: (Boolean) -> Unit,
    onDiscard: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        color = colorScheme.surfaceContainerHigh
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = Spacing.mediumLarge,
                vertical = Spacing.mediumLarge
            ),
            verticalArrangement = Arrangement.spacedBy(Spacing.mediumSmall)
        ) {
            Text(
                text = stringResource(R.string.notification_permission_dialog_title),
                style = MaterialTheme.typography.headlineSmall,
                color = colorScheme.onSurface
            )

            Text(
                text = stringResource(R.string.notification_permission_dialog_message),
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onDontAskAgainChange(!dontAskAgain) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    colors = CheckboxDefaults.colors(
                        checkedColor = colorScheme.primary,
                        checkmarkColor = colorScheme.onPrimary
                    ),
                    checked = dontAskAgain,
                    onCheckedChange = onDontAskAgainChange
                )
                Text(
                    text = stringResource(R.string.notification_permission_dialog_dont_ask_again),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurface
                )
            }

            DialogCancelConfirmSection(
                color = colorScheme.primary,
                cancelText = stringResource(R.string.notification_permission_dialog_cancel),
                confirmText = stringResource(R.string.notification_permission_dialog_open_settings),
                onDismiss = onDiscard,
                onConfirm = onOpenSettings
            )
        }
    }
}

@Preview
@Composable
internal fun NotificationPermissionDialogPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            NotificationPermissionDialogContent(
                dontAskAgain = true,
                onDontAskAgainChange = {},
                onDiscard = {},
                onOpenSettings = {}
            )
        }
    }
}
