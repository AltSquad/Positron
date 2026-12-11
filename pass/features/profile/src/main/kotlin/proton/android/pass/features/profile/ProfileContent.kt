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

package proton.android.pass.features.profile

import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import me.proton.core.compose.theme.ProtonTheme
import me.proton.core.compose.theme.defaultSmallWeak
import proton.android.pass.autofill.api.AutofillStatus
import proton.android.pass.autofill.api.AutofillSupportedStatus
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import androidx.compose.ui.draw.clip
import me.proton.core.presentation.R as CoreR
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.container.roundedContainerNorm
import proton.android.pass.composecomponents.impl.text.Text
import proton.android.pass.composecomponents.impl.topbar.PassExtendedTopBar
import proton.android.pass.features.profile.accountswitcher.AccountSwitcherList

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun ProfileContent(
    modifier: Modifier = Modifier,
    state: ProfileUiState,
    onEvent: (ProfileUiEvent) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }
    var showAppearanceSheet by remember { mutableStateOf(false) }
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Scaffold(
            modifier = Modifier.statusBarsPadding(),
            containerColor = MaterialTheme.colorScheme.surface,
            topBar = {
                PassExtendedTopBar(
                    modifier = Modifier.padding(top = Spacing.medium),
                    title = stringResource(R.string.profile_screen_title),
                    actions = {
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { showAppearanceSheet = true },
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    painter = painterResource(CoreR.drawable.ic_proton_magic_proton_wand),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                androidx.compose.material3.Text(
                                    text = stringResource(R.string.profile_appearance_title),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(padding)
                    .padding(top = Spacing.medium)
            ) {
                if (state.accounts.isNotEmpty()) {
                    Text(
                        modifier = Modifier.padding(horizontal = Spacing.medium),
                        text = stringResource(R.string.profile_option_account),
                        style = ProtonTheme.typography.defaultSmallWeak
                    )
                    Column(
                        modifier = Modifier
                            .padding(Spacing.medium)
                            .roundedContainerNorm()
                    ) {
                        AccountSwitcherList(
                            isExpanded = isExpanded,
                            accountItemList = state.accounts,
                            onExpandedChange = { isExpanded = it },
                            onEvent = {
                                onEvent(it)
                                isExpanded = false
                            }
                        )
                        if (state.canDisplaySignInToAnotherDeviceSection) {
                            SignInToAnotherDeviceSection()
                        }
                    }
                }

                DataStorage(
                    modifier = Modifier
                        .padding(horizontal = Spacing.medium)
                        .padding(bottom = Spacing.medium),
                    state = state.dataStorageState,
                    onClick = { onEvent(ProfileUiEvent.OnStorageFullClick(it)) }
                )

                ItemSummary(
                    modifier = Modifier
                        .padding(bottom = Spacing.medium),
                    itemSummaryUiState = state.itemSummaryUiState,
                    onEvent = onEvent
                )

                Column(
                    modifier = Modifier.padding(all = Spacing.medium),
                    verticalArrangement = Arrangement.spacedBy(Spacing.medium)
                ) {
                    AppLockSection(
                        appLockSectionState = state.appLockSectionState,
                        onEvent = onEvent
                    )
                    if (state.autofillStatus is AutofillSupportedStatus.Supported) {
                        AutofillProfileSection(
                            isChecked = state.autofillStatus.status is AutofillStatus.EnabledByOurService,
                            onClick = { onEvent(ProfileUiEvent.OnAutofillClicked(it)) }
                        )
                    }

                    if (state.canCreateAlias) {
                        ProfileAliasesSection(
                            onclick = { onEvent(ProfileUiEvent.OnAliasesClicked) }
                        )
                    }

                    PasswordHistorySection(
                        onclick = { onEvent(ProfileUiEvent.OnGeneratedPasswordsClicked) }
                    )

                    if (state.passkeySupport is ProfilePasskeySupportSection.Show) {
                        PasskeyProfileSection(
                            support = state.passkeySupport
                        )
                    }

                    ProfileSecureLinksSection(
                        shouldShowPlusIcon = state.secureLinksLocked,
                        secureLinksCount = state.secureLinksCount,
                        onClick = { onEvent(ProfileUiEvent.OnSecureLinksClicked) }
                    )

                    Column(
                        modifier = Modifier.roundedContainerNorm()
                    ) {
                        SettingOption(
                            text = stringResource(R.string.profile_appearance_title),
                            label = stringResource(R.string.profile_appearance_subtitle),
                            leadingIcon = {
                                PastelMenuIcon(
                                    iconRes = CoreR.drawable.ic_proton_magic_proton_wand,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            },
                            onClick = { showAppearanceSheet = true }
                        )
                    }

                    AccountProfileSection(
                        planInfo = state.accountType,
                        onSettingsClick = { onEvent(ProfileUiEvent.OnSettingsClick) }
                    )

                    HelpCenterProfileSection(
                        onAutofillTroubleshootingClick = {
                            onEvent(ProfileUiEvent.OnAutofillTroubleshootingClick)
                        },
                        onFeedbackClick = { onEvent(ProfileUiEvent.OnFeedbackClick) },
                        onImportExportClick = { onEvent(ProfileUiEvent.OnImportExportClick) },
                        onTutorialClick = { onEvent(ProfileUiEvent.OnTutorialClick) }
                    )

                    SpreadTheWordSection(
                        onTellAFriendClick = { onEvent(ProfileUiEvent.OnTellAFriendClick) },
                        onRateAppClick = { onEvent(ProfileUiEvent.OnRateAppClick) }
                    )

                    Box(
                        modifier = Modifier
                            .combinedClickable(
                                onClick = { onEvent(ProfileUiEvent.OnCopyAppVersionClick) },
                                onLongClick = { onEvent(ProfileUiEvent.OnAppVersionLongClick) }
                            )
                            .fillMaxWidth()
                            .padding(all = Spacing.large),
                        contentAlignment = Alignment.Center
                    ) {
                        Text.CaptionWeak(state.appVersion)
                    }
                }
            }
        }
        Scrim(
            onDismiss = { },
            visible = isExpanded
        )
        if (showAppearanceSheet) {
            AppearanceBottomSheetDialog(
                onDismiss = { showAppearanceSheet = false }
            )
        }
    }
}


@Composable
fun Scrim(onDismiss: () -> Unit, visible: Boolean) {
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = TweenSpec(),
        label = "scrim"
    )
    val dismissModifier = if (visible) {
        Modifier.pointerInput(Unit) { detectTapGestures { onDismiss() } }
    } else {
        Modifier
    }
    val color = PassTheme.colors.backdrop
    Canvas(
        Modifier
            .fillMaxSize()
            .then(dismissModifier)
    ) {
        drawRect(color = color, alpha = alpha)
    }
}

