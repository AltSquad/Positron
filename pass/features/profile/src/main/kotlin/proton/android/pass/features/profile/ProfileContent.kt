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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.autofill.api.AutofillStatus
import proton.android.pass.autofill.api.AutofillSupportedStatus
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.brand.AltSquadFooter
import proton.android.pass.composecomponents.impl.brand.PositronBrandLockup
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.topbar.PassExtendedTopBar
import proton.android.pass.features.profile.accountswitcher.AccountListItem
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
    val colorScheme = MaterialTheme.colorScheme
    val primaryAccount = remember(state.accounts) {
        state.accounts.filterIsInstance<AccountListItem.Primary>().firstOrNull()
    }

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.statusBarsPadding(),
            containerColor = colorScheme.surface,
            topBar = {
                PassExtendedTopBar(
                    modifier = Modifier.padding(top = Spacing.medium),
                    title = stringResource(R.string.profile_screen_title)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .background(colorScheme.surface)
                    .padding(padding)
                    .padding(top = Spacing.small),
                verticalArrangement = Arrangement.spacedBy(Spacing.medium)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.medium),
                    shape = RoundedCornerShape(28.dp),
                    color = colorScheme.surfaceContainerLow
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PositronBrandLockup(
                            logoSize = 40.dp,
                            showTagline = false
                        )
                        Text(
                            text = stringResource(R.string.profile_positron_about_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = colorScheme.onSurfaceVariant
                        )
                    }
                }

                Column(modifier = Modifier.padding(horizontal = Spacing.medium)) {
                    ExpressiveSectionTitle(text = stringResource(R.string.profile_option_account))
                    val accountItems = buildList<@Composable () -> Unit> {
                        if (state.accounts.isNotEmpty()) {
                            add {
                                AccountSwitcherList(
                                    isExpanded = isExpanded,
                                    accountItemList = state.accounts,
                                    onExpandedChange = { isExpanded = it },
                                    onEvent = {
                                        onEvent(it)
                                        isExpanded = false
                                    }
                                )
                            }
                            if (state.canDisplaySignInToAnotherDeviceSection) {
                                add {
                                    SignInToAnotherDeviceSection()
                                }
                            }
                        }
                        if (primaryAccount != null) {
                            add {
                                SettingOption(
                                    text = stringResource(R.string.profile_account_manage_extra_password),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_user_circle,
                                            colors = PastelIconColors.Identity
                                        )
                                    },
                                    onClick = {
                                        onEvent(
                                            AccountSwitchEvent.OnManageAccount(
                                                userId = primaryAccount.accountItem.userId,
                                                email = primaryAccount.accountItem.email.orEmpty(),
                                                isPrimary = true
                                            )
                                        )
                                    }
                                )
                            }
                        }
                        add {
                            SettingOption(
                                text = stringResource(R.string.profile_account_add_proton),
                                leadingIcon = {
                                    PastelMenuIcon(
                                        iconRes = CoreR.drawable.ic_proton_user_plus,
                                        colors = PastelIconColors.Login
                                    )
                                },
                                onClick = { onEvent(AccountSwitchEvent.OnAddAccount) }
                            )
                        }
                        if (primaryAccount != null) {
                            add {
                                SettingOption(
                                    text = stringResource(R.string.profile_account_sign_out_action),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_arrow_out_from_rectangle,
                                            colors = PastelIconColors.Trash
                                        )
                                    },
                                    onClick = {
                                        onEvent(
                                            AccountSwitchEvent.OnSignOut(
                                                primaryAccount.accountItem.userId
                                            )
                                        )
                                    }
                                )
                            }
                        }
                    }
                    ExpressiveSettingGroup(
                        containerColor = colorScheme.surfaceContainerLow,
                        items = accountItems
                    )
                }

                DataStorage(
                    modifier = Modifier.padding(horizontal = Spacing.medium),
                    state = state.dataStorageState,
                    onClick = { onEvent(ProfileUiEvent.OnStorageFullClick(it)) }
                )

                ItemSummary(
                    itemSummaryUiState = state.itemSummaryUiState,
                    onEvent = onEvent
                )

                Column(
                    modifier = Modifier.padding(horizontal = Spacing.medium),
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

                    Column {
                        ExpressiveSectionTitle(
                            text = stringResource(R.string.profile_quick_actions_title)
                        )
                        val workspaceItems = buildList<@Composable () -> Unit> {
                            add {
                                SettingOption(
                                    text = stringResource(R.string.profile_quick_vaults),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_folders_filled,
                                            colors = PastelIconColors.AllItems
                                        )
                                    },
                                    onClick = { onEvent(ProfileUiEvent.OnVaultsClick) }
                                )
                            }
                            add {
                                SettingOption(
                                    text = stringResource(R.string.profile_quick_sync),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_arrows_rotate,
                                            colors = PastelIconColors.Mfa
                                        )
                                    },
                                    onClick = { onEvent(ProfileUiEvent.OnSyncClick) }
                                )
                            }
                            if (state.canCreateAlias) {
                                add {
                                    SettingOption(
                                        text = stringResource(R.string.profile_option_alias_management),
                                        leadingIcon = {
                                            PastelMenuIcon(
                                                iconRes = CoreR.drawable.ic_proton_alias,
                                                colors = PastelIconColors.Alias
                                            )
                                        },
                                        onClick = { onEvent(ProfileUiEvent.OnAliasesClicked) }
                                    )
                                }
                            }
                            add {
                                SettingOption(
                                    text = stringResource(R.string.profile_option_generated_passwords),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_key,
                                            colors = PastelIconColors.Password
                                        )
                                    },
                                    onClick = { onEvent(ProfileUiEvent.OnGeneratedPasswordsClicked) }
                                )
                            }
                        }
                        ExpressiveSettingGroup(
                            containerColor = colorScheme.surfaceContainerLow,
                            items = workspaceItems
                        )
                    }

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

                    ExpressiveSettingGroup(
                        containerColor = colorScheme.surfaceContainerLow,
                        items = listOf(
                            {
                                SettingOption(
                                    text = stringResource(R.string.profile_appearance_title),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_magic_proton_wand,
                                            colors = PastelIconColors.Appearance
                                        )
                                    },
                                    onClick = { showAppearanceSheet = true }
                                )
                            },
                            {
                                SettingOption(
                                    text = stringResource(R.string.profile_option_settings),
                                    leadingIcon = {
                                        PastelMenuIcon(
                                            iconRes = CoreR.drawable.ic_proton_cog_wheel,
                                            colors = PastelIconColors.Settings
                                        )
                                    },
                                    onClick = { onEvent(ProfileUiEvent.OnSettingsClick) }
                                )
                            }
                        )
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

                    AltSquadFooter(
                        modifier = Modifier.fillMaxWidth(),
                        showProtonAttribution = true
                    )

                    Box(
                        modifier = Modifier
                            .combinedClickable(
                                onClick = { onEvent(ProfileUiEvent.OnCopyAppVersionClick) },
                                onLongClick = { onEvent(ProfileUiEvent.OnAppVersionLongClick) }
                            )
                            .fillMaxWidth()
                            .padding(vertical = Spacing.medium),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.appVersion,
                            style = MaterialTheme.typography.bodySmall,
                            color = colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(Spacing.large))
                }
            }
        }
        Scrim(
            onDismiss = { isExpanded = false },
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
