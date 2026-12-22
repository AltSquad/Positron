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

package proton.android.pass.composecomponents.impl.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import proton.android.pass.composecomponents.impl.R
import proton.android.pass.composecomponents.impl.buttons.CircleButton

@Composable
fun EmptyList(
    modifier: Modifier = Modifier,
    emptyListMessage: String,
    canCreate: Boolean,
    onCreateItemClick: (() -> Unit)? = null,
    onOpenWebsiteClick: (() -> Unit)? = null
) {
    val scheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.placeholder_bound_box),
            contentDescription = null
        )
        Spacer(modifier = Modifier.height(12.dp))
        if (canCreate) {
            Text(
                text = stringResource(R.string.empty_list_title),
                style = MaterialTheme.typography.headlineSmall,
                color = scheme.onSurface,
                textAlign = TextAlign.Center
            )
        }
        Text(
            text = emptyListMessage,
            style = MaterialTheme.typography.bodyMedium,
            color = scheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (canCreate && onCreateItemClick != null) {
                CircleButton(
                    contentPadding = ButtonDefaults.ContentPadding,
                    color = scheme.primary,
                    onClick = onCreateItemClick
                ) {
                    Text(
                        text = stringResource(R.string.empty_list_create_item_button),
                        style = MaterialTheme.typography.labelLarge,
                        color = scheme.onPrimary
                    )
                }
            }
            if (onOpenWebsiteClick != null) {
                CircleButton(
                    contentPadding = ButtonDefaults.ContentPadding,
                    color = scheme.secondaryContainer,
                    onClick = onOpenWebsiteClick
                ) {
                    Text(
                        text = stringResource(R.string.empty_list_open_extension),
                        style = MaterialTheme.typography.labelLarge,
                        color = scheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}
