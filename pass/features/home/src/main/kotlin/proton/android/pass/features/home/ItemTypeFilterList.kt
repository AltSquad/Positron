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
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.searchoptions.api.SearchFilterType
import proton.android.pass.searchoptions.api.SearchFilterType.Alias
import proton.android.pass.searchoptions.api.SearchFilterType.All
import proton.android.pass.searchoptions.api.SearchFilterType.CreditCard
import proton.android.pass.searchoptions.api.SearchFilterType.Custom
import proton.android.pass.searchoptions.api.SearchFilterType.Identity
import proton.android.pass.searchoptions.api.SearchFilterType.Login
import proton.android.pass.searchoptions.api.SearchFilterType.LoginMFA
import proton.android.pass.searchoptions.api.SearchFilterType.Note
import proton.android.pass.searchoptions.api.SearchFilterType.SharedByMe
import proton.android.pass.searchoptions.api.SearchFilterType.SharedWithMe
import me.proton.core.presentation.R as CoreR

@Composable
internal fun ItemTypeFilterList(
    modifier: Modifier = Modifier,
    selected: SearchFilterType,
    itemTypeCount: ItemTypeCount,
    onItemTypeClick: (SearchFilterType) -> Unit
) {
    Row(
        modifier = modifier
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(Spacing.small),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(Spacing.small))
        ItemTypeChip(All, selected == All, itemTypeCount.totalCount, onItemTypeClick)
        ItemTypeChip(Login, selected == Login, itemTypeCount.loginCount, onItemTypeClick)
        ItemTypeChip(Alias, selected == Alias, itemTypeCount.aliasCount, onItemTypeClick)
        ItemTypeChip(CreditCard, selected == CreditCard, itemTypeCount.creditCardCount, onItemTypeClick)
        ItemTypeChip(Note, selected == Note, itemTypeCount.noteCount, onItemTypeClick)
        ItemTypeChip(Identity, selected == Identity, itemTypeCount.identityCount, onItemTypeClick)
        ItemTypeChip(Custom, selected == Custom, itemTypeCount.customCount, onItemTypeClick)
        Spacer(modifier = Modifier.width(Spacing.small))
    }
}

@Composable
private fun ItemTypeChip(
    searchFilterType: SearchFilterType,
    isSelected: Boolean,
    count: Int,
    onItemTypeClick: (SearchFilterType) -> Unit
) {
    val filterIconRes = remember(searchFilterType) {
        when (searchFilterType) {
            All -> CoreR.drawable.ic_proton_list_bullets
            Login -> CoreR.drawable.ic_proton_user
            Alias -> CoreR.drawable.ic_proton_alias
            Note -> CoreR.drawable.ic_proton_file_lines
            CreditCard -> CoreR.drawable.ic_proton_credit_card
            Identity -> CoreR.drawable.ic_proton_card_identity
            Custom -> CoreR.drawable.ic_proton_wrench
            LoginMFA -> CoreR.drawable.ic_proton_lock
            SharedWithMe -> CoreR.drawable.ic_proton_user_arrow_left
            SharedByMe -> CoreR.drawable.ic_proton_user_arrow_right
        }
    }

    val filterText = remember(searchFilterType) {
        when (searchFilterType) {
            All -> R.string.item_type_filter_all
            Login -> R.string.item_type_filter_login
            Alias -> R.string.item_type_filter_alias
            Note -> R.string.item_type_filter_note
            CreditCard -> R.string.item_type_filter_credit_card
            Identity -> R.string.item_type_filter_identity
            Custom -> R.string.item_type_filter_custom_item
            LoginMFA -> R.string.item_type_filter_login_totp
            SharedWithMe -> R.string.item_type_filter_items_shared_with_me
            SharedByMe -> R.string.item_type_filter_items_shared_by_me
        }
    }

    FilterChip(
        selected = isSelected,
        onClick = { onItemTypeClick(searchFilterType) },
        shape = RoundedCornerShape(16.dp),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = isSelected,
            borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f),
            selectedBorderColor = MaterialTheme.colorScheme.primaryContainer
        ),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            iconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        leadingIcon = {
            Icon(
                modifier = Modifier.size(16.dp),
                painter = painterResource(id = filterIconRes),
                contentDescription = stringResource(R.string.item_type_filter_list_icon_content_description)
            )
        },
        label = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(id = filterText),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                    )
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (isSelected) {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerHigh
                            }
                        )
                        .padding(horizontal = 6.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$count",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
        }
    )
}

@[Preview Composable]
internal fun ItemTypeFilterListPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            ItemTypeFilterList(
                selected = Login,
                itemTypeCount = ItemTypeCount(
                    loginCount = 2,
                    aliasCount = 4,
                    noteCount = 1,
                    creditCardCount = 3,
                    identityCount = 2,
                    customCount = 1
                ),
                onItemTypeClick = {}
            )
        }
    }
}
