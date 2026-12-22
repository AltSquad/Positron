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

package proton.android.pass.features.vault.organise

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTopBarBackButtonType
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.buttons.LoadingCircleButton
import proton.android.pass.composecomponents.impl.extension.toColor
import proton.android.pass.composecomponents.impl.extension.toResource
import proton.android.pass.composecomponents.impl.topbar.PassExtendedTopBar
import proton.android.pass.domain.ShareId
import proton.android.pass.features.vault.R
import proton.android.pass.composecomponents.impl.R as CompR

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OrganiseVaultsContent(
    modifier: Modifier = Modifier,
    state: OrganiseVaultsUIState,
    onClose: () -> Unit,
    onConfirm: () -> Unit,
    onVisibilityChange: (ShareId, Boolean) -> Unit
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding(),
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            PassExtendedTopBar(
                backButton = PassTopBarBackButtonType.Cross,
                title = stringResource(R.string.organise_vaults_title),
                onUpClick = onClose,
                actions = {
                    val enabled = state.areTherePendingChanges && !state.isSubmitLoading.value()
                    LoadingCircleButton(
                        modifier = Modifier.padding(vertical = Spacing.small),
                        isLoading = state.isSubmitLoading.value(),
                        buttonEnabled = enabled,
                        color = if (enabled) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerHigh
                        },
                        text = {
                            Text(
                                text = stringResource(id = CompR.string.action_confirm),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = if (enabled) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        },
                        onClick = onConfirm
                    )
                }
            )
        }
    ) { contentPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.surface)
                .padding(contentPadding),
            contentPadding = PaddingValues(horizontal = Spacing.medium, vertical = Spacing.small)
        ) {
            if (state.visibleVaults.isNotEmpty()) {
                stickyHeader(key = "visible_vaults") {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(horizontal = Spacing.extraSmall, vertical = Spacing.small),
                        text = stringResource(R.string.organise_vaults_visible_title),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            itemsIndexed(
                items = state.visibleVaults,
                key = { _, vault -> vault.vault.shareId.id },
                itemContent = { index, (vault, itemCount) ->
                    OrganiseVaultsRow(
                        modifier = Modifier.animateItem(),
                        shape = groupedCardShape(index, state.visibleVaults.size),
                        shareId = vault.shareId,
                        shareIconRes = vault.icon.toResource(),
                        iconColor = vault.color.toColor(),
                        iconBackgroundColor = vault.color.toColor(isBackground = true),
                        name = vault.name,
                        itemsCount = itemCount.toInt(),
                        isSelected = true,
                        onClick = onVisibilityChange
                    )
                    if (index < state.visibleVaults.size - 1) {
                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }
            )
            if (state.hiddenVaults.isNotEmpty()) {
                stickyHeader(key = "hidden_vaults") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(horizontal = Spacing.extraSmall)
                            .padding(top = Spacing.large, bottom = Spacing.small),
                        verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
                    ) {
                        Text(
                            text = stringResource(R.string.organise_vaults_hidden_title),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = stringResource(R.string.organise_vaults_hidden_description),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            itemsIndexed(
                items = state.hiddenVaults,
                key = { _, vault -> vault.vault.shareId.id },
                itemContent = { index, (vault, itemCount) ->
                    OrganiseVaultsRow(
                        modifier = Modifier.animateItem(),
                        shape = groupedCardShape(index, state.hiddenVaults.size),
                        shareId = vault.shareId,
                        shareIconRes = vault.icon.toResource(),
                        iconColor = vault.color.toColor(),
                        iconBackgroundColor = vault.color.toColor(isBackground = true),
                        name = vault.name,
                        itemsCount = itemCount.toInt(),
                        isSelected = false,
                        onClick = onVisibilityChange
                    )
                    if (index < state.hiddenVaults.size - 1) {
                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }
            )

            item {
                Spacer(
                    modifier = Modifier
                        .height(Spacing.medium)
                        .windowInsetsPadding(WindowInsets.navigationBars)
                )
            }
        }
    }
}

private fun groupedCardShape(index: Int, count: Int): Shape = when {
    count <= 1 -> RoundedCornerShape(24.dp)
    index == 0 -> RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 6.dp, bottomEnd = 6.dp)
    index == count - 1 -> RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp, bottomStart = 24.dp, bottomEnd = 24.dp)
    else -> RoundedCornerShape(6.dp)
}
