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

package proton.android.pass.features.security.center.home.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.icon.PassPlusIcon
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.topbar.PassExtendedTopBar
import proton.android.pass.domain.features.PaidFeature
import proton.android.pass.features.security.center.R
import proton.android.pass.features.security.center.home.presentation.SecurityCenterHomeDarkWebMonitoring
import proton.android.pass.features.security.center.home.presentation.SecurityCenterHomeState
import proton.android.pass.features.security.center.shared.ui.rows.SecurityCenterCounterRow
import proton.android.pass.features.security.center.shared.ui.rows.SecurityCenterCounterRowModel
import proton.android.pass.features.security.center.shared.ui.rows.SecurityCenterRowLayout
import proton.android.pass.features.security.center.shared.ui.rows.SecurityCenterToggleRow

@Composable
internal fun SecurityCenterHomeContent(
    modifier: Modifier = Modifier,
    onUiEvent: (SecurityCenterHomeUiEvent) -> Unit,
    state: SecurityCenterHomeState
) = with(state) {
    val colorScheme = MaterialTheme.colorScheme
    Scaffold(
        modifier = modifier.statusBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            PassExtendedTopBar(
                modifier = Modifier.padding(top = Spacing.medium),
                title = stringResource(R.string.security_center_home_top_bar_title)
            )
        }
    ) { innerPaddingValues ->
        Column(
            modifier = Modifier
                .background(colorScheme.surface)
                .padding(paddingValues = innerPaddingValues)
                .padding(horizontal = Spacing.medium)
                .padding(top = Spacing.small)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(space = Spacing.medium)
        ) {
            SecurityScoreHeroCard(state = state)

            SecurityCenterHomeDarkWebMonitoringSection(
                darkWebMonitoring = darkWebMonitoring,
                onUiEvent = onUiEvent
            )

            ExpressiveSettingGroup(
                containerColor = colorScheme.surfaceContainerLow,
                items = listOf {
                    if (isSentinelPaidFeature) {
                        SecurityCenterRowLayout(
                            title = stringResource(id = R.string.security_center_home_row_sentinel_title),
                            subtitle = stringResource(id = R.string.security_center_home_row_sentinel_subtitle),
                            accentBackgroundColor = colorScheme.primaryContainer.copy(alpha = 0.4f),
                            isClickable = true,
                            trailingContent = { PassPlusIcon() },
                            onClick = {
                                if (isSentinelUpsellDirect) {
                                    onUiEvent(SecurityCenterHomeUiEvent.OnUpsell(PaidFeature.SentinelFree))
                                } else {
                                    onUiEvent(SecurityCenterHomeUiEvent.OnShowSentinelBottomSheet)
                                }
                            }
                        )
                    } else {
                        SecurityCenterToggleRow(
                            title = stringResource(id = R.string.security_center_home_row_sentinel_title),
                            subtitle = stringResource(id = R.string.security_center_home_row_sentinel_subtitle),
                            isChecked = isSentinelEnabled,
                            onClick = { onUiEvent(SecurityCenterHomeUiEvent.OnShowSentinelBottomSheet) }
                        )
                    }
                }
            )

            Column {
                ExpressiveSectionTitle(
                    text = stringResource(id = R.string.security_center_home_section_password_health)
                )
                ExpressiveSettingGroup(
                    containerColor = colorScheme.surfaceContainerLow,
                    items = listOf(
                        {
                            SecurityCenterCounterRow(
                                model = SecurityCenterCounterRowModel.Indicator(
                                    title = stringResource(id = R.string.security_center_home_row_insecure_passwords_title),
                                    subtitle = stringResource(
                                        id = R.string.security_center_home_row_insecure_passwords_subtitle
                                    ),
                                    count = insecurePasswordsCount
                                ),
                                onClick = { onUiEvent(SecurityCenterHomeUiEvent.OnShowWeakPasswords) }
                            )
                        },
                        {
                            if (isReusedPasswordsPaidFeature) {
                                SecurityCenterRowLayout(
                                    title = stringResource(id = R.string.security_center_home_row_reused_passwords_title),
                                    subtitle = stringResource(
                                        id = R.string.security_center_home_row_reused_passwords_subtitle
                                    ),
                                    accentBackgroundColor = colorScheme.primaryContainer.copy(alpha = 0.4f),
                                    isClickable = true,
                                    trailingContent = { PassPlusIcon() },
                                    onClick = {
                                        onUiEvent(SecurityCenterHomeUiEvent.OnUpsell(PaidFeature.ReusedPasswords))
                                    }
                                )
                            } else {
                                SecurityCenterCounterRow(
                                    model = SecurityCenterCounterRowModel.Indicator(
                                        title = stringResource(
                                            id = R.string.security_center_home_row_reused_passwords_title
                                        ),
                                        subtitle = stringResource(
                                            id = R.string.security_center_home_row_reused_passwords_subtitle
                                        ),
                                        count = reusedPasswordsCount
                                    ),
                                    onClick = { onUiEvent(SecurityCenterHomeUiEvent.OnShowReusedPasswords) }
                                )
                            }
                        },
                        {
                            if (isCompromisedPasswordsPaidFeature) {
                                SecurityCenterRowLayout(
                                    title = stringResource(
                                        id = R.string.security_center_home_row_compromised_passwords_title
                                    ),
                                    subtitle = stringResource(
                                        id = R.string.security_center_home_row_compromised_passwords_subtitle
                                    ),
                                    accentBackgroundColor = colorScheme.primaryContainer.copy(alpha = 0.4f),
                                    isClickable = true,
                                    trailingContent = { PassPlusIcon() },
                                    onClick = {
                                        onUiEvent(
                                            SecurityCenterHomeUiEvent.OnUpsell(PaidFeature.CompromisedPasswords)
                                        )
                                    }
                                )
                            } else {
                                SecurityCenterCounterRow(
                                    model = SecurityCenterCounterRowModel.Indicator(
                                        title = stringResource(
                                            id = R.string.security_center_home_row_compromised_passwords_title
                                        ),
                                        subtitle = stringResource(
                                            id = R.string.security_center_home_row_compromised_passwords_subtitle
                                        ),
                                        count = compromisedPasswordsCount
                                    ),
                                    onClick = { onUiEvent(SecurityCenterHomeUiEvent.OnShowCompromisedPasswords) }
                                )
                            }
                        },
                        {
                            if (isMissing2faPaidFeature) {
                                SecurityCenterRowLayout(
                                    title = stringResource(id = R.string.security_center_home_row_missing_tfa_title),
                                    subtitle = stringResource(
                                        id = R.string.security_center_home_row_missing_tfa_subtitle
                                    ),
                                    accentBackgroundColor = colorScheme.primaryContainer.copy(alpha = 0.4f),
                                    isClickable = true,
                                    trailingContent = { PassPlusIcon() },
                                    onClick = {
                                        onUiEvent(SecurityCenterHomeUiEvent.OnUpsell(PaidFeature.ViewMissing2fa))
                                    }
                                )
                            } else {
                                SecurityCenterCounterRow(
                                    model = SecurityCenterCounterRowModel.Standard(
                                        title = stringResource(id = R.string.security_center_home_row_missing_tfa_title),
                                        subtitle = stringResource(
                                            id = R.string.security_center_home_row_missing_tfa_subtitle
                                        ),
                                        count = missing2faCount,
                                        showPassPlusIcon = false
                                    ),
                                    onClick = { onUiEvent(SecurityCenterHomeUiEvent.OnShowMissingSecondAuthFactors) }
                                )
                            }
                        },
                        {
                            SecurityCenterCounterRow(
                                model = SecurityCenterCounterRowModel.Standard(
                                    title = stringResource(id = R.string.security_center_home_row_excludes_items_title),
                                    subtitle = stringResource(
                                        id = R.string.security_center_home_row_excludes_items_subtitle
                                    ),
                                    count = excludedItemsCount,
                                    showPassPlusIcon = isExcludedItemsPaidFeature
                                ),
                                onClick = { onUiEvent(SecurityCenterHomeUiEvent.OnShowExcludedItems) }
                            )
                        }
                    )
                )
            }

            Spacer(modifier = Modifier.height(height = Spacing.large))
        }
    }
}

@Composable
private fun SecurityScoreHeroCard(state: SecurityCenterHomeState) {
    val colorScheme = MaterialTheme.colorScheme
    val breachesCount = when (val dw = state.darkWebMonitoring) {
        is SecurityCenterHomeDarkWebMonitoring.PaidDataBreaches -> dw.dataBreachesCount
        is SecurityCenterHomeDarkWebMonitoring.FreeDataBreaches -> 1
        else -> 0
    }
    val weak = state.insecurePasswordsCount ?: 0
    val reused = if (state.isReusedPasswordsPaidFeature) 0 else state.reusedPasswordsCount ?: 0
    val compromised = if (state.isCompromisedPasswordsPaidFeature) 0 else state.compromisedPasswordsCount ?: 0
    val missing2fa = if (state.isMissing2faPaidFeature) 0 else state.missing2faCount ?: 0
    val isLoading = state.insecurePasswordsCount == null

    val totalIssues = breachesCount + weak + reused + compromised + missing2fa
    val penalty = (breachesCount * 20) + (compromised * 20) + (weak * 8) + (reused * 6) + (missing2fa * 3)
    val score = (100 - penalty).coerceIn(10, 100)

    val hasCritical = breachesCount > 0 || compromised > 0
    val hasWarnings = weak > 0 || reused > 0 || missing2fa > 0

    val containerColor = when {
        hasCritical -> colorScheme.errorContainer
        hasWarnings -> colorScheme.tertiaryContainer
        else -> colorScheme.primaryContainer
    }
    val contentColor = when {
        hasCritical -> colorScheme.onErrorContainer
        hasWarnings -> colorScheme.onTertiaryContainer
        else -> colorScheme.onPrimaryContainer
    }
    val statusRes = when {
        isLoading -> R.string.security_center_score_checking
        hasCritical -> R.string.security_center_score_attention
        hasWarnings -> R.string.security_center_score_good
        else -> R.string.security_center_score_excellent
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = containerColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Box(
                modifier = Modifier.size(72.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(64.dp),
                        color = contentColor,
                        trackColor = contentColor.copy(alpha = 0.2f),
                        strokeWidth = 6.dp
                    )
                } else {
                    CircularProgressIndicator(
                        modifier = Modifier.size(72.dp),
                        progress = { score / 100f },
                        color = contentColor,
                        trackColor = contentColor.copy(alpha = 0.2f),
                        strokeWidth = 7.dp
                    )
                    Text(
                        text = "$score",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = contentColor
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = stringResource(R.string.security_center_score_title),
                    style = MaterialTheme.typography.labelLarge,
                    color = contentColor.copy(alpha = 0.8f)
                )
                Text(
                    text = stringResource(statusRes),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = contentColor
                )
                Text(
                    text = if (totalIssues > 0) {
                        stringResource(R.string.security_center_score_issues_summary, totalIssues)
                    } else {
                        stringResource(R.string.security_center_score_all_clear)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = contentColor.copy(alpha = 0.85f)
                )
                if (state.isSentinelEnabled) {
                    Surface(
                        modifier = Modifier.padding(top = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = contentColor.copy(alpha = 0.14f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                painter = painterResource(CoreR.drawable.ic_proton_shield_half_filled),
                                contentDescription = null,
                                tint = contentColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = stringResource(R.string.security_center_score_sentinel_active),
                                style = MaterialTheme.typography.labelSmall,
                                color = contentColor
                            )
                        }
                    }
                }
            }
        }
    }
}
