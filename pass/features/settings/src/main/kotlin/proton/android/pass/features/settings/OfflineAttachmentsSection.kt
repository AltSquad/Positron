package proton.android.pass.features.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.composecomponents.impl.icon.PassPlusIcon
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.setting.SettingToggle

@Composable
internal fun OfflineAttachmentsSection(
    modifier: Modifier = Modifier,
    isDownloadAllEnabled: Boolean,
    isSharedItemsEnabled: Boolean,
    isAllowCellularEnabled: Boolean,
    isDownloadEnabled: Boolean,
    isPaidFeature: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    val items = buildList<@Composable () -> Unit> {
        if (isPaidFeature) {
            add {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEvent(SettingsContentEvent.OnOfflineAttachmentsUpsell) }
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_paper_clip,
                            colors = PastelIconColors.CustomItem
                        )
                        Text(
                            text = stringResource(R.string.settings_offline_attachments_download_all),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    PassPlusIcon()
                }
            }
        } else {
            add {
                SettingToggle(
                    text = stringResource(R.string.settings_offline_attachments_download_all),
                    isChecked = isDownloadAllEnabled,
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_paper_clip,
                            colors = PastelIconColors.CustomItem
                        )
                    },
                    onClick = { newIsEnabled ->
                        onEvent(SettingsContentEvent.OnDownloadAllAttachmentsToggled(newIsEnabled))
                    }
                )
            }
            if (isDownloadAllEnabled) {
                add {
                    SettingToggle(
                        text = stringResource(R.string.settings_offline_attachments_shared_items),
                        isChecked = isSharedItemsEnabled,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_users,
                                colors = PastelIconColors.Alias
                            )
                        },
                        onClick = { newIsEnabled ->
                            onEvent(SettingsContentEvent.OnSharedItemsToggled(newIsEnabled))
                        }
                    )
                }
                add {
                    SettingToggle(
                        text = stringResource(R.string.settings_offline_attachments_cellular),
                        isChecked = isAllowCellularEnabled,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_arrow_down_to_square,
                                colors = PastelIconColors.Passkeys
                            )
                        },
                        onClick = { newIsEnabled ->
                            onEvent(SettingsContentEvent.OnAllowCellularDownloadToggled(newIsEnabled))
                        }
                    )
                }
                if (isDownloadEnabled) {
                    add {
                        SettingOption(
                            text = stringResource(R.string.settings_offline_attachments_download_status),
                            leadingIcon = {
                                PastelMenuIcon(
                                    iconRes = CoreR.drawable.ic_proton_info_circle,
                                    colors = PastelIconColors.Settings
                                )
                            },
                            onClick = { onEvent(SettingsContentEvent.OnOpenDownloadStatus) }
                        )
                    }
                }
            }
        }
    }

    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_offline_attachments_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = items
        )
    }
}

@Preview
@Composable
internal fun OfflineAttachmentsToggleOffPreview() {
    PassTheme(isDark = false) {
        Surface {
            OfflineAttachmentsSection(
                isDownloadAllEnabled = false,
                isSharedItemsEnabled = true,
                isAllowCellularEnabled = false,
                isDownloadEnabled = false,
                onEvent = {},
                isPaidFeature = false
            )
        }
    }
}

@Preview
@Composable
internal fun OfflineAttachmentsToggleOnPreview() {
    PassTheme(isDark = true) {
        Surface {
            OfflineAttachmentsSection(
                isDownloadAllEnabled = true,
                isSharedItemsEnabled = true,
                isAllowCellularEnabled = true,
                isDownloadEnabled = false,
                isPaidFeature = false,
                onEvent = {}
            )
        }
    }
}

@Preview
@Composable
internal fun OfflineAttachmentsInProgressPreview() {
    PassTheme(isDark = false) {
        Surface {
            OfflineAttachmentsSection(
                isDownloadAllEnabled = true,
                isSharedItemsEnabled = false,
                isAllowCellularEnabled = false,
                isDownloadEnabled = true,
                isPaidFeature = false,
                onEvent = {}
            )
        }
    }
}

@Preview
@Composable
internal fun OfflineAttachmentsUpsellPreview() {
    PassTheme(isDark = false) {
        Surface {
            OfflineAttachmentsSection(
                isDownloadAllEnabled = false,
                isSharedItemsEnabled = false,
                isAllowCellularEnabled = false,
                isDownloadEnabled = false,
                isPaidFeature = true,
                onEvent = {}
            )
        }
    }
}
