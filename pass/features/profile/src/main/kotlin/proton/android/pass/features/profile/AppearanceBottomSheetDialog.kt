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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.AppearanceStore
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.NavBarStyle
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.setting.MoltenSwitch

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
        containerColor = colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.medium)
                .navigationBarsPadding()
                .padding(bottom = Spacing.large),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.profile_appearance_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onSurface
            )

            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Surface(
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 6.dp, bottomEnd = 6.dp),
                    color = colorScheme.surfaceContainer
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.profile_appearance_navbar),
                            style = MaterialTheme.typography.labelLarge,
                            color = colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AppearanceChoicePill(
                                modifier = Modifier.weight(1f),
                                label = stringResource(R.string.profile_appearance_navbar_expressive),
                                selected = config.navBarStyle == NavBarStyle.EXPRESSIVE,
                                onClick = { AppearanceStore.setNavBarStyle(NavBarStyle.EXPRESSIVE) }
                            )
                            AppearanceChoicePill(
                                modifier = Modifier.weight(1f),
                                label = stringResource(R.string.profile_appearance_navbar_md3),
                                selected = config.navBarStyle == NavBarStyle.DEFAULT_MD3,
                                onClick = { AppearanceStore.setNavBarStyle(NavBarStyle.DEFAULT_MD3) }
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp, bottomStart = 24.dp, bottomEnd = 24.dp),
                    color = colorScheme.surfaceContainer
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
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 12.dp),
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
            }

            Spacer(modifier = Modifier.height(4.dp))
        }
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
        color = if (selected) colorScheme.secondaryContainer else colorScheme.surfaceContainerHigh
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) colorScheme.onSecondaryContainer else colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }
}
