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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePairPreviewProvider
import proton.android.pass.composecomponents.impl.buttons.LoadingCircleButton
import proton.android.pass.composecomponents.impl.buttons.UpgradeButton
import proton.android.pass.composecomponents.impl.container.Circle
import proton.android.pass.features.vault.R

@Composable
fun CreateVaultBottomSheetTopBar(
    modifier: Modifier = Modifier,
    buttonText: String,
    isLoading: Boolean,
    isButtonEnabled: Boolean,
    showUpgradeButton: Boolean,
    onCloseClick: () -> Unit,
    onCreateClick: () -> Unit,
    onUpgradeClick: () -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.medium, vertical = Spacing.small),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Circle(
            backgroundColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            onClick = onCloseClick
        ) {
            Icon(
                painter = painterResource(me.proton.core.presentation.R.drawable.ic_proton_cross),
                contentDescription = stringResource(R.string.bottomsheet_close_icon_content_description),
                tint = MaterialTheme.colorScheme.onSurface
            )
        }

        if (showUpgradeButton) {
            UpgradeButton(
                modifier = Modifier.testTag(VaultSelectionTestTag.UPGRADE_BUTTON),
                onUpgradeClick = {
                    keyboardController?.hide()
                    onUpgradeClick()
                }
            )
        } else {
            val buttonColor = if (isButtonEnabled) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.surfaceContainerHigh
            }
            LoadingCircleButton(
                color = buttonColor,
                isLoading = isLoading,
                buttonEnabled = isButtonEnabled,
                text = {
                    Text(
                        text = buttonText,
                        color = if (isButtonEnabled) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                },
                onClick = {
                    keyboardController?.hide()
                    onCreateClick()
                }
            )
        }
    }
}

class ThemeCreateVaultTopBarPreviewProvider :
    ThemePairPreviewProvider<TopBarInput>(CreateVaultBottomSheetTopBarPreviewProvider())

@Preview
@Composable
fun CreateVaultBottomSheetTopBarPreview(
    @PreviewParameter(ThemeCreateVaultTopBarPreviewProvider::class) input: Pair<Boolean, TopBarInput>
) {
    PassTheme(isDark = input.first) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            CreateVaultBottomSheetTopBar(
                buttonText = stringResource(R.string.bottomsheet_create_vault_button),
                isLoading = input.second.isLoading,
                isButtonEnabled = true,
                showUpgradeButton = input.second.showUpgrade,
                onCloseClick = {},
                onCreateClick = {},
                onUpgradeClick = {}
            )
        }
    }
}
