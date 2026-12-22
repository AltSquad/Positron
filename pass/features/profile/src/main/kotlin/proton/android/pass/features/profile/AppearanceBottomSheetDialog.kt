package proton.android.pass.features.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.AppearanceStore
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.NavBarStyle
import proton.android.pass.commonui.api.PastelIconColors
import proton.android.pass.commonui.api.SliderStyle
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.SwitchStyle
import proton.android.pass.composecomponents.impl.setting.ExpressiveSettingGroup
import proton.android.pass.composecomponents.impl.setting.MoltenSwitch
import proton.android.pass.composecomponents.impl.setting.PastelMenuIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AppearanceBottomSheetDialog(
    onDismiss: () -> Unit
) {
    val config = LocalAppearanceConfig.current
    val colorScheme = MaterialTheme.colorScheme
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.medium)
                .navigationBarsPadding()
                .padding(bottom = Spacing.large),
            verticalArrangement = Arrangement.spacedBy(12.dp)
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
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurfaceVariant
                )
            }

            ExpressiveSettingGroup(
                containerColor = colorScheme.surfaceContainerLow,
                items = listOf(
                    {
                        AppearanceChoiceSection(
                            label = stringResource(R.string.profile_appearance_navbar),
                            firstLabel = stringResource(R.string.profile_appearance_navbar_expressive),
                            firstSelected = config.navBarStyle == NavBarStyle.EXPRESSIVE,
                            onFirstClick = { AppearanceStore.setNavBarStyle(NavBarStyle.EXPRESSIVE) },
                            secondLabel = stringResource(R.string.profile_appearance_navbar_md3),
                            secondSelected = config.navBarStyle == NavBarStyle.DEFAULT_MD3,
                            onSecondClick = { AppearanceStore.setNavBarStyle(NavBarStyle.DEFAULT_MD3) }
                        )
                    },
                    {
                        AppearanceChoiceSection(
                            label = stringResource(R.string.profile_appearance_switch_style),
                            firstLabel = stringResource(R.string.profile_appearance_style_expressive),
                            firstSelected = config.switchStyle == SwitchStyle.EXPRESSIVE,
                            onFirstClick = { AppearanceStore.setSwitchStyle(SwitchStyle.EXPRESSIVE) },
                            secondLabel = stringResource(R.string.profile_appearance_style_standard),
                            secondSelected = config.switchStyle == SwitchStyle.STANDARD_MD3,
                            onSecondClick = { AppearanceStore.setSwitchStyle(SwitchStyle.STANDARD_MD3) }
                        )
                    },
                    {
                        AppearanceChoiceSection(
                            label = stringResource(R.string.profile_appearance_slider_style),
                            firstLabel = stringResource(R.string.profile_appearance_style_expressive),
                            firstSelected = config.sliderStyle == SliderStyle.EXPRESSIVE,
                            onFirstClick = { AppearanceStore.setSliderStyle(SliderStyle.EXPRESSIVE) },
                            secondLabel = stringResource(R.string.profile_appearance_style_standard),
                            secondSelected = config.sliderStyle == SliderStyle.STANDARD_MD3,
                            onSecondClick = { AppearanceStore.setSliderStyle(SliderStyle.STANDARD_MD3) }
                        )
                    }
                )
            )

            ExpressiveSettingGroup(
                containerColor = colorScheme.surfaceContainerLow,
                items = listOf(
                    {
                        AppearanceToggleRow(
                            text = stringResource(R.string.profile_appearance_pastel_icons),
                            checked = config.pastelMenuIcons,
                            iconRes = CoreR.drawable.ic_proton_magic_proton_wand,
                            iconColors = PastelIconColors.Appearance,
                            onCheckedChange = { AppearanceStore.setPastelMenuIcons(it) }
                        )
                    },
                    {
                        AppearanceToggleRow(
                            text = stringResource(R.string.profile_appearance_dynamic_colors),
                            checked = config.dynamicColors,
                            iconRes = CoreR.drawable.ic_proton_star,
                            iconColors = PastelIconColors.AllItems,
                            onCheckedChange = { AppearanceStore.setDynamicColors(it) }
                        )
                    },
                    {
                        AppearanceToggleRow(
                            text = stringResource(R.string.profile_appearance_amoled_dark),
                            checked = config.amoledDark,
                            iconRes = CoreR.drawable.ic_proton_eye_slash,
                            iconColors = PastelIconColors.Settings,
                            onCheckedChange = { AppearanceStore.setAmoledDark(it) }
                        )
                    }
                )
            )

            Text(
                modifier = Modifier.padding(horizontal = 4.dp),
                text = stringResource(R.string.profile_appearance_theme_hint),
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
private fun AppearanceChoiceSection(
    label: String,
    firstLabel: String,
    firstSelected: Boolean,
    onFirstClick: () -> Unit,
    secondLabel: String,
    secondSelected: Boolean,
    onSecondClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AppearanceChoicePill(
                modifier = Modifier.weight(1f),
                label = firstLabel,
                selected = firstSelected,
                onClick = onFirstClick
            )
            AppearanceChoicePill(
                modifier = Modifier.weight(1f),
                label = secondLabel,
                selected = secondSelected,
                onClick = onSecondClick
            )
        }
    }
}

@Composable
private fun AppearanceToggleRow(
    text: String,
    checked: Boolean,
    iconRes: Int,
    iconColors: proton.android.pass.commonui.api.PastelIconPair,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PastelMenuIcon(
                iconRes = iconRes,
                colors = iconColors
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        MoltenSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun AppearanceChoicePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (selected) colorScheme.primaryContainer else colorScheme.surfaceContainerHigh
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) colorScheme.onPrimaryContainer else colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        )
    }
}
