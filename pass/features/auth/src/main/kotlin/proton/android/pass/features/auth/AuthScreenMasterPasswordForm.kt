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

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.persistentMapOf
import proton.android.pass.common.api.LoadingResult
import proton.android.pass.common.api.None
import proton.android.pass.common.api.Some
import proton.android.pass.common.api.some
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.form.ProtonStateTextField
import proton.android.pass.composecomponents.impl.form.ProtonTextFieldLabel
import proton.android.pass.composecomponents.impl.uievents.IsLoadingState
import me.proton.core.presentation.R as CoreR
import proton.android.pass.composecomponents.impl.R as CompR

@Composable
fun AuthScreenMasterPasswordForm(
    modifier: Modifier = Modifier,
    state: AuthStateContent,
    onEvent: (AuthUiEvent) -> Unit,
    onSubmit: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val (obfuscationMode, actionIcon, actionContent) = if (state.isPasswordVisible) {
        AuthUiContent(
            obfuscationMode = TextObfuscationMode.Visible,
            trailingIcon = CoreR.drawable.ic_proton_eye,
            trailingIconContentDescription = stringResource(R.string.auth_action_conceal_password)
        )
    } else {
        AuthUiContent(
            obfuscationMode = TextObfuscationMode.Hidden,
            trailingIcon = CoreR.drawable.ic_proton_eye_slash,
            trailingIconContentDescription = stringResource(R.string.auth_action_reveal_password)
        )
    }

    val errorMessage = when (state.passwordError.value()) {
        PasswordError.EmptyPassword -> stringResource(R.string.auth_error_empty_password)
        PasswordError.IncorrectPassword -> stringResource(R.string.auth_error_wrong_password_no_attempts)
        null -> ""
    }

    val isEditAllowed = !state.isLoadingState.value()

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.auth_unlock_app_title),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.W700
            ),
            color = colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(Spacing.small))

        if (state.accountSwitcherState.hasMultipleAccounts) {
            val subtitleText = when (state.showExtraPassword) {
                is LoadingResult.Error,
                LoadingResult.Loading -> ""

                is LoadingResult.Success -> if (state.showExtraPassword.data) {
                    stringResource(R.string.auth_unlock_app_extra_password_subtitle_account_switch)
                } else {
                    stringResource(R.string.auth_unlock_app_subtitle_account_switch)
                }
            }
            var isExpanded by remember { mutableStateOf(false) }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.small)
            ) {
                Text(
                    text = subtitleText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Box {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = colorScheme.surfaceContainerHigh,
                        onClick = { isExpanded = !isExpanded }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = Spacing.medium, vertical = Spacing.small),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(Spacing.small)
                        ) {
                            Text(
                                text = state.accountSwitcherState.accounts.values
                                    .firstOrNull(AccountItem::isPrimary)
                                    ?.email
                                    .orEmpty(),
                                style = MaterialTheme.typography.labelLarge,
                                color = colorScheme.onSurface
                            )
                            Icon(
                                modifier = Modifier.size(16.dp),
                                painter = painterResource(CompR.drawable.ic_chevron_tiny_down),
                                contentDescription = null,
                                tint = colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    DropdownMenu(
                        containerColor = colorScheme.surfaceContainerHigh,
                        shape = RoundedCornerShape(16.dp),
                        expanded = isExpanded,
                        onDismissRequest = { isExpanded = false }
                    ) {
                        state.accountSwitcherState.accounts.forEach { (userId, accountItem) ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = accountItem.email,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    onEvent(AuthUiEvent.OnAccountSwitch(userId))
                                    isExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        } else {
            if (state.address is Some && state.address.value.isNotBlank()) {
                val subtitleText = when (state.showExtraPassword) {
                    is LoadingResult.Error,
                    LoadingResult.Loading -> ""

                    is LoadingResult.Success -> if (state.showExtraPassword.data) {
                        stringResource(
                            R.string.auth_unlock_app_extra_password_subtitle,
                            state.address.value
                        )
                    } else {
                        stringResource(R.string.auth_unlock_app_subtitle, state.address.value)
                    }
                }
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = subtitleText,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(Spacing.large))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = colorScheme.surfaceContainerLow
        ) {
            ProtonStateTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = Spacing.mediumSmall,
                        top = Spacing.medium,
                        end = Spacing.extraSmall,
                        bottom = Spacing.medium
                    ),
                value = state.password,
                editable = isEditAllowed,
                keyboardOptions = KeyboardOptions(
                    autoCorrectEnabled = false,
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = if (isEditAllowed) {
                        colorScheme.onSurface
                    } else {
                        colorScheme.onSurface.copy(alpha = 0.38f)
                    }
                ),
                onChange = { onEvent(AuthUiEvent.OnPasswordUpdate(it)) },
                label = {
                    val labelText = when (state.showExtraPassword) {
                        is LoadingResult.Error,
                        LoadingResult.Loading -> ""

                        is LoadingResult.Success -> if (state.showExtraPassword.data) {
                            stringResource(R.string.auth_extra_password_label)
                        } else {
                            stringResource(R.string.auth_master_password_label)
                        }
                    }
                    ProtonTextFieldLabel(
                        text = labelText,
                        isError = state.passwordError.isNotEmpty()
                    )
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(CoreR.drawable.ic_proton_lock),
                        contentDescription = null,
                        tint = colorScheme.primary
                    )
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            onEvent(AuthUiEvent.OnTogglePasswordVisibility(!state.isPasswordVisible))
                        }
                    ) {
                        Icon(
                            painter = painterResource(actionIcon),
                            contentDescription = actionContent,
                            tint = colorScheme.onSurfaceVariant
                        )
                    }
                },
                isError = state.passwordError.isNotEmpty(),
                errorMessage = errorMessage,
                obfuscationMode = obfuscationMode,
                onKeyboardAction = onSubmit
            )
        }

        if (state.authMethod is Some && state.showPinOrBiometry) {
            val actionText = when (state.authMethod.value) {
                AuthMethod.Pin -> stringResource(R.string.auth_action_enter_pin_instead)
                AuthMethod.Fingerprint -> stringResource(R.string.auth_action_enter_fingerprint_instead)
            }
            val iconRes = when (state.authMethod.value) {
                AuthMethod.Pin -> CoreR.drawable.ic_proton_lock
                AuthMethod.Fingerprint -> CoreR.drawable.ic_proton_fingerprint
            }
            Spacer(modifier = Modifier.height(Spacing.mediumLarge))
            FilledTonalButton(
                shape = RoundedCornerShape(24.dp),
                onClick = { onEvent(AuthUiEvent.OnAuthAgainClick) }
            ) {
                Icon(
                    modifier = Modifier.size(18.dp),
                    painter = painterResource(iconRes),
                    contentDescription = null
                )
                Spacer(modifier = Modifier.size(Spacing.small))
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        if (state.remainingPasswordAttempts is Some) {
            val remainingAttemptsText = pluralStringResource(
                R.plurals.auth_attempts_remaining,
                state.remainingPasswordAttempts.value,
                state.remainingPasswordAttempts.value
            )

            Spacer(modifier = Modifier.height(Spacing.medium))
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = colorScheme.errorContainer
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = Spacing.medium, vertical = Spacing.small),
                    text = remainingAttemptsText,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelMedium,
                    color = colorScheme.onErrorContainer
                )
            }
        }
    }
}

private data class AuthUiContent(
    val obfuscationMode: TextObfuscationMode,
    @DrawableRes val trailingIcon: Int,
    val trailingIconContentDescription: String
)

@Preview
@Composable
fun AuthScreenMasterPasswordFormPreview(
    @PreviewParameter(ThemeMasterPasswordPreviewProvider::class) input: Pair<Boolean, MasterPasswordInput>
) {
    PassTheme(isDark = input.first) {
        Surface {
            AuthScreenMasterPasswordForm(
                state = AuthStateContent(
                    userId = None,
                    password = input.second.password,
                    address = "some@address.test".some(),
                    isLoadingState = IsLoadingState.NotLoading,
                    isPasswordVisible = input.second.isPasswordVisible,
                    remainingPasswordAttempts = input.second.remainingAttempts,
                    passwordError = input.second.passwordError,
                    authMethod = None,
                    showExtraPassword = LoadingResult.Success(input.second.hasExtraPassword),
                    showPinOrBiometry = true,
                    showLogout = true,
                    showBackNavigation = false,
                    accountSwitcherState = AccountSwitcherState(
                        accounts = persistentMapOf()
                    )
                ),
                onEvent = {},
                onSubmit = {}
            )
        }
    }
}
