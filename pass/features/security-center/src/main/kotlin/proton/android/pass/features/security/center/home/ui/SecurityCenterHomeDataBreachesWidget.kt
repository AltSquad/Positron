/*
 * Copyright (c) 2024-2026 Proton AG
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

package proton.android.pass.features.security.center.home.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import kotlinx.datetime.Instant
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.composecomponents.impl.R as CompR
import proton.android.pass.composecomponents.impl.icon.PassPlusIcon
import proton.android.pass.composecomponents.impl.modifiers.compatOverlayBlur
import proton.android.pass.composecomponents.impl.utils.passFormattedDateText
import proton.android.pass.features.security.center.R
import proton.android.pass.features.security.center.shared.ui.DateUtils

@[Composable Suppress("FunctionMaxLength")]
internal fun SecurityCenterHomeDataBreachesWidget(
    modifier: Modifier = Modifier,
    onActionClick: () -> Unit,
    dataBreachedSite: String,
    dataBreachedTime: Long,
    dataBreachedEmail: String,
    dataBreachedPassword: String
) {
    val colorScheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = colorScheme.errorContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(space = Spacing.mediumSmall)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = stringResource(id = R.string.security_center_home_widget_breaches_title),
                    color = colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold
                )
                PassPlusIcon()
            }

            Text(
                text = stringResource(id = R.string.security_center_home_widget_breaches_subtitle),
                color = colorScheme.onErrorContainer.copy(alpha = 0.85f),
                style = MaterialTheme.typography.bodyMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.small)
            ) {
                Surface(
                    shape = CircleShape,
                    color = colorScheme.onErrorContainer.copy(alpha = 0.14f)
                ) {
                    Icon(
                        modifier = Modifier
                            .padding(8.dp)
                            .size(20.dp),
                        painter = painterResource(id = CompR.drawable.ic_union_filled),
                        contentDescription = null,
                        tint = colorScheme.onErrorContainer
                    )
                }

                Column {
                    Text(
                        text = dataBreachedSite,
                        style = MaterialTheme.typography.titleSmall,
                        color = colorScheme.onErrorContainer
                    )
                    Text(
                        text = DateUtils.formatDate(dataBreachedTime.toInt()).getOrElse {
                            passFormattedDateText(
                                endInstant = Instant.fromEpochSeconds(dataBreachedTime)
                            )
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = colorScheme.onErrorContainer.copy(alpha = 0.8f)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = colorScheme.onErrorContainer.copy(alpha = 0.10f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(all = Spacing.medium),
                    verticalArrangement = Arrangement.spacedBy(space = Spacing.small)
                ) {
                    BreachRow(
                        labelResId = CompR.string.email_address,
                        value = dataBreachedEmail
                    )
                    BreachRow(
                        labelResId = CompR.string.password,
                        value = dataBreachedPassword
                    )
                }
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.error,
                    contentColor = colorScheme.onError
                ),
                onClick = onActionClick
            ) {
                Text(text = stringResource(id = CompR.string.action_view_details))
            }
        }
    }
}

@Composable
private fun BreachRow(
    modifier: Modifier = Modifier,
    @StringRes labelResId: Int,
    value: String
) {
    val colorScheme = MaterialTheme.colorScheme
    Column(modifier = modifier) {
        Text(
            text = stringResource(id = labelResId),
            color = colorScheme.onErrorContainer.copy(alpha = 0.8f),
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            modifier = Modifier
                .compatOverlayBlur(
                    blurRadius = 4.dp,
                    fallbackColor = colorScheme.errorContainer
                )
                .padding(1.dp),
            text = value,
            color = colorScheme.onErrorContainer,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@[Preview Composable Suppress("FunctionMaxLength")]
fun SecurityCenterHomeDataBreachesWidgetPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            SecurityCenterHomeDataBreachesWidget(
                dataBreachedSite = "breached.site.com",
                dataBreachedTime = 1_664_195_804,
                dataBreachedEmail = "email@proton.me",
                dataBreachedPassword = "********",
                onActionClick = {}
            )
        }
    }
}
