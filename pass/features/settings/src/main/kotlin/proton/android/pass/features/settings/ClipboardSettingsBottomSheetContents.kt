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

package proton.android.pass.features.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.commonui.api.bottomSheet
import proton.android.pass.composecomponents.impl.bottomsheet.BottomSheetTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.setting.SettingToggle
import proton.android.pass.preferences.ClearClipboardPreference
import proton.android.pass.preferences.CopyTotpToClipboard
import proton.android.pass.preferences.value

@Composable
fun ClipboardBottomSheetContents(
    modifier: Modifier = Modifier,
    state: ClipboardSettingsUIState,
    onClearClipboardSettingClick: () -> Unit,
    onCopyTotpSettingClick: (Boolean) -> Unit
) {
    val clearClipboardString = when (state.clearClipboardPreference) {
        ClearClipboardPreference.Never ->
            stringResource(R.string.clipboard_option_clear_clipboard_never)
        ClearClipboardPreference.S60 ->
            stringResource(R.string.clipboard_option_clear_clipboard_after_60_seconds)
        ClearClipboardPreference.S180 ->
            stringResource(R.string.clipboard_option_clear_clipboard_after_180_seconds)
    }

    Column(
        modifier = modifier
            .bottomSheet(horizontalPadding = PassTheme.dimens.bottomsheetHorizontalPadding),
        verticalArrangement = Arrangement.spacedBy(Spacing.medium)
    ) {
        BottomSheetTitle(title = stringResource(R.string.clipboard_bottomsheet_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = listOf(
                {
                    SettingOption(
                        text = clearClipboardString,
                        label = stringResource(R.string.clipboard_option_clear_clipboard_label),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        },
                        onClick = onClearClipboardSettingClick
                    )
                },
                {
                    SettingToggle(
                        text = stringResource(R.string.clipboard_option_copy_totp_code),
                        isChecked = state.isCopyTotpToClipboardEnabled.value(),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_key,
                                colors = PastelIconColors.Mfa
                            )
                        },
                        onClick = onCopyTotpSettingClick
                    )
                }
            )
        )
        Text(
            modifier = Modifier.padding(horizontal = 4.dp),
            text = stringResource(R.string.clipboard_option_copy_totp_code_hint),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview
@Composable
fun ClipboardBottomSheetContentsPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            ClipboardBottomSheetContents(
                state = ClipboardSettingsUIState(
                    isCopyTotpToClipboardEnabled = CopyTotpToClipboard.Enabled,
                    clearClipboardPreference = ClearClipboardPreference.Never
                ),
                onClearClipboardSettingClick = {},
                onCopyTotpSettingClick = {}
            )
        }
    }
}
