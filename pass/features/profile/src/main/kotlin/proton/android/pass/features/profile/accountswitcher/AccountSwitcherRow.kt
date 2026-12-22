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

package proton.android.pass.features.profile.accountswitcher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import me.proton.core.util.kotlin.takeIfNotBlank
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.R as CompR
import proton.android.pass.composecomponents.impl.badge.CircledBadge
import proton.android.pass.composecomponents.impl.badge.OverlayBadge
import proton.android.pass.composecomponents.impl.container.CircleTextIcon
import proton.android.pass.domain.UserId
import proton.android.pass.domain.account.AccountState
import proton.android.pass.features.profile.AccountSwitchEvent
import proton.android.pass.features.profile.PlanInfo
import proton.android.pass.features.profile.R
import proton.android.pass.features.profile.accountswitcher.MenuOption.ManageAccount
import proton.android.pass.features.profile.accountswitcher.MenuOption.Remove
import proton.android.pass.features.profile.accountswitcher.MenuOption.SignIn
import proton.android.pass.features.profile.accountswitcher.MenuOption.SignOut

@Composable
fun AccountSwitcherRow(
    modifier: Modifier = Modifier,
    isCollapsed: Boolean = false,
    extraOffset: Boolean,
    accountListItem: AccountListItem,
    onEvent: (AccountSwitchEvent) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Row(
        modifier = modifier.padding(vertical = Spacing.small),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.medium)
    ) {
        OverlayBadge(
            modifier = Modifier.padding(start = Spacing.medium),
            isShown = accountListItem.accountItem.planInfo != PlanInfo.Hide,
            badge = {
                when (accountListItem.accountItem.planInfo) {
                    is PlanInfo.Unlimited -> CircledBadge(
                        icon = CompR.drawable.account_unlimited_indicator,
                        iconColor = colorScheme.onPrimaryContainer,
                        backgroundColor = colorScheme.primaryContainer,
                        contentDescription = null
                    )

                    PlanInfo.Hide -> Unit
                }
            }
        ) {
            CircleTextIcon(
                text = accountListItem.accountItem.initials,
                backgroundColor = colorScheme.primary,
                textColor = colorScheme.onPrimary,
                shape = RoundedCornerShape(14.dp)
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            val isDisabled = accountListItem.accountItem.state == AccountState.Disabled
            Text(
                text = accountListItem.accountItem.name,
                style = MaterialTheme.typography.bodyLarge,
                color = if (isDisabled) {
                    colorScheme.onSurface.copy(alpha = 0.38f)
                } else {
                    colorScheme.onSurface
                }
            )
            accountListItem.accountItem.email?.takeIfNotBlank()?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isDisabled) {
                        colorScheme.onSurface.copy(alpha = 0.38f)
                    } else {
                        colorScheme.onSurfaceVariant
                    }
                )
            }
        }
        if (isCollapsed) {
            Icon(
                modifier = Modifier.padding(end = Spacing.medium),
                painter = painterResource(CompR.drawable.ic_chevron_tiny_down),
                contentDescription = null,
                tint = colorScheme.onSurfaceVariant
            )
        } else {
            var expanded by remember { mutableStateOf(false) }
            if (accountListItem is AccountListItem.Primary) {
                Icon(
                    painter = painterResource(CompR.drawable.ic_checkmark),
                    contentDescription = null,
                    tint = colorScheme.primary
                )
            }
            Box {
                IconButton(
                    modifier = Modifier.testTag(AccountSwitcherTestTag.ROW_OPTIONS),
                    onClick = { expanded = true }
                ) {
                    Icon(
                        painter = painterResource(CompR.drawable.ic_three_dots_vertical_24),
                        contentDescription = null,
                        tint = colorScheme.onSurfaceVariant
                    )
                }
                DropdownMenu(
                    shape = RoundedCornerShape(16.dp),
                    containerColor = colorScheme.surfaceContainerHighest,
                    expanded = expanded,
                    offset = DpOffset(0.dp, if (extraOffset) 80.dp else 40.dp),
                    onDismissRequest = { expanded = false }
                ) {
                    val list = when (accountListItem) {
                        is AccountListItem.Primary,
                        is AccountListItem.Ready -> listOf(ManageAccount, SignOut, Remove)

                        is AccountListItem.Disabled -> listOf(SignIn, Remove)
                    }
                    list.forEach {
                        when (it) {
                            ManageAccount ->
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.account_switcher_manage_account)) },
                                    leadingIcon = {
                                        Icon(
                                            painter = painterResource(CoreR.drawable.ic_proton_cog_wheel),
                                            contentDescription = null
                                        )
                                    },
                                    onClick = {
                                        expanded = false
                                        onEvent(
                                            AccountSwitchEvent.OnManageAccount(
                                                userId = accountListItem.accountItem.userId,
                                                email = accountListItem.accountItem.email.orEmpty(),
                                                isPrimary = accountListItem is AccountListItem.Primary
                                            )
                                        )
                                    }
                                )

                            SignOut ->
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.account_switcher_sign_out)) },
                                    leadingIcon = {
                                        Icon(
                                            painter = painterResource(CoreR.drawable.ic_proton_arrow_out_from_rectangle),
                                            contentDescription = null
                                        )
                                    },
                                    onClick = {
                                        expanded = false
                                        onEvent(AccountSwitchEvent.OnSignOut(accountListItem.accountItem.userId))
                                    }
                                )

                            SignIn ->
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.account_switcher_sign_in)) },
                                    leadingIcon = {
                                        Icon(
                                            painter = painterResource(CoreR.drawable.ic_proton_arrow_in_to_rectangle),
                                            contentDescription = null
                                        )
                                    },
                                    onClick = {
                                        expanded = false
                                        onEvent(AccountSwitchEvent.OnSignIn(accountListItem.accountItem.userId))
                                    }
                                )

                            Remove ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = stringResource(R.string.account_switcher_remove),
                                            color = colorScheme.error
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            painter = painterResource(CoreR.drawable.ic_remove_account),
                                            contentDescription = null,
                                            tint = colorScheme.error
                                        )
                                    },
                                    onClick = {
                                        expanded = false
                                        onEvent(AccountSwitchEvent.OnRemoveAccount(accountListItem.accountItem.userId))
                                    }
                                )
                        }
                    }
                }
            }
        }
    }
}

private enum class MenuOption {
    ManageAccount,
    SignOut,
    SignIn,
    Remove
}

@Preview
@Composable
fun AccountSwitcherRowPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            AccountSwitcherRow(
                isCollapsed = false,
                extraOffset = false,
                accountListItem = AccountListItem.Primary(
                    accountItem = AccountItem(
                        userId = UserId("1"),
                        name = "Username",
                        email = "email@proton.me",
                        state = AccountState.Ready,
                        initials = "U",
                        planInfo = PlanInfo.Hide
                    )
                ),
                onEvent = {}
            )
        }
    }
}

object AccountSwitcherTestTag {
    const val COLLAPSED_ROW = "accountSwitcherCollapsedRow"
    const val ROW_OPTIONS = "accountSwitcherRowOptions"
}
