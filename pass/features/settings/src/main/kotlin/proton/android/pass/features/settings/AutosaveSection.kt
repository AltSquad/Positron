/*
 * Copyright (c) 2026 Proton AG
 * This file is part of Proton AG and Positron.
 *
 * Positron is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Positron is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Positron.  If not, see <https://www.gnu.org/licenses/>.
 */

package proton.android.pass.features.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.composecomponents.impl.setting.ExpressiveSectionTitle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon
import proton.android.pass.composecomponents.impl.setting.SettingToggle

@Composable
internal fun AutosaveSection(
    modifier: Modifier = Modifier,
    isAutosaveEnabled: Boolean,
    onEvent: (SettingsContentEvent) -> Unit
) {
    Column(modifier = modifier) {
        ExpressiveSectionTitle(text = stringResource(R.string.settings_autofill_section_title))
        ExpressiveSettingGroup(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            items = listOf(
                {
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
            )
        )
    }
}
