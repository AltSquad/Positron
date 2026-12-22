/*
 * Copyright (c) 2024-2026 Proton AG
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

package proton.android.pass.features.home.drawer.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemedBooleanPreviewProvider
import proton.android.pass.composecomponents.impl.badge.CircledBadge
import proton.android.pass.composecomponents.impl.badge.OverlayBadge
import proton.android.pass.composecomponents.impl.buttons.PassSharingShareIcon
import proton.android.pass.composecomponents.impl.folders.ExpandCollapseIcon
import proton.android.pass.composecomponents.impl.icon.VaultIcon
import proton.android.pass.composecomponents.impl.item.icon.ThreeDotsMenuButton
import proton.android.pass.domain.items.ItemCategory
import proton.android.pass.features.home.R
import me.proton.core.presentation.R as CoreR
import proton.android.pass.composecomponents.impl.R as CompR

@Composable
internal fun HomeDrawerRow(
    modifier: Modifier = Modifier,
    @DrawableRes shareIconRes: Int,
    iconColor: Color,
    iconBackgroundColor: Color,
    name: String,
    itemsCount: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    membersCount: Int = 0,
    onShareClick: (() -> Unit)? = null,
    onMenuOptionsClick: (() -> Unit)? = null,
    foldersEnabled: Boolean = false,
    hasFolderContent: Boolean = false,
    showFolders: Boolean = false,
    onShowFoldersToggle: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.small, vertical = 2.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        color = if (isSelected) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            Color.Transparent
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = Spacing.small,
                    end = if (onMenuOptionsClick != null) 2.dp else Spacing.small,
                    top = Spacing.small,
                    bottom = Spacing.small
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when {
                hasFolderContent -> ExpandCollapseIcon(
                    expanded = showFolders,
                    onClick = { onShowFoldersToggle?.invoke() }
                )
                foldersEnabled -> Box(modifier = Modifier.size(32.dp))
            }

            OverlayBadge(
                isShown = isSelected,
                content = {
                    VaultIcon(
                        icon = shareIconRes,
                        iconColor = iconColor,
                        backgroundColor = iconBackgroundColor
                    )
                },
                badge = {
                    CircledBadge(
                        ratio = 0.75F,
                        icon = CoreR.drawable.ic_proton_checkmark,
                        iconColor = MaterialTheme.colorScheme.onPrimary,
                        backgroundColor = MaterialTheme.colorScheme.primary,
                        contentDescription = null
                    )
                }
            )

            Column(
                modifier = Modifier
                    .weight(weight = 1f)
                    .padding(start = Spacing.mediumSmall),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                    ),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = pluralStringResource(
                        R.plurals.vault_drawer_vaults_item_count,
                        itemsCount,
                        itemsCount
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }

            onShareClick?.let { onShare ->
                PassSharingShareIcon(
                    itemCategory = ItemCategory.Unknown,
                    shareSharedCount = membersCount,
                    onClick = onShare
                )
            }

            onMenuOptionsClick?.let { onMenu ->
                ThreeDotsMenuButton(
                    dotsColor = if (isSelected) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    onClick = onMenu
                )
            }
        }
    }
}

@[Preview Composable]
internal fun HomeDrawerRowEmptyFoldersPreview(
    @PreviewParameter(ThemedBooleanPreviewProvider::class) input: Pair<Boolean, Boolean>
) {
    val (isDark, isSelected) = input

    PassTheme(isDark = isDark) {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            HomeDrawerRow(
                shareIconRes = CompR.drawable.ic_brand_pass,
                iconColor = PastelIconColors.AllItems.content,
                iconBackgroundColor = PastelIconColors.AllItems.container,
                name = "Share name",
                itemsCount = 16,
                membersCount = 5,
                isSelected = isSelected,
                hasFolderContent = true,
                showFolders = true,
                onClick = {},
                onShareClick = {},
                onMenuOptionsClick = {}
            )
        }
    }
}
