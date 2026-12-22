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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import proton.android.pass.common.api.getOrNull
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.brand.AltSquadFooter
import proton.android.pass.composecomponents.impl.topbar.iconbutton.BackArrowCircleIconButton
import me.proton.core.presentation.R as CoreR

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthContent(
    modifier: Modifier = Modifier,
    state: AuthStateContent,
    canLogout: Boolean,
    onEvent: (AuthUiEvent) -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val colorScheme = MaterialTheme.colorScheme

    val onSubmit = {
        keyboardController?.hide()
        val hasExtraPassword = state.showExtraPassword.getOrNull() ?: false
        onEvent(AuthUiEvent.OnPasswordSubmit(hasExtraPassword))
    }

    val isLoading = state.isLoadingState.value()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            TopAppBar(
                modifier = Modifier.fillMaxWidth(),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface
                ),
                title = {},
                navigationIcon = {
                    if (state.showBackNavigation) {
                        BackArrowCircleIconButton(
                            modifier = Modifier.padding(Spacing.mediumSmall, Spacing.extraSmall),
                            color = colorScheme.onSecondaryContainer,
                            backgroundColor = colorScheme.secondaryContainer,
                            onUpClick = { onEvent(AuthUiEvent.OnNavigateBack) }
                        )
                    }
                },
                actions = {
                    if (canLogout && state.showLogout) {
                        FilledTonalIconButton(
                            modifier = Modifier.padding(end = Spacing.small),
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = colorScheme.surfaceContainerHigh,
                                contentColor = colorScheme.onSurface
                            ),
                            onClick = { onEvent(AuthUiEvent.OnSignOut) }
                        ) {
                            Icon(
                                painter = painterResource(CoreR.drawable.ic_proton_arrow_out_from_rectangle),
                                contentDescription = stringResource(CoreR.string.presentation_menu_item_title_sign_out)
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = Spacing.mediumLarge)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = Spacing.medium),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AuthScreenHeader(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                AuthScreenMasterPasswordForm(
                    state = state,
                    onEvent = onEvent,
                    onSubmit = onSubmit
                )
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ),
                enabled = !isLoading,
                onClick = onSubmit
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.5.dp,
                        color = colorScheme.onPrimary
                    )
                } else {
                    Text(
                        text = stringResource(R.string.auth_unlock_button),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.W600
                        )
                    )
                }
            }

            AltSquadFooter(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = Spacing.mediumSmall, bottom = Spacing.medium),
                showProtonAttribution = true
            )
        }
    }
}
