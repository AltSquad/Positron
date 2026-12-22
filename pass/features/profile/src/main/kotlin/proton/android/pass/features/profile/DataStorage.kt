/*
 * Copyright (c) 2025-2026 Proton AG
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

package proton.android.pass.features.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import java.util.Locale
import me.proton.core.presentation.R as CoreR
import proton.android.pass.common.api.FileSizeUtil.toHumanReadableSize
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePairPreviewProvider
import proton.android.pass.commonui.api.applyIf

@Composable
internal fun DataStorage(
    modifier: Modifier = Modifier,
    state: DataStorageState,
    onClick: (Boolean) -> Unit
) {
    if (state.shouldDisplay) {
        val colorScheme = MaterialTheme.colorScheme
        val used = remember(state.used) {
            toHumanReadableSize(state.used)
        }
        val quota = remember(state.quota) {
            toHumanReadableSize(state.quota)
        }
        val percentage = remember(state.used, state.quota) {
            if (state.quota > 0) {
                state.used.coerceAtLeast(0).toFloat() / state.quota.coerceAtLeast(1)
                    .toFloat() * 100
            } else {
                0f
            }.coerceIn(0f, 100f)
        }
        val color = when {
            percentage >= HIGH_THRESHOLD -> colorScheme.error
            percentage >= LOW_THRESHOLD -> colorScheme.tertiary
            else -> PassTheme.colors.signalSuccess
        }

        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = colorScheme.surfaceContainerLow
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .applyIf(
                        condition = percentage >= HIGH_THRESHOLD,
                        ifTrue = { clickable { onClick(state.canUpgrade) } }
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.profile_storage_data_title),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.height(IntrinsicSize.Min),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.small)
                ) {
                    val amount = stringResource(R.string.profile_storage_amount, used, quota)
                    Text(
                        text = "$amount (${String.format(Locale.getDefault(), "%.1f", percentage)}%)",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (percentage < LOW_THRESHOLD) colorScheme.onSurface else color
                    )

                    if (percentage < HIGH_THRESHOLD) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            progress = { percentage / 100f },
                            color = color,
                            trackColor = color.copy(alpha = 0.2f),
                            strokeWidth = 3.dp
                        )
                    } else {
                        Icon(
                            modifier = Modifier.size(20.dp),
                            painter = painterResource(CoreR.drawable.ic_proton_exclamation_circle_filled),
                            contentDescription = null,
                            tint = color
                        )
                    }
                }
            }
        }
    }
}

private const val LOW_THRESHOLD = 75f
private const val HIGH_THRESHOLD = 95f

class DataStoragePreviewProvider : PreviewParameterProvider<Int> {
    override val values: Sequence<Int>
        get() = sequence {
            yield(253)
            yield(821)
            yield(1 * 1024)
        }
}

class ThemeDataStorageProvider :
    ThemePairPreviewProvider<Int>(DataStoragePreviewProvider())

@Preview
@Composable
fun DataStoragePreview(@PreviewParameter(ThemeDataStorageProvider::class) input: Pair<Boolean, Int>) {
    PassTheme(isDark = input.first) {
        Surface {
            DataStorage(
                state = DataStorageState(
                    shouldDisplay = true,
                    canUpgrade = true,
                    used = input.second.toLong(),
                    quota = 1 * 1024
                ),
                onClick = {}
            )
        }
    }
}
