package proton.android.pass.features.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.ThemedBooleanPreviewProvider
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.setting.SettingToggle

@Composable
internal fun ApplicationSection(
    modifier: Modifier = Modifier,
    telemetryStatus: TelemetryStatus,
    onEvent: (SettingsContentEvent) -> Unit
) {
    val items = buildList<@Composable () -> Unit> {
        add {
            SettingOption(
                text = stringResource(R.string.settings_option_view_logs),
                leadingIcon = {
                    PastelMenuIcon(
                        iconRes = CoreR.drawable.ic_proton_list_bullets,
                        colors = PastelIconColors.Settings
                    )
                },
                onClick = { onEvent(SettingsContentEvent.ViewLogs) }
            )
        }
        add {
            SettingOption(
                text = stringResource(R.string.settings_option_force_sync),
                leadingIcon = {
                    PastelMenuIcon(
                        iconRes = CoreR.drawable.ic_proton_arrows_rotate,
                        colors = PastelIconColors.Mfa
                    )
                },
                onClick = { onEvent(SettingsContentEvent.ForceSync) }
            )
        }
        if (telemetryStatus is TelemetryStatus.Show) {
            add {
                SettingToggle(
                    text = stringResource(R.string.settings_share_telemetry),
                    isChecked = telemetryStatus.shareTelemetry,
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_info_circle,
                            colors = PastelIconColors.Passkeys
                        )
                    },
                    onClick = { onEvent(SettingsContentEvent.TelemetryChange(it)) }
                )
            }
            add {
                SettingToggle(
                    text = stringResource(R.string.settings_share_crashes),
                    isChecked = telemetryStatus.shareCrashes,
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_exclamation_circle,
                            colors = PastelIconColors.Password
                        )
                    },
                    onClick = { onEvent(SettingsContentEvent.CrashReportChange(it)) }
                )
            }
        }
    }

    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_application_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = items
        )
    }
}

@Preview
@Composable
internal fun ApplicationSectionPreview(
    @PreviewParameter(ThemedBooleanPreviewProvider::class) input: Pair<Boolean, Boolean>
) {
    val telemetry = if (input.second) {
        TelemetryStatus.Show(shareTelemetry = true, shareCrashes = false)
    } else {
        TelemetryStatus.Hide
    }

    PassTheme(isDark = input.first) {
        Surface {
            ApplicationSection(
                telemetryStatus = telemetry,
                onEvent = {}
            )
        }
    }
}
