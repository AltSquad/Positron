/*
 * Copyright (c) 2024-2026 Proton AG
 * This file is part of Proton AG and Proton Pass.
 *
 * Proton Pass is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Proton Pass is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Proton Pass.  If not, see <https://www.gnu.org/licenses/>.
 */

package proton.android.pass.features.secure.links.create.ui.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentMapOf
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.dialogs.NoPaddingDialog
import proton.android.pass.domain.securelinks.SecureLinkExpiration
import proton.android.pass.features.secure.links.R
import proton.android.pass.features.secure.links.create.ui.SecureLinksCreateUiEvent
import proton.android.pass.features.secure.links.create.ui.rows.SecureLinkCreateExpirationOptionRow
import proton.android.pass.composecomponents.impl.R as CompR

@Composable
internal fun SecureLinkCreateExpirationDialog(
    modifier: Modifier = Modifier,
    selectedExpiration: SecureLinkExpiration,
    expirationOptionsMap: ImmutableMap<SecureLinkExpiration, Int>,
    onUiEvent: (SecureLinksCreateUiEvent) -> Unit
) {
    NoPaddingDialog(
        modifier = modifier.padding(horizontal = Spacing.medium),
        backgroundColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        onDismissRequest = { onUiEvent(SecureLinksCreateUiEvent.OnExpirationDialogDismissed) }
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                modifier = Modifier.padding(
                    start = Spacing.large,
                    end = Spacing.large,
                    top = Spacing.large,
                    bottom = Spacing.medium
                ),
                text = stringResource(id = R.string.secure_links_create_row_expiration_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            expirationOptionsMap.forEach { (expiration, expirationResId) ->
                SecureLinkCreateExpirationOptionRow(
                    text = stringResource(id = expirationResId),
                    isSelected = expiration == selectedExpiration,
                    onSelected = {
                        onUiEvent(
                            SecureLinksCreateUiEvent.OnExpirationSelected(
                                expiration
                            )
                        )
                    }
                )
            }

            TextButton(
                modifier = Modifier
                    .align(alignment = Alignment.End)
                    .padding(
                        end = Spacing.medium,
                        bottom = Spacing.medium
                    ),
                onClick = { onUiEvent(SecureLinksCreateUiEvent.OnExpirationDialogDismissed) }
            ) {
                Text(
                    text = stringResource(id = CompR.string.action_continue),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@[Preview Composable]
internal fun SecureLinkCreateExpirationDialogPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            SecureLinkCreateExpirationDialog(
                selectedExpiration = SecureLinkExpiration.OneDay,
                expirationOptionsMap = persistentMapOf(
                    SecureLinkExpiration.OneHour to R.string.secure_links_create_row_expiration_options_one_hour,
                    SecureLinkExpiration.OneDay to R.string.secure_links_create_row_expiration_options_one_day,
                    SecureLinkExpiration.SevenDays to R.string.secure_links_create_row_expiration_options_seven_days
                ),
                onUiEvent = {}
            )
        }
    }
}
