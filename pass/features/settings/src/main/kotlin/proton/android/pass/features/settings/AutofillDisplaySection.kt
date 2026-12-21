package proton.android.pass.features.settings

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.setting.ExpressiveRowContainer
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.setting.SettingToggle
import proton.android.pass.preferences.AutofillDisplayPreference

@Composable
internal fun AutofillDisplaySection(
    modifier: Modifier = Modifier,
    autofillDisplayPreference: AutofillDisplayPreference,
    isAutosaveEnabled: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_autofill_section_title))

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val autofillDisplaySubtitleId = remember(autofillDisplayPreference) {
                when (autofillDisplayPreference) {
                    AutofillDisplayPreference.Inline -> R.string.settings_autofill_display_inline
                    AutofillDisplayPreference.Popup -> R.string.settings_autofill_display_popup
                }
            }
            ExpressiveRowContainer(index = 0, count = 1) {
                SettingOption(
                    text = stringResource(autofillDisplaySubtitleId),
                    label = stringResource(R.string.settings_autofill_display_title),
                    onClick = { onEvent(SettingsContentEvent.SelectAutofillDisplay) }
                )
            }
            Text(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
                text = stringResource(R.string.settings_autofill_display_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        ExpressiveRowContainer(index = 0, count = 1) {
            SettingToggle(
                text = stringResource(R.string.settings_autosave_prompt_title),
                isChecked = isAutosaveEnabled,
                onClick = { onEvent(SettingsContentEvent.OnAutosaveChange(it)) }
            )
        }
        Text(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
            text = stringResource(R.string.settings_autosave_prompt_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview
@Composable
internal fun AutofillDisplaySectionPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            AutofillDisplaySection(
                autofillDisplayPreference = AutofillDisplayPreference.Inline,
                isAutosaveEnabled = true,
                onEvent = {}
            )
        }
    }
}
