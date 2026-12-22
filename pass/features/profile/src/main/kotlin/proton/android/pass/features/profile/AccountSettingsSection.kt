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

package proton.android.pass.features.profile

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption

@Composable
internal fun AccountProfileSection(
    modifier: Modifier = Modifier,
    planInfo: PlanInfo,
    onSettingsClick: () -> Unit
) {
    ExpressiveSettingGroup(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        items = listOf(
            {
                SettingOption(
                    text = stringResource(R.string.profile_option_settings),
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_cog_wheel,
                            colors = PastelIconColors.Settings
                        )
                    },
                    onClick = onSettingsClick
                )
            }
        )
    )
}

object AccountProfileSectionTestTag {
    const val ACCOUNT_SETTINGS = "accountSetting"
}

@Preview
@Composable
internal fun AccountSettingsSectionPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            AccountProfileSection(
                planInfo = PlanInfo.Hide,
                onSettingsClick = {}
            )
        }
    }
}
