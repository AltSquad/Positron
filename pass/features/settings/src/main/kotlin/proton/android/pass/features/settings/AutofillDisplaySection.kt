package proton.android.pass.features.settings

import android.os.Build
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import proton.android.pass.composecomponents.impl.setting.SettingToggle
import proton.android.pass.preferences.AutofillDisplayPreference

@Composable
internal fun AutofillDisplaySection(
    modifier: Modifier = Modifier,
    autofillDisplayPreference: AutofillDisplayPreference,
    isAutosaveEnabled: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    val items = buildList<@Composable () -> Unit> {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            add {
                val autofillDisplaySubtitleId = remember(autofillDisplayPreference) {
                    when (autofillDisplayPreference) {
                        AutofillDisplayPreference.Inline -> R.string.settings_autofill_display_inline
                        AutofillDisplayPreference.Popup -> R.string.settings_autofill_display_popup
                    }
                }
                SettingOption(
                    text = stringResource(autofillDisplaySubtitleId),
                    label = stringResource(R.string.settings_autofill_display_title),
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_bolt,
                            colors = PastelIconColors.Autofill
                        )
                    },
                    onClick = { onEvent(SettingsContentEvent.SelectAutofillDisplay) }
                )
            }
        }
        add {
            SettingToggle(
                text = stringResource(R.string.settings_autosave_prompt_title),
                isChecked = isAutosaveEnabled,
                leadingIcon = {
                    PastelMenuIcon(
                        iconRes = CoreR.drawable.ic_proton_folder_arrow_in,
                        colors = PastelIconColors.CreditCard
                    )
                },
                belowContent = {
                    Text(
                        text = stringResource(R.string.settings_autosave_prompt_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                onClick = { onEvent(SettingsContentEvent.OnAutosaveChange(it)) }
            )
        }
    }

    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_autofill_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = items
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
