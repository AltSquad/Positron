package proton.android.pass.features.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.AppearanceStore
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.NavBarStyle
import proton.android.pass.commonui.api.SliderStyle
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.SwitchStyle
import proton.android.pass.composecomponents.impl.setting.MoltenSlider
import proton.android.pass.composecomponents.impl.setting.MoltenSwitch
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
internal fun AppearanceBottomSheetDialog(
    onDismiss: () -> Unit
) {
    val config = LocalAppearanceConfig.current
    val colorScheme = MaterialTheme.colorScheme
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var previewChecked by remember { mutableStateOf(true) }
    var previewSlider by remember { mutableFloatStateOf(0.65f) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.medium)
                .navigationBarsPadding()
                .padding(bottom = Spacing.large),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.profile_appearance_title),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.profile_appearance_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )
            }

            // Live preview card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = colorScheme.surfaceContainer,
                border = BorderStroke(0.75.dp, colorScheme.outlineVariant.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            PastelMenuIcon(
                                iconRes = CoreR.drawable.ic_proton_magic_proton_wand,
                                tint = colorScheme.primary
                            )
                            Text(
                                text = stringResource(R.string.profile_appearance_preview),
                                style = MaterialTheme.typography.titleSmall,
                                color = colorScheme.onSurface
                            )
                        }
                        MoltenSwitch(
                            checked = previewChecked,
                            onCheckedChange = { previewChecked = it }
                        )
                    }
                    MoltenSlider(
                        value = previewSlider,
                        valueRange = 0f..1f,
                        onValueChange = { previewSlider = it }
                    )
                }
            }

            // Bottom NavBar style
            AppearanceSectionHeader(stringResource(R.string.profile_appearance_navbar))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_navbar_expressive),
                    selected = config.navBarStyle == NavBarStyle.EXPRESSIVE,
                    onClick = { AppearanceStore.setNavBarStyle(NavBarStyle.EXPRESSIVE) }
                )
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_navbar_md3),
                    selected = config.navBarStyle == NavBarStyle.DEFAULT_MD3,
                    onClick = { AppearanceStore.setNavBarStyle(NavBarStyle.DEFAULT_MD3) }
                )
            }

            // Switch style
            AppearanceSectionHeader(stringResource(R.string.profile_appearance_switch))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_switch_expressive),
                    selected = config.switchStyle == SwitchStyle.EXPRESSIVE,
                    onClick = { AppearanceStore.setSwitchStyle(SwitchStyle.EXPRESSIVE) }
                )
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_switch_md3),
                    selected = config.switchStyle == SwitchStyle.MD3,
                    onClick = { AppearanceStore.setSwitchStyle(SwitchStyle.MD3) }
                )
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_switch_molten),
                    selected = config.switchStyle == SwitchStyle.MOLTEN,
                    onClick = { AppearanceStore.setSwitchStyle(SwitchStyle.MOLTEN) }
                )
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_switch_default),
                    selected = config.switchStyle == SwitchStyle.DEFAULT,
                    onClick = { AppearanceStore.setSwitchStyle(SwitchStyle.DEFAULT) }
                )
            }

            // Slider style
            AppearanceSectionHeader(stringResource(R.string.profile_appearance_slider))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_slider_expressive),
                    selected = config.sliderStyle == SliderStyle.EXPRESSIVE,
                    onClick = { AppearanceStore.setSliderStyle(SliderStyle.EXPRESSIVE) }
                )
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_slider_md3),
                    selected = config.sliderStyle == SliderStyle.DEFAULT_MD3,
                    onClick = { AppearanceStore.setSliderStyle(SliderStyle.DEFAULT_MD3) }
                )
                AppearanceChoiceChip(
                    label = stringResource(R.string.profile_appearance_slider_pill),
                    selected = config.sliderStyle == SliderStyle.PILL,
                    onClick = { AppearanceStore.setSliderStyle(SliderStyle.PILL) }
                )
            }

            // Pastel menu icons toggle
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = colorScheme.surfaceContainer,
                border = BorderStroke(0.75.dp, colorScheme.outlineVariant.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { AppearanceStore.setPastelMenuIcons(!config.pastelMenuIcons) }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        modifier = Modifier.weight(1f).padding(end = 12.dp),
                        text = stringResource(R.string.profile_appearance_pastel_icons),
                        style = MaterialTheme.typography.bodyLarge,
                        color = colorScheme.onSurface
                    )
                    MoltenSwitch(
                        checked = config.pastelMenuIcons,
                        onCheckedChange = { AppearanceStore.setPastelMenuIcons(it) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
private fun AppearanceSectionHeader(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = 4.dp)
    )
}

@Composable
private fun AppearanceChoiceChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (selected) colorScheme.secondaryContainer else colorScheme.surfaceContainerHigh,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 0.75.dp,
            color = if (selected) colorScheme.primary else colorScheme.outlineVariant.copy(alpha = 0.35f)
        )
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) colorScheme.onSecondaryContainer else colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        )
    }
}
