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

package proton.android.pass.features.migrate.confirmvault

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import me.proton.core.presentation.R as CoreR
import proton.android.pass.common.api.None
import proton.android.pass.common.api.Some
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.R as CompR
import proton.android.pass.composecomponents.impl.buttons.LoadingCircleButton
import proton.android.pass.composecomponents.impl.container.Circle
import proton.android.pass.composecomponents.impl.container.PassInfoWarningBanner
import proton.android.pass.domain.FolderId
import proton.android.pass.domain.ShareId
import proton.android.pass.features.migrate.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MigrateConfirmVaultContents(
    modifier: Modifier = Modifier,
    state: MigrateConfirmVaultUiState,
    onVaultSelected: (ShareId) -> Unit,
    onFolderSelected: (ShareId, FolderId) -> Unit,
    onClose: () -> Unit,
    onConfirm: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val hasSelection = state.selectedShareId is Some
    val folderSelected = state.selectedFolderId !is None

    val title = when (state.mode) {
        is MigrateMode.MigrateSelectedItems -> when {
            hasSelection && folderSelected -> pluralStringResource(
                R.plurals.migrate_item_to_folder_confirm_title_bottom_sheet,
                state.mode.number,
                state.mode.number
            )
            hasSelection -> pluralStringResource(
                R.plurals.migrate_item_confirm_title_bottom_sheet,
                state.mode.number,
                state.mode.number
            )
            else -> stringResource(R.string.migrate_select_vault_title)
        }

        MigrateMode.MigrateAll ->
            stringResource(R.string.migrate_select_destination_for_source_title, state.sourceName)

        MigrateMode.MoveFolder -> if (folderSelected) {
            stringResource(R.string.migrate_folder_to_folder_confirm_title_bottom_sheet)
        } else {
            stringResource(R.string.migrate_folder_confirm_title_bottom_sheet)
        }

        MigrateMode.MoveAllItemsInFolder ->
            stringResource(R.string.migrate_select_destination_for_source_title, state.sourceName)
    }

    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface
                ),
                title = {},
                navigationIcon = {
                    Circle(
                        modifier = Modifier.padding(Spacing.mediumSmall, Spacing.extraSmall),
                        backgroundColor = colorScheme.secondaryContainer,
                        onClick = onClose
                    ) {
                        Icon(
                            painter = painterResource(CoreR.drawable.ic_proton_cross),
                            contentDescription = stringResource(CompR.string.action_close),
                            tint = colorScheme.onSecondaryContainer
                        )
                    }
                },
                actions = {
                    LoadingCircleButton(
                        modifier = Modifier.padding(
                            horizontal = Spacing.mediumSmall,
                            vertical = Spacing.extraSmall
                        ),
                        color = if (hasSelection) {
                            colorScheme.primary
                        } else {
                            colorScheme.surfaceContainerHighest
                        },
                        isLoading = state.isLoading.value(),
                        buttonEnabled = hasSelection,
                        text = {
                            Text(
                                text = stringResource(R.string.migrate_item_confirm_confirm_button),
                                color = if (hasSelection) {
                                    colorScheme.onPrimary
                                } else {
                                    colorScheme.onSurfaceVariant
                                },
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        onClick = onConfirm
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Spacing.medium, vertical = Spacing.medium),
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            Column(
                modifier = Modifier.padding(horizontal = Spacing.medium),
                verticalArrangement = Arrangement.spacedBy(space = Spacing.small)
            ) {
                AnimatedVisibility(visible = state.showHistoryWarning) {
                    PassInfoWarningBanner(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        text = stringResource(id = R.string.migrate_item_warning_history),
                        backgroundColor = colorScheme.tertiaryContainer
                    )
                }

                AnimatedVisibility(visible = state.showSecureLinkWarning) {
                    PassInfoWarningBanner(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        text = stringResource(id = R.string.migrate_item_warning_secure_link),
                        backgroundColor = colorScheme.tertiaryContainer
                    )
                }
            }

            if (state.isLoadingVaults) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = colorScheme.primary)
                }
            } else {
                MigrateVaultSelectorContents(
                    modifier = Modifier.weight(1f),
                    vaults = state.vaultList,
                    folderIdToExpand = state.folderIdToExpand,
                    selectedShareId = state.selectedShareId,
                    selectedFolderId = state.selectedFolderId,
                    disabledFolderId = state.disabledFolderId,
                    disabledFolderItemCount = state.disabledFolderItemCount,
                    disabledFolderReasonOverride = if (state.mode is MigrateMode.MoveFolder) {
                        stringResource(id = R.string.migrate_disabled_folder_reason_same_location)
                    } else {
                        null
                    },
                    disabledDescendantFolderIds = state.disabledDescendantFolderIds,
                    disabledDescendantFolderReason = if (state.mode is MigrateMode.MoveFolder) {
                        stringResource(id = R.string.migrate_disabled_folder_reason_descendant)
                    } else {
                        null
                    },
                    limitExceededFolderIds = state.limitExceededFolderIds,
                    limitExceededFolderReason = if (state.mode is MigrateMode.MoveFolder) {
                        stringResource(id = R.string.migrate_disabled_folder_reason_limit_reached)
                    } else {
                        null
                    },
                    movingFolderId = state.movingFolderId,
                    movingFolderReason = stringResource(id = R.string.migrate_disabled_folder_reason_being_moved),
                    startWithVaultExpanded = state.mode is MigrateMode.MoveFolder,
                    onVaultSelected = onVaultSelected,
                    onFolderSelected = onFolderSelected
                )
            }
        }
    }
}

@[Preview Composable]
internal fun MigrateConfirmVaultContentsPreview(
    @PreviewParameter(ThemeMigrateConfirmVaultContentsPreviewProvider::class)
    input: Pair<Boolean, MigrateConfirmVaultUiState>
) {
    PassTheme(isDark = input.first) {
        Surface {
            MigrateConfirmVaultContents(
                state = input.second,
                onVaultSelected = {},
                onFolderSelected = { _, _ -> },
                onClose = {},
                onConfirm = {}
            )
        }
    }
}
