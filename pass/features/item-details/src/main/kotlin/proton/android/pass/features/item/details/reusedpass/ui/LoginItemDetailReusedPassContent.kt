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

package proton.android.pass.features.item.details.reusedpass.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import proton.android.pass.common.api.None
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonuimodels.api.masks.TextMask
import proton.android.pass.composecomponents.impl.extension.toSmallResource
import proton.android.pass.composecomponents.impl.item.LoginRow
import proton.android.pass.composecomponents.impl.loading.Loading
import proton.android.pass.composecomponents.impl.topbar.BackArrowTopAppBar
import proton.android.pass.composecomponents.impl.uievents.IsLoadingState
import proton.android.pass.features.item.details.reusedpass.presentation.LoginItemDetailReusedPassState
import proton.android.pass.features.item.details.shared.navigation.ItemDetailsNavDestination

@Composable
internal fun LoginItemDetailReusedPassContent(
    modifier: Modifier = Modifier,
    onNavigated: (ItemDetailsNavDestination) -> Unit,
    state: LoginItemDetailReusedPassState
) = with(state) {
    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            BackArrowTopAppBar(
                onUpClick = { onNavigated(ItemDetailsNavDestination.CloseScreen) }
            )
        }
    ) { innerPaddingValues ->
        when (isLoadingState) {
            IsLoadingState.Loading -> {
                Loading(
                    modifier = Modifier
                        .padding(paddingValues = innerPaddingValues)
                        .fillMaxSize()
                )
            }
            IsLoadingState.NotLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(paddingValues = innerPaddingValues)
                        .padding(top = Spacing.medium)
                ) {
                    LoginItemDetailReusedPassHeader(
                        modifier = Modifier.padding(horizontal = Spacing.medium),
                        password = TextMask.TextBetweenFirstAndLastChar(input = password).masked
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(
                                start = Spacing.medium,
                                top = Spacing.large,
                                end = Spacing.medium
                            ),
                        verticalArrangement = Arrangement.spacedBy(space = 2.dp)
                    ) {
                        itemsIndexed(
                            items = duplicatedPasswordLoginItems,
                            key = { _, item -> item.key }
                        ) { index, itemUiModel ->
                            val topRadius = if (index == 0) 24.dp else 6.dp
                            val bottomRadius = if (index == duplicatedPasswordLoginItems.lastIndex) 24.dp else 6.dp
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(
                                    topStart = topRadius,
                                    topEnd = topRadius,
                                    bottomStart = bottomRadius,
                                    bottomEnd = bottomRadius
                                ),
                                color = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                LoginRow(
                                    modifier = Modifier
                                        .clickable {
                                            onNavigated(
                                                ItemDetailsNavDestination.ViewItem(
                                                    shareId = itemUiModel.shareId,
                                                    itemId = itemUiModel.id
                                                )
                                            )
                                        }
                                        .padding(horizontal = Spacing.medium, vertical = Spacing.small),
                                    item = itemUiModel,
                                    vaultIcon = getShareIcon(itemUiModel.shareId)?.toSmallResource(),
                                    canLoadExternalImages = canLoadExternalImages,
                                    titleSuffix = None
                                )
                            }
                        }
                    }
                }
            }
        }
    }

}
