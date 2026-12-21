package proton.android.pass.features.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.ThemedBooleanPreviewProvider
import proton.android.pass.composecomponents.impl.setting.ExpressiveRowContainer
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.SettingToggle

@Composable
internal fun PrivacySection(
    modifier: Modifier = Modifier,
    useFavicons: Boolean,
    useDigitalAssetLinks: Boolean,
    allowScreenshots: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_privacy_section_title))

        ExpressiveRowContainer(index = 0, count = 1) {
            SettingToggle(
                text = stringResource(R.string.settings_use_favicons_preference_title),
                isChecked = useFavicons,
                onClick = { onEvent(SettingsContentEvent.UseFaviconsChange(it)) }
            )
        }
        Text(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
            text = stringResource(R.string.settings_use_favicons_preference_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        ExpressiveRowContainer(index = 0, count = 1) {
            SettingToggle(
                text = stringResource(R.string.settings_use_digital_asset_link_preference_title),
                isChecked = useDigitalAssetLinks,
                onClick = { onEvent(SettingsContentEvent.UseDigitalAssetLinksChange(it)) }
            )
        }
        Text(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
            text = stringResource(R.string.settings_use_digital_asset_link_preference_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        ExpressiveRowContainer(index = 0, count = 1) {
            SettingToggle(
                text = stringResource(R.string.settings_allow_screenshots_preference_title),
                isChecked = allowScreenshots,
                onClick = { onEvent(SettingsContentEvent.AllowScreenshotsChange(it)) }
            )
        }
        Text(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
            text = stringResource(R.string.settings_allow_screenshots_preference_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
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
