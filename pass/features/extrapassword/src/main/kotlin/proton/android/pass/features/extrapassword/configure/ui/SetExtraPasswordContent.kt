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

package proton.android.pass.features.extrapassword.configure.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import proton.android.pass.common.api.Option
import proton.android.pass.common.api.Some
import proton.android.pass.commonui.api.RequestFocusLaunchedEffect
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.form.ProtonStateTextField
import proton.android.pass.composecomponents.impl.form.ProtonTextFieldPlaceHolder
import proton.android.pass.composecomponents.impl.topbar.iconbutton.CrossBackCircleIconButton
import proton.android.pass.features.extrapassword.R
import proton.android.pass.features.extrapassword.configure.navigation.SetExtraPasswordContentNavEvent
import proton.android.pass.features.extrapassword.configure.navigation.SetExtraPasswordContentNavEvent.OnExtraPasswordRepeatValueChangedNav
import proton.android.pass.features.extrapassword.configure.navigation.SetExtraPasswordContentNavEvent.Submit
import proton.android.pass.features.extrapassword.configure.presentation.SetExtraPasswordState
import proton.android.pass.features.extrapassword.configure.presentation.SetExtraPasswordValidationErrors
import proton.android.pass.features.extrapassword.configure.presentation.SetExtraPasswordValidationErrors.BlankPassword
import proton.android.pass.features.extrapassword.configure.presentation.SetExtraPasswordValidationErrors.MinimumLengthPassword
import proton.android.pass.features.extrapassword.configure.presentation.SetExtraPasswordValidationErrors.PasswordMismatch
import me.proton.core.presentation.R as CoreR

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SetExtraPasswordContent(
    modifier: Modifier = Modifier,
    formState: SetExtraPasswordState,
    validationError: Option<SetExtraPasswordValidationErrors>,
    onEvent: (SetExtraPasswordContentNavEvent) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface
                ),
                title = {},
                navigationIcon = {
                    CrossBackCircleIconButton(
                        modifier = Modifier.padding(start = 12.dp, top = Spacing.extraSmall, bottom = Spacing.extraSmall),
                        color = colorScheme.onSecondaryContainer,
                        backgroundColor = colorScheme.secondaryContainer,
                        onUpClick = { onEvent(SetExtraPasswordContentNavEvent.Back) }
                    )
                },
                actions = {
                    Button(
                        modifier = Modifier.padding(end = Spacing.medium),
                        shape = RoundedCornerShape(24.dp),
                        contentPadding = PaddingValues(horizontal = Spacing.mediumLarge, vertical = Spacing.small),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorScheme.primary,
                            contentColor = colorScheme.onPrimary
                        ),
                        onClick = { onEvent(Submit) }
                    ) {
                        Text(
                            text = stringResource(R.string.configure_extra_password_continue),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.W600
                            )
                        )
                    }
                }
            )
        }
    ) { padding ->
        val focusRequester = remember { FocusRequester() }
        RequestFocusLaunchedEffect(focusRequester, true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(horizontal = Spacing.medium, vertical = Spacing.small),
            verticalArrangement = Arrangement.spacedBy(Spacing.medium)
        ) {
            Text(
                text = stringResource(R.string.configure_extra_password_title),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.W700
                ),
                color = colorScheme.onSurface
            )

            var isPasswordConcealed: Boolean by remember { mutableStateOf(true) }
            var isRepeatPasswordConcealed: Boolean by remember { mutableStateOf(true) }
            val (isPasswordError, errorMessage) = when (validationError) {
                is Some -> when (validationError.value) {
                    BlankPassword ->
                        true to stringResource(R.string.configure_extra_password_cannot_be_blank)
                    MinimumLengthPassword ->
                        true to stringResource(R.string.configure_extra_password_password_too_short)
                    else -> false to ""
                }
                else -> false to ""
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = colorScheme.surfaceContainerLow
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.medium, vertical = Spacing.small),
                    verticalArrangement = Arrangement.spacedBy(Spacing.small)
                ) {
                    ProtonStateTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                        value = formState.password,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = colorScheme.onSurface
                        ),
                        isError = isPasswordError,
                        errorMessage = errorMessage,
                        obfuscationMode = if (isPasswordConcealed) {
                            TextObfuscationMode.Hidden
                        } else {
                            TextObfuscationMode.Visible
                        },
                        keyboardOptions = KeyboardOptions(
                            autoCorrectEnabled = false,
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Next
                        ),
                        placeholder = {
                            ProtonTextFieldPlaceHolder(
                                text = stringResource(R.string.configure_extra_password_enter_extra_password),
                                textStyle = MaterialTheme.typography.bodyLarge.copy(
                                    color = colorScheme.onSurfaceVariant
                                )
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { isPasswordConcealed = !isPasswordConcealed }
                            ) {
                                val icon = if (!isPasswordConcealed) {
                                    CoreR.drawable.ic_proton_eye
                                } else {
                                    CoreR.drawable.ic_proton_eye_slash
                                }
                                Icon(
                                    painter = painterResource(id = icon),
                                    contentDescription = null,
                                    tint = colorScheme.primary
                                )
                            }
                        },
                        moveToNextOnEnter = true,
                        onChange = { onEvent(SetExtraPasswordContentNavEvent.OnExtraPasswordValueChangedNav(it)) }
                    )

                    HorizontalDivider(color = colorScheme.outlineVariant.copy(alpha = 0.5f))

                    ProtonStateTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = formState.repeatPassword,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = colorScheme.onSurface
                        ),
                        isError = validationError is Some && validationError.value == PasswordMismatch,
                        errorMessage = stringResource(R.string.configure_extra_password_mismatch),
                        keyboardOptions = KeyboardOptions(
                            autoCorrectEnabled = false,
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        obfuscationMode = if (isRepeatPasswordConcealed) {
                            TextObfuscationMode.Hidden
                        } else {
                            TextObfuscationMode.Visible
                        },
                        placeholder = {
                            ProtonTextFieldPlaceHolder(
                                text = stringResource(R.string.configure_extra_password_repeat_extra_password),
                                textStyle = MaterialTheme.typography.bodyLarge.copy(
                                    color = colorScheme.onSurfaceVariant
                                )
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { isRepeatPasswordConcealed = !isRepeatPasswordConcealed }
                            ) {
                                val icon = if (!isRepeatPasswordConcealed) {
                                    CoreR.drawable.ic_proton_eye
                                } else {
                                    CoreR.drawable.ic_proton_eye_slash
                                }
                                Icon(
                                    painter = painterResource(id = icon),
                                    contentDescription = null,
                                    tint = colorScheme.primary
                                )
                            }
                        },
                        onChange = { onEvent(OnExtraPasswordRepeatValueChangedNav(it)) },
                        onKeyboardAction = { onEvent(Submit) }
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = colorScheme.surfaceContainerLow
            ) {
                Text(
                    modifier = Modifier.padding(Spacing.medium),
                    text = stringResource(R.string.configure_extra_password_description),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = colorScheme.errorContainer
            ) {
                Text(
                    modifier = Modifier.padding(Spacing.medium),
                    text = stringResource(R.string.configure_extra_password_warning),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.W500
                    ),
                    color = colorScheme.onErrorContainer
                )
            }
        }
    }
}
