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

package proton.android.pass.features.security.center.sentinel.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.R as CompR
import proton.android.pass.features.security.center.R
import proton.android.pass.features.security.center.sentinel.presentation.SecurityCenterSentinelState

@Composable
internal fun SecurityCenterSentinelBottomSheetContent(
    modifier: Modifier = Modifier,
    onUiEvent: (SecurityCenterSentinelUiEvent) -> Unit,
    state: SecurityCenterSentinelState
) = with(state) {
    val colorScheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = colorScheme.surfaceContainerLow)
            .padding(all = Spacing.large),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.medium)
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_proton_sentinel),
            contentDescription = null
        )

        Text(
            text = stringResource(id = R.string.security_center_sentinel_title),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold,
            color = colorScheme.onSurface
        )

        Text(
            text = stringResource(id = R.string.security_center_sentinel_subtitle),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.onSurfaceVariant
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(space = Spacing.small)
        ) {
            Button(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                enabled = !isLoadingState.value(),
                onClick = { primaryUiEvent?.let(onUiEvent) }
            ) {
                if (isLoadingState.value()) {
                    CircularProgressIndicator(
                        color = colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = stringResource(
                            if (isSentinelEnabled) {
                                R.string.security_center_sentinel_button_disable
                            } else {
                                R.string.security_center_sentinel_button_enable
                            }
                        )
                    )
                }
            }

            FilledTonalButton(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                onClick = { onUiEvent(SecurityCenterSentinelUiEvent.OnLearnMore) }
            ) {
                Text(text = stringResource(id = CompR.string.action_learn_more))
            }
        }
    }
}
