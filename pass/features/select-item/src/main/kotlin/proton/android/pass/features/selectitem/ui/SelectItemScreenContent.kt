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

package proton.android.pass.features.selectitem.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.paging.compose.LazyPagingItems
import proton.android.pass.common.api.None
import proton.android.pass.common.api.Some
import proton.android.pass.commonui.api.HomeListItem
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.buttons.TransparentTextButton
import proton.android.pass.composecomponents.impl.pinning.PinCarousel
import proton.android.pass.composecomponents.impl.topbar.iconbutton.BackArrowCircleIconButton
import proton.android.pass.features.selectitem.R
import proton.android.pass.features.selectitem.navigation.SelectItemNavigation
import me.proton.core.presentation.R as CoreR
import proton.android.pass.composecomponents.impl.R as CompR

@Suppress("ComplexMethod")
@Composable
internal fun SelectItemScreenContent(
    modifier: Modifier = Modifier,
    uiState: SelectItemUiState,
    pagingItems: LazyPagingItems<HomeListItem>,
    onEvent: (SelectItemEvent) -> Unit,
    onNavigate: (SelectItemNavigation) -> Unit
) {
    val verticalScroll = rememberLazyListState()
    var showFab by remember { mutableStateOf(true) }

    LaunchedEffect(verticalScroll) {
        var prev = 0
        snapshotFlow { verticalScroll.firstVisibleItemIndex }
            .collect {
                showFab = it <= prev
                prev = it
            }
    }

    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = MaterialTheme.colorScheme.surface,
        floatingActionButton = {
            if (uiState.listUiState.displayCreateButton) {
                AnimatedVisibility(
                    visible = showFab,
                    enter = fadeIn() + scaleIn(),
                    exit = fadeOut() + scaleOut()
                ) {
                    FloatingActionButton(
                        shape = RoundedCornerShape(18.dp),
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        onClick = {
                            if (!uiState.listUiState.hasVaults) {
                                onEvent(SelectItemEvent.NoVaultsAvailable)
                            } else if (uiState.listUiState.accountSwitchState.hasMultipleAccounts) {
                                onNavigate(SelectItemNavigation.SelectAccount)
                            } else {
                                onNavigate(SelectItemNavigation.AddItem)
                            }
                        }
                    ) {
                        Icon(
                            painter = painterResource(CoreR.drawable.ic_proton_plus),
                            contentDescription = null
                        )
                    }
                }
            }
        },
        topBar = {
            if (uiState.listUiState.isPasswordCredentialCreation) {
                BackArrowCircleIconButton(
                    modifier = Modifier.padding(all = Spacing.medium),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                    onUpClick = { onNavigate(SelectItemNavigation.Cancel) }
                )
            } else {
                val placeholder = if (uiState.pinningUiState.inPinningMode && uiState.pinningUiState.showPinning) {
                    R.string.topbar_search_pinned_items
                } else {
                    when (uiState.searchUiState.searchInMode) {
                        SearchInMode.AllVaults -> R.string.topbar_search_query
                        SearchInMode.OldestVaults -> R.string.topbar_search_query_oldest_vaults
                        SearchInMode.Uninitialized -> R.string.topbar_search_query_uninitialized
                    }
                }.let { placeholderResId -> stringResource(id = placeholderResId) }

                SelectItemSearchDock(
                    placeholderText = placeholder,
                    searchQuery = uiState.searchUiState.searchQuery,
                    inSearchMode = uiState.searchUiState.inSearchMode,
                    onSearchQueryChange = { onEvent(SelectItemEvent.SearchQueryChange(it)) },
                    onEnterSearch = { onEvent(SelectItemEvent.EnterSearch) },
                    onBackClick = {
                        when {
                            uiState.searchUiState.inSearchMode -> {
                                onEvent(SelectItemEvent.StopSearching)
                            }

                            uiState.pinningUiState.inPinningMode -> {
                                onEvent(SelectItemEvent.StopPinningMode)
                            }

                            else -> {
                                onNavigate(SelectItemNavigation.Cancel)
                            }
                        }
                    }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding)
        ) {
            if (uiState.listUiState.isPasswordCredentialCreation) {
                SelectPasswordCredential(
                    onSelectAccountClick = { onNavigate(SelectItemNavigation.SelectAccount) }
                )
            } else {
                with(uiState.listUiState.accountSwitchState) {
                    if (hasMultipleAccounts) {
                        var isExpanded by remember { mutableStateOf(false) }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Spacing.small),
                            horizontalArrangement = Arrangement.Start
                        ) {
                            val selectedAccountText =
                                accountList.find { it.userId == selectedAccount.value() }?.email
                                    ?: stringResource(R.string.all_accounts_item, accountList.size)

                            TransparentTextButton(
                                text = selectedAccountText,
                                color = MaterialTheme.colorScheme.onSurface,
                                suffixIcon = CompR.drawable.ic_chevron_tiny_down,
                                onClick = { isExpanded = !isExpanded }
                            )
                            DropdownMenu(
                                expanded = isExpanded,
                                offset = DpOffset(x = Spacing.medium, y = 0.dp),
                                shape = RoundedCornerShape(16.dp),
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                onDismissRequest = { isExpanded = false }
                            ) {
                                if (selectedAccount is Some) {
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = stringResource(
                                                    R.string.all_accounts_item,
                                                    accountList.size
                                                ),
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        },
                                        onClick = {
                                            isExpanded = false
                                            onEvent(SelectItemEvent.SwitchAccount(None))
                                        }
                                    )
                                }
                                accountList.filterNot { it.userId == selectedAccount.value() }
                                    .forEach { account ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = account.email,
                                                    style = MaterialTheme.typography.bodyLarge,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            },
                                            onClick = {
                                                isExpanded = false
                                                onEvent(SelectItemEvent.SwitchAccount(Some(account.userId)))
                                            }
                                        )
                                    }
                            }
                        }
                    }
                }

                if (uiState.shouldShowCarousel()) {
                    PinCarousel(
                        modifier = Modifier.height(48.dp),
                        list = uiState.pinningUiState.unFilteredItems,
                        canLoadExternalImages = uiState.listUiState.canLoadExternalImages,
                        onItemClick = {
                            onEvent(SelectItemEvent.ItemClicked(it, false))
                        },
                        onSeeAllClick = { onEvent(SelectItemEvent.SeeAllPinned) }
                    )

                    if (uiState.pinningUiState.unFilteredItems.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(Spacing.medium))
                    }
                }

                SelectItemList(
                    uiState = uiState,
                    pagingItems = pagingItems,
                    scrollState = verticalScroll,
                    onScrolledToTop = { onEvent(SelectItemEvent.ScrolledToTop) },
                    onItemOptionsClicked = { onEvent(SelectItemEvent.ItemOptionsClicked(it)) },
                    onItemClicked = { item, isLongClick ->
                        onEvent(SelectItemEvent.ItemClicked(item, isLongClick))
                    },
                    onNavigate = onNavigate,
                    onEvent = onEvent
                )
            }
        }
    }
}

@Composable
private fun SelectItemSearchDock(
    placeholderText: String,
    searchQuery: String,
    inSearchMode: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onEnterSearch: () -> Unit,
    onBackClick: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(inSearchMode) {
        if (inSearchMode) {
            focusRequester.requestFocus()
        } else {
            focusManager.clearFocus()
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.medium, vertical = Spacing.mediumSmall)
            .heightIn(min = 56.dp),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
        ) {
            BackArrowCircleIconButton(
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                onUpClick = onBackClick
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(enabled = !inSearchMode) { onEnterSearch() }
                    .padding(horizontal = Spacing.small, vertical = 10.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (inSearchMode) {
                    BasicTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                        decorationBox = { innerTextField ->
                            Box(contentAlignment = Alignment.CenterStart) {
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        text = placeholderText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                innerTextField()
                            }
                        }
                    )
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.small)
                    ) {
                        Icon(
                            modifier = Modifier.size(18.dp),
                            painter = painterResource(CoreR.drawable.ic_proton_magnifier),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = placeholderText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { onSearchQueryChange("") }) {
                    Icon(
                        modifier = Modifier.size(20.dp),
                        painter = painterResource(CoreR.drawable.ic_proton_cross),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
