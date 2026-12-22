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

package proton.android.pass.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemedBooleanPreviewProvider
import proton.android.pass.composecomponents.impl.R.drawable.ic_unpin_angled
import proton.android.pass.composecomponents.impl.item.icon.ThreeDotsMenuButton
import proton.android.pass.composecomponents.impl.uievents.IsLoadingState
import me.proton.core.presentation.R as CoreR
import proton.android.pass.composecomponents.impl.R as CompR

@Composable
internal fun SelectionModeTopBar(
    modifier: Modifier = Modifier,
    selectionState: SelectionTopBarState,
    onEvent: (HomeUiEvent) -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.medium, vertical = Spacing.small),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.extraSmall, vertical = Spacing.extraSmall),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.small)
            ) {
                IconButton(onClick = { onEvent(HomeUiEvent.StopBulk) }) {
                    Icon(
                        painter = painterResource(CoreR.drawable.ic_arrow_back),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = selectionState.selectedItemCount.toString(),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            if (selectionState.isTrash) {
                TrashSelectionModeTopBar(selectionState = selectionState, onEvent = onEvent)
            } else {
                NonTrashSelectionModeTopBar(selectionState = selectionState, onEvent = onEvent)
            }
        }
    }
}

@Composable
private fun NonTrashSelectionModeTopBar(
    modifier: Modifier = Modifier,
    selectionState: SelectionTopBarState,
    onEvent: (HomeUiEvent) -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            modifier = Modifier.testTag(HomeContentTestTag.SELECTION_MOVE_TEST_TAG),
            enabled = selectionState.actionsEnabled,
            onClick = { onEvent(HomeUiEvent.MoveItemsActionClick) }
        ) {
            Icon(
                painter = painterResource(CoreR.drawable.ic_proton_folder_arrow_in),
                contentDescription = null,
                tint = if (selectionState.actionsEnabled) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        }
        IconButton(
            enabled = selectionState.actionsEnabled,
            onClick = { onEvent(HomeUiEvent.MoveToTrashItemsActionClick) }
        ) {
            Icon(
                painter = painterResource(CoreR.drawable.ic_proton_trash),
                contentDescription = null,
                tint = if (selectionState.actionsEnabled) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        }

        var showMenu by remember { mutableStateOf(false) }
        ThreeDotsMenuButton(
            enabled = selectionState.actionsEnabled,
            dotsColor = if (selectionState.actionsEnabled) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            },
            onClick = { showMenu = true }
        )
        DropdownMenu(
            expanded = showMenu && selectionState.selectedItemCount != 0,
            onDismissRequest = { showMenu = false },
            shape = RoundedCornerShape(16.dp),
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            PinDropDownMenuItem(
                enabled = selectionState.actionsEnabled,
                pinningState = selectionState.pinningState,
                onEvent = onEvent
            )
            if (selectionState.aliasState.areAllSelectedAliases) {
                AliasDropDownMenuItem(
                    enabled = selectionState.actionsEnabled,
                    aliasState = selectionState.aliasState,
                    onEvent = onEvent
                )
            }
        }
    }
}

@Composable
private fun AliasDropDownMenuItem(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    aliasState: AliasState,
    onEvent: (HomeUiEvent) -> Unit
) {
    val (text, icon) = if (aliasState.areAllSelectedDisabled) {
        Pair(stringResource(R.string.bulk_action_enable_alias), CoreR.drawable.ic_proton_alias)
    } else {
        Pair(stringResource(R.string.bulk_action_disable_alias), CompR.drawable.ic_alias_slash)
    }
    DropdownMenuItem(
        modifier = modifier,
        enabled = enabled,
        text = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = if (enabled) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        },
        trailingIcon = {
            if (aliasState.aliasLoadingState is IsLoadingState.Loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = if (enabled) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                    }
                )
            }
        },
        onClick = {
            val event = if (aliasState.areAllSelectedDisabled) {
                HomeUiEvent.EnableAliasItemsActionClick
            } else {
                HomeUiEvent.DisableAliasItemsActionClick
            }
            onEvent(event)
        }
    )
}

@Composable
private fun PinDropDownMenuItem(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    pinningState: PinningState,
    onEvent: (HomeUiEvent) -> Unit
) {
    val (text, icon) = if (pinningState.areAllSelectedPinned) {
        Pair(stringResource(R.string.bulk_action_unpin), ic_unpin_angled)
    } else {
        Pair(stringResource(R.string.bulk_action_pin), CompR.drawable.ic_pin_angled)
    }
    DropdownMenuItem(
        modifier = modifier,
        enabled = enabled,
        text = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = if (enabled) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        },
        trailingIcon = {
            if (pinningState.pinningLoadingState is IsLoadingState.Loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = if (enabled) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                    }
                )
            }
        },
        onClick = {
            val event = if (pinningState.areAllSelectedPinned) {
                HomeUiEvent.UnpinItemsActionClick
            } else {
                HomeUiEvent.PinItemsActionClick
            }
            onEvent(event)
        }
    )
}

@Composable
private fun TrashSelectionModeTopBar(
    modifier: Modifier = Modifier,
    selectionState: SelectionTopBarState,
    onEvent: (HomeUiEvent) -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            enabled = selectionState.actionsEnabled,
            onClick = { onEvent(HomeUiEvent.RestoreItemsActionClick) }
        ) {
            Icon(
                painter = painterResource(CoreR.drawable.ic_proton_clock_rotate_left),
                contentDescription = null,
                tint = if (selectionState.actionsEnabled) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        }
        IconButton(
            enabled = selectionState.actionsEnabled,
            onClick = { onEvent(HomeUiEvent.PermanentlyDeleteItemsActionClick) }
        ) {
            Icon(
                painter = painterResource(CoreR.drawable.ic_proton_trash_cross),
                contentDescription = null,
                tint = if (selectionState.actionsEnabled) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                }
            )
        }
    }
}

@Preview
@Composable
fun SelectionModeTopBarPreview(@PreviewParameter(ThemedBooleanPreviewProvider::class) input: Pair<Boolean, Boolean>) {
    PassTheme(isDark = input.first) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            SelectionModeTopBar(
                selectionState = SelectionTopBarState(
                    isTrash = input.second,
                    selectedItemCount = 2,
                    pinningState = PinningState(false, IsLoadingState.NotLoading),
                    aliasState = AliasState(
                        areAllSelectedAliases = false,
                        areAllSelectedDisabled = false,
                        aliasLoadingState = IsLoadingState.NotLoading
                    ),
                    actionsEnabled = true
                ),
                onEvent = {}
            )
        }
    }
}
