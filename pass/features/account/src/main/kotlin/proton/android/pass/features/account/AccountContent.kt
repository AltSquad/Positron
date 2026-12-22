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

package proton.android.pass.features.account

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.brand.AltSquadFooter
import proton.android.pass.composecomponents.impl.buttons.UpgradeButton
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.topbar.iconbutton.BackArrowCircleIconButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Suppress("LongParameterList")
internal fun AccountContent(
    modifier: Modifier = Modifier,
    state: AccountUiState,
    onEvent: (AccountContentEvent) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.surface
                ),
                title = {
                    Text(
                        text = stringResource(R.string.account_title),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.W700
                        ),
                        color = colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    BackArrowCircleIconButton(
                        modifier = Modifier.padding(start = Spacing.mediumSmall, end = Spacing.small),
                        color = colorScheme.onSecondaryContainer,
                        backgroundColor = colorScheme.secondaryContainer,
                        onUpClick = { onEvent(AccountContentEvent.Back) }
                    )
                },
                actions = {
                    if (state.showUpgradeButton) {
                        UpgradeButton(
                            modifier = Modifier
                                .padding(end = Spacing.small)
                                .testTag(AccountContentTestTag.UPGRADE),
                            onUpgradeClick = {
                                onEvent(
                                    if (state.showAdminUpgrade) {
                                        AccountContentEvent.AdminUpgrade
                                    } else {
                                        AccountContentEvent.Upgrade
                                    }
                                )
                            }
                        )
                    }
                }
            )
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .padding(horizontal = Spacing.medium, vertical = Spacing.small),
            verticalArrangement = Arrangement.spacedBy(Spacing.medium)
        ) {
            AccountHeroCard(state = state)

            if (state.plan != PlanSection.Hide || state.showContactAdmin) {
                SubscriptionInfo(state = state)
            }

            AccountAndRecoveryInfo(
                state = state,
                onEvent = onEvent
            )

            val manageItems = buildList<@Composable () -> Unit> {
                if (state.showSubscriptionButton) {
                    add {
                        ManageSubscription(
                            modifier = Modifier.testTag(AccountContentTestTag.SUBSCRIPTION),
                            onSubscriptionClick = { onEvent(AccountContentEvent.Subscription) }
                        )
                    }
                }
                add {
                    ManageAccount(
                        onManageAccountClick = { onEvent(AccountContentEvent.ManageAccount) }
                    )
                }
            }
            ExpressiveSettingGroup(items = manageItems)

            if (state.userId != null && state.showExtraPasswordButton) {
                ExtraPassword(
                    userId = state.userId,
                    isExtraPasswordEnabled = state.isExtraPasswordEnabled,
                    onEvent = onEvent
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(Spacing.small)) {
                ExpressiveSettingGroup(
                    items = listOf(
                        {
                            SignOut(
                                onSignOutClick = {
                                    val userId = state.userId ?: return@SignOut
                                    onEvent(AccountContentEvent.SignOut(userId))
                                }
                            )
                        },
                        {
                            DeleteAccount(
                                onDeleteAccountClick = { onEvent(AccountContentEvent.DeleteAccount) }
                            )
                        }
                    )
                )
                Text(
                    modifier = Modifier.padding(horizontal = Spacing.medium),
                    text = stringResource(R.string.account_permanently_delete_warning),
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(Spacing.small))
            AltSquadFooter(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = Spacing.medium),
                showProtonAttribution = true
            )
        }
    }
}

@Composable
private fun AccountHeroCard(
    state: AccountUiState,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val email = state.email.orEmpty()
    val initial = email.firstOrNull()?.uppercaseChar()?.toString() ?: "P"

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = colorScheme.surfaceContainerLow
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.mediumLarge),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.medium)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(PastelIconColors.Login.container),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initial,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.W700
                    ),
                    color = PastelIconColors.Login.content
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = email.ifBlank { stringResource(R.string.account_title) },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.W600
                    ),
                    color = colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.small)
                ) {
                    if (state.plan is PlanSection.Data && state.plan.planName.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = colorScheme.secondaryContainer
                        ) {
                            Text(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                text = state.plan.planName,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.W600
                                ),
                                color = colorScheme.onSecondaryContainer
                            )
                        }
                    }
                    Text(
                        text = "Proton Account",
                        style = MaterialTheme.typography.labelSmall,
                        color = colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

object AccountContentTestTag {
    const val UPGRADE = "upgrade"
    const val SUBSCRIPTION = "subscription"
}
