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

package proton.android.pass.features.sync.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.R as CompR
import proton.android.pass.composecomponents.impl.loading.ProgressWithLabel
import proton.android.pass.composecomponents.impl.setting.ExpressiveRowContainer
import proton.android.pass.composecomponents.impl.setting.ExpressiveSegmentedDefaults
import proton.android.pass.features.sync.R
import proton.android.pass.features.sync.presentation.SyncDialogState

@Composable
internal fun SyncDialogContent(
    modifier: Modifier = Modifier,
    state: SyncDialogState,
    onUiEvent: (SyncDialogUiEvent) -> Unit
) = with(state) {
    val colorScheme = MaterialTheme.colorScheme
    AlertDialog(
        modifier = modifier
            .wrapContentHeight()
            .heightIn(max = LocalConfiguration.current.screenHeightDp.dp * ALERT_DIALOG_HEIGHT_FRACTION),
        onDismissRequest = {},
        shape = RoundedCornerShape(28.dp),
        containerColor = colorScheme.surfaceContainerHigh,
        title = {
            val titlesResId = when {
                canRetry -> R.string.sync_dialog_title_error
                hasSyncFailed -> R.string.sync_dialog_title_partial_error
                hasSyncFinished -> R.string.sync_dialog_title_success
                isIndexing -> R.string.sync_dialog_title_indexing
                isInserting -> R.string.sync_dialog_title_inserting
                else -> R.string.sync_dialog_title
            }

            Text(
                text = stringResource(id = titlesResId),
                style = MaterialTheme.typography.headlineSmall,
                color = colorScheme.onSurface
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Spacing.mediumSmall),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val subtitleResId = when {
                    canRetry -> R.string.sync_dialog_subtitle_error
                    hasSyncFailed -> R.string.sync_dialog_subtitle_partial_error
                    hasSyncFinished -> R.string.sync_dialog_subtitle_success
                    isIndexing -> R.string.sync_dialog_subtitle_indexing
                    isInserting -> R.string.sync_dialog_subtitle_inserting
                    else -> R.string.sync_dialog_subtitle
                }

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(id = subtitleResId),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )

                AnimatedVisibility(visible = isFolderRepair && !hasSyncFinished) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = colorScheme.tertiaryContainer
                    ) {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            text = stringResource(R.string.sync_dialog_folder_repair_message),
                            style = MaterialTheme.typography.bodySmall,
                            color = colorScheme.onTertiaryContainer
                        )
                    }
                }

                when {
                    isInserting -> {
                        Spacer(modifier = Modifier.height(Spacing.small))
                        CircularProgressIndicator(color = colorScheme.primary)
                    }

                    isIndexing -> {
                        Spacer(modifier = Modifier.height(Spacing.small))
                        ProgressWithLabel(
                            label = stringResource(R.string.sync_dialog_subtitle_indexing)
                        )
                    }

                    else -> {
                        val entries = syncItemsMap.entries.toList()
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(ExpressiveSegmentedDefaults.Gap)
                        ) {
                            itemsIndexed(
                                items = entries,
                                key = { _, dialogSyncItemMap -> dialogSyncItemMap.key.id }
                            ) { index, dialogSyncItemMap ->
                                ExpressiveRowContainer(
                                    index = index,
                                    count = entries.size,
                                    containerColor = colorScheme.surfaceContainerLow
                                ) {
                                    with(dialogSyncItemMap.value) {
                                        SyncDialogVaultRow(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                            name = vaultName,
                                            itemCurrent = currentDownloadedItemsCount,
                                            itemTotal = totalDownloadedItemsCount,
                                            color = vaultColor,
                                            icon = vaultIcon,
                                            hasVaultSyncFailed = hasSyncFailed,
                                            hasSyncFinished = hasSyncFinished
                                        )
                                    }
                                }
                            }
                        }
                        AnimatedVisibility(visible = hasSyncSucceeded && hasInvalidGroupShares) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = colorScheme.tertiaryContainer
                            ) {
                                Text(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    text = stringResource(R.string.sync_dialog_invalid_group_shares_warning),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            AnimatedVisibility(visible = canRetry) {
                SyncDialogButton(
                    textResId = CompR.string.action_retry,
                    onClick = { onUiEvent(SyncDialogUiEvent.OnRetrySync) }
                )
            }

            AnimatedVisibility(visible = hasSyncFailed && !canRetry) {
                SyncDialogButton(
                    textResId = CompR.string.action_continue,
                    onClick = { onUiEvent(SyncDialogUiEvent.OnCompleteSync) }
                )
            }

            AnimatedVisibility(visible = hasSyncFinished && !hasSyncFailed) {
                SyncDialogButton(
                    textResId = CompR.string.action_continue,
                    onClick = { onUiEvent(SyncDialogUiEvent.OnCompleteSync) }
                )
            }
        },
        dismissButton = {
            AnimatedVisibility(visible = canRetry) {
                SyncDialogButton(
                    textResId = CompR.string.action_not_now,
                    onClick = { onUiEvent(SyncDialogUiEvent.OnCloseSync) }
                )
            }
        }
    )
}

private const val ALERT_DIALOG_HEIGHT_FRACTION = 0.9f

@Preview
@Composable
internal fun SyncDialogContentPreview(
    @PreviewParameter(SyncDialogContentPreviewProvider::class) state: SyncDialogState
) {
    PassTheme {
        Surface {
            SyncDialogContent(
                state = state,
                onUiEvent = {}
            )
        }
    }
}
