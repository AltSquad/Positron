package proton.android.pass.composecomponents.impl.setting

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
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
    val interactionSource = remember { MutableInteractionSource() }
    Column(
        modifier = modifier
            .toggleable(
                value = isChecked,
                enabled = isEnabled,
                role = Role.Switch,
                interactionSource = interactionSource,
                indication = ripple(),
                onValueChange = onClick
            )
            .fillMaxWidth()
            .padding(
                horizontal = Spacing.medium,
                vertical = 14.dp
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
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            MoltenSwitch(
                checked = isChecked,
                enabled = isEnabled,
                onCheckedChange = null,
                interactionSource = interactionSource
            )
        }

        belowContent?.invoke()
    }
}
