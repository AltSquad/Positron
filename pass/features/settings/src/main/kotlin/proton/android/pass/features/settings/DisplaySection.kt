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
import proton.android.pass.composecomponents.impl.setting.SettingToggle

@Composable
internal fun DisplaySection(
    modifier: Modifier = Modifier,
    isDisplayUsernameFieldEnabled: Boolean,
    displayAutofillPinningPreference: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_display_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = listOf(
                {
                    SettingToggle(
                        text = stringResource(R.string.settings_preference_display_username),
                        isChecked = isDisplayUsernameFieldEnabled,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_user,
                                colors = PastelIconColors.Identity
                            )
                        },
                        onClick = { newIsEnabled ->
                            onEvent(SettingsContentEvent.OnDisplayUsernameToggled(newIsEnabled))
                        }
                    )
                },
                {
                    SettingToggle(
                        text = stringResource(R.string.settings_preference_display_autofill_pinning),
                        isChecked = displayAutofillPinningPreference,
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_bolt,
                                colors = PastelIconColors.Autofill
                            )
                        },
                        onClick = { newIsEnabled ->
                            onEvent(SettingsContentEvent.OnDisplayAutofillPinningToggled(newIsEnabled))
                        }
                    )
                }
            )
        )
    }
}

@Preview
@Composable
fun DisplaySectionPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            DisplaySection(
                isDisplayUsernameFieldEnabled = true,
                displayAutofillPinningPreference = true,
                onEvent = {}
            )
        }
    }
}
