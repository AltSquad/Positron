/*
 * Copyright (c) 2023-2026 Proton AG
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

package proton.android.pass.features.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.brand.PositronLogoMark
import proton.android.pass.composecomponents.impl.uievents.IsLoadingState

@Composable
internal fun EnterPinContent(
    modifier: Modifier = Modifier,
    state: EnterPinUiState,
    pin: String,
    onPinChanged: (String) -> Unit,
    onPinSubmit: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val isLoading = state is EnterPinUiState.Data && state.isLoadingState is IsLoadingState.Loading

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.large, vertical = Spacing.large),
            horizontalAlignment = CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(
                space = Spacing.mediumLarge,
                alignment = CenterVertically
            )
        ) {
            PositronLogoMark(
                size = 64.dp,
                useSurfaceBadge = true
            )

            Text(
                text = stringResource(R.string.enter_your_pin_code),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.W700
                ),
                color = colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            PinInput(
                state = state,
                pin = pin,
                onPinChanged = onPinChanged,
                onPinSubmit = onPinSubmit
            )

            val pinError = (state as? EnterPinUiState.Data)?.pinError?.value()
            if (pinError is PinError.PinIncorrect) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = colorScheme.errorContainer
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = Spacing.medium, vertical = Spacing.small),
                        text = pluralStringResource(
                            id = R.plurals.enter_your_pin_code_error,
                            count = pinError.remainingAttempts,
                            pinError.remainingAttempts
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = colorScheme.onErrorContainer,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                Spacer(
                    modifier = Modifier
                        .height(20.dp)
                        .fillMaxWidth()
                )
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .padding(bottom = Spacing.extraSmall),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ),
                enabled = !isLoading,
                onClick = onPinSubmit
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.5.dp,
                        color = colorScheme.onPrimary
                    )
                } else {
                    Text(
                        text = stringResource(R.string.unlock),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.W600
                        ),
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Preview
@Composable
internal fun EnterPinContentPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            EnterPinContent(
                state = EnterPinUiState.NotInitialised,
                pin = "",
                onPinChanged = {},
                onPinSubmit = {}
            )
        }
    }
}
