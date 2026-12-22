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

package proton.android.pass.features.security.center.shared.ui.rows

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.commonui.api.ThemePairPreviewProvider
import proton.android.pass.commonui.api.applyIf
import proton.android.pass.composecomponents.impl.R as CompR
import proton.android.pass.composecomponents.impl.counter.CounterText
import proton.android.pass.composecomponents.impl.icon.PassPlusIcon
import proton.android.pass.composecomponents.impl.modifiers.placeholder
import proton.android.pass.features.security.center.shared.ui.counters.SecurityCenterCounterIcon

@Composable
internal fun SecurityCenterRowLayout(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String? = null,
    isClickable: Boolean,
    isLoading: Boolean = false,
    accentBackgroundColor: Color? = null,
    titleColor: Color = MaterialTheme.colorScheme.onSurface,
    subtitleColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    chevronTintColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    displayChevronWhenClickable: Boolean = true,
    onClick: (() -> Unit)? = null,
    leadingContent: @Composable (RowScope.() -> Unit)? = null,
    trailingContent: @Composable (RowScope.() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .applyIf(
                condition = accentBackgroundColor != null,
                ifTrue = { background(color = accentBackgroundColor ?: Color.Transparent) }
            )
            .applyIf(
                condition = isClickable && onClick != null,
                ifTrue = { clickable(onClick = { onClick?.invoke() }) }
            )
            .padding(horizontal = Spacing.medium, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.mediumSmall)
    ) {
        leadingContent?.invoke(this)

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = titleColor
            )
            subtitle?.let {
                Text(
                    modifier = Modifier.applyIf(
                        condition = isLoading,
                        ifTrue = { fillMaxWidth().placeholder() }
                    ),
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = subtitleColor
                )
            }
        }

        trailingContent?.invoke(this)

        if (displayChevronWhenClickable && isClickable) {
            Icon(
                modifier = Modifier.size(12.dp),
                painter = painterResource(CompR.drawable.ic_chevron_tiny_right),
                contentDescription = null,
                tint = chevronTintColor
            )
        } else {
            Spacer(modifier = Modifier.size(12.dp))
        }
    }
}

@Composable
internal fun SecurityCenterCounterRow(
    modifier: Modifier = Modifier,
    model: SecurityCenterCounterRowModel,
    onClick: (() -> Unit)? = null
) = when (model) {
    is SecurityCenterCounterRowModel.Alert -> {
        SecurityCenterRowLayout(
            modifier = modifier,
            title = model.title,
            subtitle = model.subtitle,
            isClickable = model.isClickable,
            onClick = onClick,
            titleColor = model.getCounterTextColor(),
            subtitleColor = model.getCounterTextColor().copy(alpha = 0.85f),
            accentBackgroundColor = model.getAccentBackgroundColor(),
            leadingContent = {
                SecurityCenterCounterIcon(
                    icon = model.getCounterIcon(),
                    iconColor = model.getCounterIconColor(),
                    iconBackgroundColor = model.getCounterIconBackgroundColor(),
                    shape = model.counterIconShape
                )
            },
            trailingContent = {
                CounterText(
                    text = model.counterText,
                    backgroundColor = model.getCounterTextBackgroundColor(),
                    textColor = model.getCounterTextColor()
                )
            },
            chevronTintColor = model.getCounterTextColor()
        )
    }

    is SecurityCenterCounterRowModel.Indicator -> {
        SecurityCenterRowLayout(
            modifier = modifier,
            title = model.title,
            subtitle = model.subtitle,
            isClickable = model.isClickable,
            onClick = onClick,
            accentBackgroundColor = model.getAccentBackgroundColor(),
            leadingContent = {
                SecurityCenterCounterIcon(
                    icon = model.getCounterIcon(),
                    iconColor = model.getCounterIconColor(),
                    iconBackgroundColor = model.getCounterIconBackgroundColor()
                )
            },
            trailingContent = {
                CounterText(
                    text = model.counterText,
                    backgroundColor = model.getCounterTextBackgroundColor(),
                    textColor = model.getCounterTextColor()
                )
            },
            chevronTintColor = model.getCounterTextColor()
        )
    }

    is SecurityCenterCounterRowModel.Standard -> {
        SecurityCenterRowLayout(
            modifier = modifier,
            title = model.title,
            subtitle = model.subtitle,
            isClickable = model.isClickable,
            accentBackgroundColor = MaterialTheme.colorScheme.primaryContainer
                .copy(alpha = 0.45f)
                .takeIf { model.showPassPlusIcon },
            onClick = onClick,
            trailingContent = {
                CounterText(
                    text = model.counterText,
                    backgroundColor = model.getCounterTextBackgroundColor(),
                    textColor = model.getCounterTextColor()
                )
                if (model.showPassPlusIcon) {
                    PassPlusIcon()
                }
            }
        )
    }

    is SecurityCenterCounterRowModel.Success -> {
        SecurityCenterRowLayout(
            modifier = modifier,
            title = model.title,
            subtitle = model.subtitle,
            isClickable = model.isClickable,
            subtitleColor = model.getSubtitleColor(),
            onClick = onClick,
            leadingContent = {
                SecurityCenterCounterIcon(
                    icon = model.getCounterIcon(),
                    iconColor = model.getCounterIconColor(),
                    iconBackgroundColor = model.getCounterIconBackgroundColor()
                )
            }
        )
    }

    is SecurityCenterCounterRowModel.Loading ->
        SecurityCenterRowLayout(
            modifier = modifier,
            title = model.title,
            subtitle = "",
            isClickable = model.isClickable,
            isLoading = true,
            onClick = onClick,
            leadingContent = {}
        )
}

@Stable
internal sealed interface SecurityCenterCounterRowModel {

    val counterText: String
    val isClickable: Boolean

    @Stable
    data class Alert(
        internal val title: String,
        internal val subtitle: String,
        private val count: Int
    ) : SecurityCenterCounterRowModel {

        override val counterText: String = count.toString()
        override val isClickable: Boolean = count > 0
        internal val counterIconShape: Shape = CircleShape

        @Composable
        internal fun getCounterTextBackgroundColor(): Color =
            MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.14f)

        @Composable
        internal fun getCounterTextColor(): Color = MaterialTheme.colorScheme.onErrorContainer

        @Composable
        internal fun getAccentBackgroundColor(): Color = MaterialTheme.colorScheme.errorContainer

        @Composable
        @DrawableRes
        internal fun getCounterIcon(): Int = CompR.drawable.ic_exclamation_mark

        @Composable
        internal fun getCounterIconColor(): Color = MaterialTheme.colorScheme.onError

        @Composable
        internal fun getCounterIconBackgroundColor(): Color = MaterialTheme.colorScheme.error
    }

    @Stable
    data class Indicator(
        internal val title: String,
        internal val subtitle: String,
        private val count: Int?
    ) : SecurityCenterCounterRowModel {

        override val counterText: String = count?.toString() ?: "-"
        override val isClickable: Boolean = if (count == null) false else count > 0

        @Composable
        internal fun getCounterTextBackgroundColor(): Color = when (count) {
            null -> MaterialTheme.colorScheme.secondaryContainer
            0 -> MaterialTheme.colorScheme.primaryContainer
            else -> MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.14f)
        }

        @Composable
        internal fun getCounterTextColor(): Color = when (count) {
            null -> MaterialTheme.colorScheme.onSecondaryContainer
            0 -> MaterialTheme.colorScheme.onPrimaryContainer
            else -> MaterialTheme.colorScheme.onTertiaryContainer
        }

        @Composable
        internal fun getAccentBackgroundColor(): Color? = when (count) {
            null,
            0 -> null
            else -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f)
        }

        @Composable
        @DrawableRes
        internal fun getCounterIcon(): Int = when (count) {
            null,
            0 -> CompR.drawable.ic_checkmark
            else -> CompR.drawable.ic_exclamation_mark
        }

        @Composable
        internal fun getCounterIconColor(): Color = when (count) {
            null -> MaterialTheme.colorScheme.onSecondaryContainer
            0 -> MaterialTheme.colorScheme.onPrimary
            else -> MaterialTheme.colorScheme.onTertiary
        }

        @Composable
        internal fun getCounterIconBackgroundColor(): Color = when (count) {
            null -> MaterialTheme.colorScheme.secondaryContainer
            0 -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.tertiary
        }
    }

    @Stable
    data class Standard(
        internal val title: String,
        internal val subtitle: String,
        private val count: Int?,
        internal val showPassPlusIcon: Boolean
    ) : SecurityCenterCounterRowModel {

        override val counterText: String = count?.toString() ?: "-"
        override val isClickable: Boolean = if (showPassPlusIcon || count == null) {
            false
        } else {
            count > 0
        }

        @Composable
        internal fun getCounterTextBackgroundColor(): Color = MaterialTheme.colorScheme.surfaceContainerHigh

        @Composable
        internal fun getCounterTextColor(): Color = MaterialTheme.colorScheme.onSurface
    }

    @Stable
    data class Success(
        internal val title: String,
        internal val subtitle: String
    ) : SecurityCenterCounterRowModel {

        override val counterText: String = ""
        override val isClickable: Boolean = true

        @Composable
        internal fun getSubtitleColor(): Color = MaterialTheme.colorScheme.primary

        @Composable
        @DrawableRes
        internal fun getCounterIcon(): Int = CompR.drawable.ic_checkmark

        @Composable
        internal fun getCounterIconColor(): Color = MaterialTheme.colorScheme.onPrimary

        @Composable
        internal fun getCounterIconBackgroundColor(): Color = MaterialTheme.colorScheme.primary
    }

    @Stable
    data class Loading(
        internal val title: String
    ) : SecurityCenterCounterRowModel {

        override val counterText: String = ""
        override val isClickable: Boolean = false
    }
}

internal class ThemeSecurityCenterCounterRowPreviewProvider :
    ThemePairPreviewProvider<SecurityCenterCounterRowModel>(
        SecurityCenterCounterRowPreviewProvider()
    )

@Preview
@Composable
internal fun SecurityCenterCounterRowPreview(
    @PreviewParameter(ThemeSecurityCenterCounterRowPreviewProvider::class)
    input: Pair<Boolean, SecurityCenterCounterRowModel>
) {
    PassTheme(isDark = input.first) {
        Surface {
            SecurityCenterCounterRow(model = input.second)
        }
    }
}
