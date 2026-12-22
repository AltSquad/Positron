package proton.android.pass.features.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.ThemePairPreviewProvider
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingOption
import proton.android.pass.composecomponents.impl.setting.SettingToggle
import proton.android.pass.preferences.AppLockTimePreference
import proton.android.pass.preferences.value

@Composable
internal fun AppLockSection(
    modifier: Modifier = Modifier,
    appLockSectionState: AppLockSectionState,
    onEvent: (ProfileUiEvent) -> Unit
) {
    val unlockMethodLabel = if (appLockSectionState is UserAppLockSectionState.None) {
        stringResource(R.string.profile_option_lock_with)
    } else {
        stringResource(R.string.profile_option_unlock_with)
    }
    val unlockMethodValue = when (appLockSectionState) {
        is UserAppLockSectionState.Biometric, is EnforcedAppLockSectionState.Biometric ->
            stringResource(id = R.string.app_lock_config_biometric)
        is UserAppLockSectionState.None ->
            stringResource(id = R.string.app_lock_config_none)
        is UserAppLockSectionState.Pin, is EnforcedAppLockSectionState.Pin ->
            stringResource(id = R.string.app_lock_config_pin_code)
        is PasswordSection ->
            stringResource(id = R.string.app_lock_config_password)
        else -> ""
    }

    val items = buildList<@Composable () -> Unit> {
        add {
            SettingOption(
                text = unlockMethodValue,
                label = unlockMethodLabel,
                isLoading = appLockSectionState is AppLockSectionState.Loading,
                leadingIcon = {
                    PastelMenuIcon(
                        iconRes = CoreR.drawable.ic_proton_lock,
                        colors = PastelIconColors.Security
                    )
                },
                onClick = { onEvent(ProfileUiEvent.OnAppLockTypeClick) }
            )
        }
        when (appLockSectionState) {
            is UserAppLockSectionState.Password -> {
                add {
                    SettingOption(
                        label = stringResource(R.string.app_lock_config_app_lock_time),
                        text = getAppLockTimePreferenceText(appLockSectionState.appLockTimePreference),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        },
                        onClick = { onEvent(ProfileUiEvent.OnAppLockTimeClick) }
                    )
                }
            }
            is EnforcedAppLockSectionState.Password -> {
                add {
                    SettingOption(
                        label = stringResource(R.string.app_lock_config_app_lock_time),
                        text = secondsToText(seconds = appLockSectionState.seconds),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        }
                    )
                }
            }
            is UserAppLockSectionState.Biometric -> {
                add {
                    SettingOption(
                        label = stringResource(R.string.app_lock_config_app_lock_time),
                        text = getAppLockTimePreferenceText(appLockSectionState.appLockTimePreference),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        },
                        onClick = { onEvent(ProfileUiEvent.OnAppLockTimeClick) }
                    )
                }
            }
            is EnforcedAppLockSectionState.Biometric -> {
                add {
                    SettingOption(
                        label = stringResource(R.string.app_lock_config_app_lock_time),
                        text = secondsToText(seconds = appLockSectionState.seconds),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        }
                    )
                }
            }
            is UserAppLockSectionState.Pin -> {
                add {
                    SettingOption(
                        label = stringResource(R.string.app_lock_config_app_lock_time),
                        text = getAppLockTimePreferenceText(appLockSectionState.appLockTimePreference),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        },
                        onClick = { onEvent(ProfileUiEvent.OnAppLockTimeClick) }
                    )
                }
            }
            is EnforcedAppLockSectionState.Pin -> {
                add {
                    SettingOption(
                        label = stringResource(R.string.app_lock_config_app_lock_time),
                        text = secondsToText(seconds = appLockSectionState.seconds),
                        leadingIcon = {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_clock,
                                colors = PastelIconColors.Note
                            )
                        }
                    )
                }
            }
            else -> Unit
        }
        if (appLockSectionState is BiometricSection) {
            val isToggleLocked = appLockSectionState.isSystemLockToggleLocked
            add {
                SettingToggle(
                    text = stringResource(R.string.app_lock_config_use_system_lock_when_biometric_fails),
                    isChecked = appLockSectionState.biometricSystemLockPreference.value(),
                    isEnabled = !isToggleLocked,
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_key,
                            colors = PastelIconColors.Passkeys
                        )
                    },
                    belowContent = if (isToggleLocked) {
                        {
                            Text(
                                text = stringResource(R.string.app_lock_config_system_lock_locked_explanation),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        null
                    },
                    onClick = { onEvent(ProfileUiEvent.OnToggleBiometricSystemLock(it)) }
                )
            }
        }
        if (appLockSectionState is PinSection) {
            add {
                SettingOption(
                    text = stringResource(R.string.profile_option_change_pin_code),
                    leadingIcon = {
                        PastelMenuIcon(
                            iconRes = CoreR.drawable.ic_proton_grid_3,
                            colors = PastelIconColors.Mfa
                        )
                    },
                    onClick = { onEvent(ProfileUiEvent.OnChangePinClick) }
                )
            }
        }
    }

    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.profile_security))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = items
        )
    }
}

@Composable
private fun secondsToText(seconds: Int): String {
    val minutes = seconds / 60
    val hours = minutes / 60
    val days = hours / 24

    return when {
        days > 0 -> pluralStringResource(R.plurals.profile_after_days, days, days)
        hours > 0 -> pluralStringResource(R.plurals.profile_after_hours, hours, hours)
        minutes > 0 -> pluralStringResource(R.plurals.profile_after_minutes, minutes, minutes)
        else -> stringResource(R.string.profile_less_than_a_minute)
    }
}

@Composable
private fun getAppLockTimePreferenceText(appLockTimePreference: AppLockTimePreference) = when (appLockTimePreference) {
    AppLockTimePreference.Immediately -> stringResource(R.string.app_lock_immediately)
    AppLockTimePreference.InOneMinute -> stringResource(R.string.app_lock_one_minute)
    AppLockTimePreference.InTwoMinutes -> stringResource(R.string.app_lock_two_minutes)
    AppLockTimePreference.InFiveMinutes -> stringResource(R.string.app_lock_five_minutes)
    AppLockTimePreference.InTenMinutes -> stringResource(R.string.app_lock_ten_minutes)
    AppLockTimePreference.InOneHour -> stringResource(R.string.app_lock_one_hour)
    AppLockTimePreference.InFourHours -> stringResource(R.string.app_lock_four_hours)
}

internal class ThemeAndAppLockSectionPreviewProvider :
    ThemePairPreviewProvider<AppLockSectionState>(AppLockSectionStatePreviewProvider())

@Preview
@Composable
internal fun AppLockSectionPreview(
    @PreviewParameter(ThemeAndAppLockSectionPreviewProvider::class) input: Pair<Boolean, AppLockSectionState>
) {
    PassTheme(isDark = input.first) {
        Surface {
            AppLockSection(appLockSectionState = input.second, onEvent = {})
        }
    }
}
