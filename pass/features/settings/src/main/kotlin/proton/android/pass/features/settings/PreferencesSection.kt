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
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.preferences.ThemePreference

@Composable
internal fun PreferencesSection(
    modifier: Modifier = Modifier,
    theme: ThemePreference,
    onEvent: (SettingsContentEvent) -> Unit
) {
    val subtitle = stringResource(
        when (theme) {
            ThemePreference.System -> R.string.settings_appearance_preference_subtitle_match_system
            ThemePreference.Dark -> R.string.settings_appearance_preference_subtitle_dark
            ThemePreference.Light -> R.string.settings_appearance_preference_subtitle_light
        }
    )

    Column(modifier = modifier) {
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = listOf(
                {
                    SettingOption(
                        text = subtitle,
                        label = stringResource(R.string.settings_appearance_preference_title),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_magic_proton_wand,
                                colors = PastelIconColors.Appearance
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.SelectTheme) }
                    )
                },
                {
                    SettingOption(
                        text = stringResource(R.string.settings_option_clipboard),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_notepad_checklist,
                                colors = PastelIconColors.Note
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.Clipboard) }
                    )
                }
            )
        )
    }
}

@Preview
@Composable
internal fun PreferencesSectionPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            PreferencesSection(
                theme = ThemePreference.Dark,
                onEvent = {}
            )
        }
    }
}
