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

package proton.android.pass.features.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.brand.AltSquadFooter
import proton.android.pass.composecomponents.impl.brand.PositronBrandLockup
import proton.android.pass.composecomponents.impl.topbar.BackArrowTopAppBar
import proton.android.pass.preferences.value

@Composable
internal fun SettingsContent(
    modifier: Modifier = Modifier,
    state: SettingsUiState,
    onEvent: (SettingsContentEvent) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            BackArrowTopAppBar(
                title = stringResource(R.string.title_settings),
                onUpClick = { onEvent(SettingsContentEvent.Up) }
            )
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .background(colorScheme.surface)
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .padding(horizontal = Spacing.medium, vertical = Spacing.medium),
            verticalArrangement = Arrangement.spacedBy(space = Spacing.mediumLarge)
        ) {
            PositronSettingsHeroCard(
                isSyncing = state.isForceRefreshing,
                onThemeClick = { onEvent(SettingsContentEvent.SelectTheme) },
                onSyncClick = { onEvent(SettingsContentEvent.ForceSync) }
            )

            PreferencesSection(
                theme = state.themePreference,
                onEvent = onEvent
            )

            if (state.isAutofillEnabled) {
                AutofillDisplaySection(
                    autofillDisplayPreference = state.autofillDisplayPreference,
                    isAutosaveEnabled = state.autosavePreference.value,
                    onEvent = onEvent
                )
            }

            PrivacySection(
                useFavicons = state.useFavicons.value(),
                useDigitalAssetLinks = state.useDigitalAssetLinks.value(),
                allowScreenshots = state.allowScreenshots.value(),
                onEvent = onEvent
            )

            if (state.isOfflineAttachmentsFeatureEnabled) {
                OfflineAttachmentsSection(
                    isDownloadAllEnabled = state.downloadAllAttachments.value(),
                    isSharedItemsEnabled = state.sharedItemsEnabled,
                    isAllowCellularEnabled = state.allowCellularDownload.value(),
                    isDownloadEnabled = state.isDownloadEnabled,
                    isPaidFeature = state.isOfflineAttachmentsPaidFeature,
                    onEvent = onEvent
                )
            }

            DisplaySection(
                isDisplayUsernameFieldEnabled = state.displayUsernameFieldPreference.value,
                displayAutofillPinningPreference = state.displayAutofillPinningPreference.value,
                onEvent = onEvent
            )

            AboutSection(
                onEvent = onEvent
            )

            ApplicationSection(
                telemetryStatus = state.telemetryStatus,
                onEvent = onEvent
            )

            AltSquadFooter(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Spacing.small),
                showProtonAttribution = true
            )
            Spacer(modifier = Modifier.height(Spacing.medium))
        }
    }
}

@Composable
private fun PositronSettingsHeroCard(
    isSyncing: Boolean,
    onThemeClick: () -> Unit,
    onSyncClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            PositronBrandLockup(
                logoSize = 44.dp,
                showTagline = false
            )
            Text(
                text = stringResource(R.string.settings_positron_brand_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.onSurfaceVariant
            )
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (isSyncing) colorScheme.tertiaryContainer else colorScheme.primaryContainer
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        painter = painterResource(
                            if (isSyncing) {
                                CoreR.drawable.ic_proton_arrows_rotate
                            } else {
                                CoreR.drawable.ic_proton_check_circle_full
                            }
                        ),
                        contentDescription = null,
                        tint = if (isSyncing) {
                            colorScheme.onTertiaryContainer
                        } else {
                            colorScheme.onPrimaryContainer
                        },
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = stringResource(
                            if (isSyncing) {
                                R.string.settings_positron_sync_status_syncing
                            } else {
                                R.string.settings_positron_sync_status_idle
                            }
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSyncing) {
                            colorScheme.onTertiaryContainer
                        } else {
                            colorScheme.onPrimaryContainer
                        }
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilledTonalButton(
                    modifier = Modifier.weight(1f),
                    onClick = onThemeClick,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(
                        painter = painterResource(CoreR.drawable.ic_proton_magic_proton_wand),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = stringResource(R.string.settings_positron_quick_theme))
                }
                FilledTonalButton(
                    modifier = Modifier.weight(1f),
                    onClick = onSyncClick,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(
                        painter = painterResource(CoreR.drawable.ic_proton_arrows_rotate),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = stringResource(R.string.settings_positron_quick_sync))
                }
            }
        }
    }
}
