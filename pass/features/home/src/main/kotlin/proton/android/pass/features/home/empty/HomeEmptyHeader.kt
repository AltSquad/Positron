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

package proton.android.pass.features.home.empty

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.features.home.R
import proton.android.pass.searchoptions.api.SearchFilterType

@Composable
internal fun HomeEmptyHeader(
    modifier: Modifier = Modifier,
    filterType: SearchFilterType,
    canCreateItems: Boolean,
    isFolder: Boolean = false
) {
    val (title, desc) = remember(filterType, isFolder) {
        when (filterType) {
            SearchFilterType.All ->
                (if (isFolder) R.string.home_empty_folder_title else R.string.home_empty_vault_title) to
                    R.string.home_empty_vault_subtitle

            SearchFilterType.Login ->
                R.string.home_empty_vault_login_title to
                    R.string.home_empty_vault_login_subtitle

            SearchFilterType.LoginMFA ->
                R.string.home_empty_vault_logins_mfa_title to
                    R.string.home_empty_vault_logins_mfa_subtitle

            SearchFilterType.Alias ->
                R.string.home_empty_vault_aliases_title to
                    R.string.home_empty_vault_aliases_subtitle

            SearchFilterType.Note ->
                R.string.home_empty_vault_notes_title to
                    R.string.home_empty_vault_notes_subtitle

            SearchFilterType.CreditCard ->
                R.string.home_empty_vault_cc_title to
                    R.string.home_empty_vault_cc_subtitle

            SearchFilterType.Identity ->
                R.string.home_empty_vault_identity_title to
                    R.string.home_empty_vault_identity_subtitle

            SearchFilterType.Custom ->
                R.string.home_empty_vault_custom_item_title to
                    R.string.home_empty_vault_custom_item_subtitle

            SearchFilterType.SharedWithMe -> {
                R.string.home_empty_shared_items_title to R.string.home_empty_shared_items_with_me_subtitle
            }

            SearchFilterType.SharedByMe -> {
                R.string.home_empty_shared_items_title to R.string.home_empty_shared_items_by_me_subtitle
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(space = Spacing.small)
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(title),
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )

        if (canCreateItems) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(desc),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@[Preview Composable]
internal fun HomeEmptyHeaderPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            HomeEmptyHeader(
                filterType = SearchFilterType.All,
                canCreateItems = true
            )
        }
    }
}
