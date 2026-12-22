package proton.android.pass.features.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import proton.android.pass.composecomponents.impl.setting.SettingToggle

@Composable
internal fun PrivacySection(
    modifier: Modifier = Modifier,
    useFavicons: Boolean,
    useDigitalAssetLinks: Boolean,
    allowScreenshots: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_privacy_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = listOf(
                {
                    SettingToggle(
                        text = stringResource(R.string.settings_use_favicons_preference_title),
                        isChecked = useFavicons,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_star,
                                colors = PastelIconColors.Login
                            )
                        },
                        belowContent = {
                            Text(
                                text = stringResource(R.string.settings_use_favicons_preference_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.UseFaviconsChange(it)) }
                    )
                },
                {
                    SettingToggle(
                        text = stringResource(R.string.settings_use_digital_asset_link_preference_title),
                        isChecked = useDigitalAssetLinks,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_link,
                                colors = PastelIconColors.SecureLinks
                            )
                        },
                        belowContent = {
                            Text(
                                text = stringResource(R.string.settings_use_digital_asset_link_preference_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.UseDigitalAssetLinksChange(it)) }
                    )
                },
                {
                    SettingToggle(
                        text = stringResource(R.string.settings_allow_screenshots_preference_title),
                        isChecked = allowScreenshots,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_eye_slash,
                                colors = PastelIconColors.Security
                            )
                        },
                        belowContent = {
                            Text(
                                text = stringResource(R.string.settings_allow_screenshots_preference_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        onClick = { onEvent(SettingsContentEvent.AllowScreenshotsChange(it)) }
                    )
                }
            )
        )
    }
}

@Preview
@Composable
internal fun UseFaviconsSectionPreview(
    @PreviewParameter(ThemedBooleanPreviewProvider::class) input: Pair<Boolean, Boolean>
) {
    PassTheme(isDark = input.first) {
        Surface {
            PrivacySection(
                useFavicons = input.second,
                useDigitalAssetLinks = input.second,
                allowScreenshots = input.second,
                onEvent = {}
            )
        }
    }
}
