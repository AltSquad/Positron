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

package proton.android.pass.features.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import me.proton.core.devicemigration.presentation.settings.SignInToAnotherDeviceItem
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption

@Composable
internal fun SignInToAnotherDeviceSection(modifier: Modifier = Modifier) {
    SignInToAnotherDeviceItem(
        content = { label, onClick ->
            SettingOption(
                modifier = modifier,
                text = label,
                onClick = onClick,
                leadingIcon = {
                    PastelMenuIcon(
                        iconRes = CoreR.drawable.ic_proton_qr_code,
                        colors = PastelIconColors.Mfa
                    )
                }
            )
        }
    )
}
