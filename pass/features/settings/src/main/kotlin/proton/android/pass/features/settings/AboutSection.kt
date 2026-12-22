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
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption

@Composable
internal fun AboutSection(modifier: Modifier = Modifier, onEvent: (SettingsContentEvent) -> Unit) {
    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_about_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = listOf(
                {
                    SettingOption(
                        text = stringResource(R.string.settings_option_privacy_policy),
                        isLink = true,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_lock,
                                colors = PastelIconColors.Security
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.Privacy) }
                    )
                },
                {
                    SettingOption(
                        text = stringResource(R.string.settings_option_terms_of_service),
                        isLink = true,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_file_lines,
                                colors = PastelIconColors.Settings
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.Terms) }
                    )
                }
            )
        )
    }
}

@Preview
@Composable
internal fun AboutSectionPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            AboutSection(onEvent = {})
        }
    }
}
