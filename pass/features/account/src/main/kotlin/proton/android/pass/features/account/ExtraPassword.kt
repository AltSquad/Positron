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

package proton.android.pass.features.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemedBooleanPreviewProvider
import proton.android.pass.composecomponents.impl.setting.ColorSettingOption
import proton.android.pass.domain.UserId
import me.proton.core.presentation.R as CoreR
import proton.android.pass.composecomponents.impl.R as CompR

@Composable
internal fun ExtraPassword(
    modifier: Modifier = Modifier,
    userId: UserId,
    isExtraPasswordEnabled: Boolean,
    onEvent: (AccountContentEvent) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(Spacing.small)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = colorScheme.surfaceContainerLow
        ) {
            if (isExtraPasswordEnabled) {
                ColorSettingOption(
                    text = stringResource(R.string.account_settings_list_item_extra_password_header),
                    textColor = colorScheme.onSurface,
                    iconBgColor = PastelIconColors.Security.container,
                    icon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(CompR.drawable.ic_three_dots_vertical_24),
                            contentDescription = stringResource(id = CompR.string.action_content_description_menu),
                            tint = PastelIconColors.Security.content
                        )
                    },
                    subtitle = {
                        Text(
                            text = stringResource(R.string.account_settings_list_item_extra_password_active),
                            style = MaterialTheme.typography.labelMedium,
                            color = colorScheme.primary
                        )
                    },
                    onClick = { onEvent(AccountContentEvent.ExtraPasswordOptions(userId)) }
                )
            } else {
                ColorSettingOption(
                    innerModifier = Modifier.padding(vertical = Spacing.extraSmall),
                    text = stringResource(R.string.account_settings_list_item_extra_password_header_set),
                    textColor = colorScheme.onSurface,
                    iconBgColor = PastelIconColors.Security.container,
                    icon = {
                        Icon(
                            painter = painterResource(CoreR.drawable.ic_proton_lock),
                            contentDescription = null,
                            tint = PastelIconColors.Security.content
                        )
                    },
                    onClick = { onEvent(AccountContentEvent.SetExtraPassword) }
                )
            }
        }

        Text(
            modifier = Modifier.padding(horizontal = Spacing.medium),
            text = stringResource(R.string.account_settings_list_item_extra_password_description),
            style = MaterialTheme.typography.bodySmall,
            color = colorScheme.onSurfaceVariant
        )
    }
}

@Preview
@Composable
fun ExtraPasswordPreview(@PreviewParameter(ThemedBooleanPreviewProvider::class) input: Pair<Boolean, Boolean>) {
    PassTheme(isDark = input.first) {
        Surface {
            ExtraPassword(isExtraPasswordEnabled = input.second, userId = UserId(""), onEvent = {})
        }
    }
}
