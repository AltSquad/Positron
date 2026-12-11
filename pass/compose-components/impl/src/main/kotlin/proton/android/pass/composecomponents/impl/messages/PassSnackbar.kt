/*
 * Copyright (c) 2023-2026 Proton AG
 * This file is part of Proton AG and Proton Pass.
 *
 * Proton Pass is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Proton Pass is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Proton Pass.  If not, see <https://www.gnu.org/licenses/>.
 */

package proton.android.pass.composecomponents.impl.messages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon as M3Icon
import androidx.compose.material3.IconButton as M3IconButton
import androidx.compose.material3.MaterialTheme as M3Theme
import androidx.compose.material3.Snackbar as M3Snackbar
import androidx.compose.material3.Text as M3Text
import androidx.compose.material3.TextButton as M3TextButton
import androidx.compose.material.SnackbarData
import androidx.compose.material.SnackbarDuration
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import me.proton.core.compose.component.ProtonSnackbarHost
import me.proton.core.compose.component.ProtonSnackbarHostState
import me.proton.core.compose.component.ProtonSnackbarType
import me.proton.core.compose.theme.ProtonTheme
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePairPreviewProvider
import proton.android.pass.notifications.api.SnackbarType

@Composable
fun PassSnackbar(
    modifier: Modifier = Modifier,
    type: ProtonSnackbarType,
    message: String,
    actionLabel: String? = null,
    actionColor: Color = M3Theme.colorScheme.inversePrimary,
    performAction: () -> Unit = {},
    dismiss: () -> Unit = {}
) {
    val scheme = M3Theme.colorScheme
    val containerColor = when (type) {
        ProtonSnackbarType.SUCCESS -> scheme.primaryContainer
        ProtonSnackbarType.WARNING -> scheme.tertiaryContainer
        ProtonSnackbarType.ERROR -> scheme.errorContainer
        ProtonSnackbarType.NORM -> scheme.inverseSurface
    }
    val contentColor = when (type) {
        ProtonSnackbarType.SUCCESS -> scheme.onPrimaryContainer
        ProtonSnackbarType.WARNING -> scheme.onTertiaryContainer
        ProtonSnackbarType.ERROR -> scheme.onErrorContainer
        ProtonSnackbarType.NORM -> scheme.inverseOnSurface
    }
    M3Snackbar(
        modifier = modifier.padding(Spacing.mediumSmall),
        content = {
            Column(
                modifier = Modifier.padding(vertical = Spacing.extraSmall)
            ) {
                M3Text(
                    text = message,
                    style = M3Theme.typography.bodyMedium,
                    color = contentColor
                )
                if (!actionLabel.isNullOrBlank()) {
                    M3TextButton(onClick = { performAction() }) {
                        M3Text(
                            text = actionLabel,
                            color = actionColor,
                            style = M3Theme.typography.labelLarge
                        )
                    }
                }
            }
        },
        dismissAction = {
            M3IconButton(onClick = { dismiss() }) {
                M3Icon(
                    painter = painterResource(me.proton.core.presentation.R.drawable.ic_proton_cross_small),
                    contentDescription = null,
                    tint = contentColor
                )
            }
        },
        shape = RoundedCornerShape(16.dp),
        containerColor = containerColor,
        contentColor = contentColor
    )
}

@Composable
fun PassSnackbarHost(modifier: Modifier = Modifier, snackbarHostState: PassSnackbarHostState) {
    ProtonSnackbarHost(
        modifier = modifier,
        hostState = snackbarHostState.protonSnackbarHostState,
        snackbar = { data ->
            PassSnackbar(
                type = snackbarHostState.protonSnackbarHostState.type,
                message = data.message,
                actionLabel = data.actionLabel,
                performAction = { data.performAction() },
                dismiss = { data.dismiss() }
            )
        }
    )
}

@Composable
fun rememberPassSnackbarHostState(
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
): PassSnackbarHostState = remember {
    PassSnackbarHostState(ProtonSnackbarHostState(snackbarHostState))
}

@Stable
class PassSnackbarHostState(
    val protonSnackbarHostState: ProtonSnackbarHostState = ProtonSnackbarHostState()
) {
    suspend fun showSnackbar(
        type: SnackbarType,
        message: String,
        actionLabel: String? = null,
        duration: SnackbarDuration = SnackbarDuration.Short
    ) = protonSnackbarHostState.showSnackbar(
        type = when (type) {
            SnackbarType.SUCCESS -> ProtonSnackbarType.SUCCESS
            SnackbarType.WARNING -> ProtonSnackbarType.WARNING
            SnackbarType.ERROR -> ProtonSnackbarType.ERROR
            SnackbarType.NORM -> ProtonSnackbarType.NORM
        },
        message = message,
        actionLabel = actionLabel,
        duration = duration
    )
}

private val previewSnackbarData = object : SnackbarData {
    override val actionLabel: String? = null
    override val duration: SnackbarDuration = SnackbarDuration.Indefinite
    override val message: String = "This is a snackbar"
    override fun dismiss() = Unit
    override fun performAction() = Unit
}

class ThemeSnackbarPreviewProvider :
    ThemePairPreviewProvider<ProtonSnackbarType>(SnackbarTypePreviewProvider())

@Preview
@Composable
fun PassSnackbarPreview(
    @PreviewParameter(ThemeSnackbarPreviewProvider::class) input: Pair<Boolean, ProtonSnackbarType>
) {
    PassTheme(isDark = input.first) {
        Surface {
            PassSnackbar(
                type = input.second,
                message = previewSnackbarData.message,
                actionLabel = previewSnackbarData.actionLabel,
                performAction = previewSnackbarData::performAction,
                dismiss = previewSnackbarData::dismiss
            )
        }
    }
}
