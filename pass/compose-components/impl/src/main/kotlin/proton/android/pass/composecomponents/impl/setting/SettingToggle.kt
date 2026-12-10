package proton.android.pass.composecomponents.impl.setting

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import me.proton.core.compose.theme.ProtonTheme
import me.proton.core.compose.theme.defaultWeak
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing

@Composable
fun SettingToggle(
    modifier: Modifier = Modifier,
    text: String,
    isChecked: Boolean,
    isEnabled: Boolean = true,
    belowContent: (@Composable () -> Unit)? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    onClick: (Boolean) -> Unit
) {
    Column(
        modifier = modifier
            .clickable(enabled = isEnabled) { onClick(!isChecked) }
            .fillMaxWidth()
            .padding(
                horizontal = Spacing.medium,
                vertical = 18.dp
            ),
        verticalArrangement = Arrangement.spacedBy(Spacing.mediumSmall)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leadingIcon != null) {
                leadingIcon()
            }
            Text(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = Spacing.small),
                text = text,
                style = ProtonTheme.typography.defaultWeak,
                color = MaterialTheme.colorScheme.onSurface
            )

            MoltenSwitch(
                checked = isChecked,
                enabled = isEnabled,
                onCheckedChange = null
            )
        }

        belowContent?.invoke()
    }
}
