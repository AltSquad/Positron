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

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.container.InfoBanner
import proton.android.pass.composecomponents.impl.uievents.value
import proton.android.pass.domain.ShareColor
import proton.android.pass.domain.ShareIcon
import proton.android.pass.features.vault.R

@Composable
fun VaultContent(
    modifier: Modifier = Modifier,
    state: BaseVaultUiState,
    showUpgradeUi: Boolean,
    buttonText: String,
    onNameChange: (String) -> Unit,
    onColorChange: (ShareColor) -> Unit,
    onIconChange: (ShareIcon) -> Unit,
    onClose: () -> Unit,
    onButtonClick: () -> Unit,
    onUpgradeClick: () -> Unit
) {
    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            CreateVaultBottomSheetTopBar(
                showUpgradeButton = showUpgradeUi,
                buttonText = buttonText,
                isLoading = state.isLoading.value(),
                isButtonEnabled = showUpgradeUi || state.isCreateButtonEnabled.value(),
                onCloseClick = onClose,
                onCreateClick = onButtonClick,
                onUpgradeClick = onUpgradeClick
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = Spacing.medium, vertical = Spacing.mediumSmall)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(Spacing.mediumSmall)
        ) {
            AnimatedVisibility(visible = showUpgradeUi) {
                InfoBanner(
                    backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                    text = stringResource(R.string.bottomsheet_cannot_create_more_vaults)
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                VaultPreviewSection(
                    modifier = Modifier.padding(Spacing.medium),
                    state = state,
                    onNameChange = onNameChange
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                ColorSelectionSection(
                    modifier = Modifier.padding(horizontal = Spacing.medium, vertical = Spacing.small),
                    selected = state.color,
                    onColorSelected = onColorChange
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                IconSelectionSection(
                    modifier = Modifier.padding(horizontal = Spacing.medium, vertical = Spacing.small),
                    selected = state.icon,
                    onIconSelected = onIconChange
                )
            }
        }
    }
}
