package proton.android.pass.features.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.ThemedBooleanPreviewProvider
import proton.android.pass.composecomponents.impl.setting.ColorSettingOption
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.setting.SettingToggle
import me.proton.core.presentation.compose.R as CoreR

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
                onClick = { onEvent(SettingsContentEvent.ViewLogs) }
            )
        }
        add {
            ColorSettingOption(
                text = stringResource(R.string.settings_option_force_sync),
                textColor = MaterialTheme.colorScheme.onSurface,
                iconBgColor = PastelIconColors.Settings.container,
                icon = {
                    Icon(
                        painter = painterResource(CoreR.drawable.ic_proton_arrows_rotate),
                        contentDescription = "",
                        tint = PastelIconColors.Settings.content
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
                    onClick = { onEvent(SettingsContentEvent.TelemetryChange(it)) }
                )
            }
            add {
                SettingToggle(
                    text = stringResource(R.string.settings_share_crashes),
                    isChecked = telemetryStatus.shareCrashes,
                    onClick = { onEvent(SettingsContentEvent.CrashReportChange(it)) }
                )
            }
        }
    }

    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_application_section_title))
        ExpressiveSettingGroup(items = items)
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
