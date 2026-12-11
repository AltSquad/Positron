/*
 * Copyright (c) 2024-2026 Proton AG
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

package proton.android.pass.composecomponents.impl.bottombar

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import me.proton.core.presentation.R
import proton.android.pass.commonpresentation.api.bars.bottom.home.presentation.BottomBarSelection
import proton.android.pass.commonpresentation.api.bars.bottom.home.presentation.HomeBottomBarEvent
import proton.android.pass.commonpresentation.api.bars.bottom.home.presentation.HomeBottomBarState
import proton.android.pass.commonpresentation.api.bars.bottom.home.presentation.HomeBottomBarViewModel
import proton.android.pass.commonpresentation.impl.bars.bottom.home.presentation.HomeBottomBarViewModelImpl
import proton.android.pass.commonui.api.LocalAppearanceConfig
import proton.android.pass.commonui.api.NavBarStyle
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.ThemePreviewProvider
import proton.android.pass.domain.PlanType
import proton.android.pass.preferences.monitor.MonitorStatusPreference
import proton.android.pass.composecomponents.impl.R as CompR

@Composable
fun PassHomeBottomBar(
    modifier: Modifier = Modifier,
    selection: BottomBarSelection,
    showExplore: Boolean,
    onEvent: (HomeBottomBarEvent) -> Unit,
    viewModel: HomeBottomBarViewModel = hiltViewModel<HomeBottomBarViewModelImpl>()
) = with(viewModel) {
    val state by state.collectAsStateWithLifecycle()

    HomeBottomBarContent(
        modifier = modifier,
        selection = selection,
        showExplore = showExplore,
        onEvent = onEvent,
        state = state
    )
}

@Composable
fun HomeBottomBarContent(
    modifier: Modifier = Modifier,
    selection: BottomBarSelection,
    showExplore: Boolean,
    onEvent: (HomeBottomBarEvent) -> Unit,
    state: HomeBottomBarState
) = with(state) {
    val density = LocalDensity.current
    val imeBottom = WindowInsets.ime.getBottom(density)
    val isKeyboardAffectingBottom = imeBottom > 0

    val navigationBarsPadding = WindowInsets.navigationBars
        .asPaddingValues()
        .calculateBottomPadding()

    val bottomPadding by animateDpAsState(
        targetValue = if (isKeyboardAffectingBottom) 8.dp else navigationBarsPadding + 10.dp,
        animationSpec = tween(durationMillis = 260),
        label = "BottomBarPadding"
    )

    val colorScheme = MaterialTheme.colorScheme
    val navBarStyle = LocalAppearanceConfig.current.navBarStyle
    val isExpressive = navBarStyle == NavBarStyle.EXPRESSIVE

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(if (isExpressive) Color.Transparent else colorScheme.surfaceContainer)
            .then(
                if (isExpressive) {
                    Modifier.padding(start = 20.dp, end = 20.dp, top = 6.dp, bottom = bottomPadding)
                } else {
                    Modifier.padding(bottom = if (isKeyboardAffectingBottom) 0.dp else navigationBarsPadding)
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = if (isExpressive) RoundedCornerShape(32.dp) else RoundedCornerShape(0.dp),
            color = if (isExpressive) colorScheme.surfaceContainerHigh else colorScheme.surfaceContainer,
            tonalElevation = 3.dp,
            shadowElevation = if (isExpressive) 6.dp else 0.dp,
            border = if (isExpressive) {
                BorderStroke(1.dp, colorScheme.outlineVariant.copy(alpha = 0.25f))
            } else {
                null
            }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isExpressive) 60.dp else 68.dp)
                    .padding(horizontal = if (isExpressive) 8.dp else 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                if (false && showExplore) {
                    ExpressiveNavPillItem(
                        selected = selection == BottomBarSelection.Home,
                        onClick = { onEvent(HomeBottomBarEvent.OnHomeSelected) }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_proton_list_bullets),
                            contentDescription = stringResource(CompR.string.bottom_bar_list_items_icon_content_description)
                        )
                    }

                    ExpressiveNavPillItem(
                        selected = selection == BottomBarSelection.SecurityCenter,
                        onClick = { onEvent(HomeBottomBarEvent.OnSecurityCenterSelected) }
                    ) {
                        PassHomeBottomBarMonitorIcon(
                            planType = planType,
                            monitorStatus = monitorStatus
                        )
                    }

                    ExpressiveCreatePillButton(
                        onClick = { onEvent(HomeBottomBarEvent.OnNewItemSelected) }
                    )

                    ExpressiveNavPillItem(
                        selected = selection == BottomBarSelection.Explore,
                        onClick = { onEvent(HomeBottomBarEvent.OnExploreSelected) }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_proton_grid_2),
                            contentDescription = stringResource(CompR.string.bottom_bar_explore_icon_content_description)
                        )
                    }

                    ExpressiveNavPillItem(
                        modifier = Modifier.testTag(BottomBarTestTag.PROFILE_TEST_TAG),
                        selected = selection == BottomBarSelection.Profile,
                        onClick = { onEvent(HomeBottomBarEvent.OnProfileSelected) }
                    ) {
                        ProfileBottomBarIcon(planType = planType)
                    }
                } else {
                    ExpressiveNavPillItem(
                        selected = selection == BottomBarSelection.Home,
                        onClick = { onEvent(HomeBottomBarEvent.OnHomeSelected) }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_proton_list_bullets),
                            contentDescription = stringResource(CompR.string.bottom_bar_list_items_icon_content_description)
                        )
                    }

                    ExpressiveCreatePillButton(
                        onClick = { onEvent(HomeBottomBarEvent.OnNewItemSelected) }
                    )

                    ExpressiveNavPillItem(
                        selected = selection == BottomBarSelection.SecurityCenter,
                        onClick = { onEvent(HomeBottomBarEvent.OnSecurityCenterSelected) }
                    ) {
                        PassHomeBottomBarMonitorIcon(
                            planType = planType,
                            monitorStatus = monitorStatus
                        )
                    }

                    ExpressiveNavPillItem(
                        modifier = Modifier.testTag(BottomBarTestTag.PROFILE_TEST_TAG),
                        selected = selection == BottomBarSelection.Profile,
                        onClick = { onEvent(HomeBottomBarEvent.OnProfileSelected) }
                    ) {
                        ProfileBottomBarIcon(planType = planType)
                    }
                }
            }
        }
    }
}

@Composable
private fun ExpressiveNavPillItem(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val colorScheme = MaterialTheme.colorScheme
    val pillWidth by animateDpAsState(
        targetValue = if (selected) 58.dp else 44.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "NavPillWidth"
    )
    val iconScale by animateFloatAsState(
        targetValue = if (selected) 1.08f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "NavIconScale"
    )
    val pillColor by animateColorAsState(
        targetValue = if (selected) colorScheme.secondaryContainer else Color.Transparent,
        animationSpec = tween(durationMillis = 220),
        label = "NavPillColor"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) colorScheme.onSecondaryContainer else colorScheme.onSurfaceVariant,
        animationSpec = tween(durationMillis = 220),
        label = "NavContentColor"
    )

    Box(
        modifier = modifier
            .width(pillWidth)
            .height(44.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(pillColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            androidx.compose.material.LocalContentColor provides contentColor
        ) {
            Box(modifier = Modifier.scale(iconScale)) {
                icon()
            }
        }
    }
}

@Composable
private fun ExpressiveCreatePillButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val colorScheme = MaterialTheme.colorScheme

    val isExpressive = LocalAppearanceConfig.current.navBarStyle == NavBarStyle.EXPRESSIVE
    Surface(
        modifier = modifier
            .size(width = if (isExpressive) 48.dp else 52.dp, height = if (isExpressive) 42.dp else 40.dp)
            .clip(if (isExpressive) CircleShape else RoundedCornerShape(16.dp))
            .clickable {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onClick()
            },
        shape = if (isExpressive) CircleShape else RoundedCornerShape(16.dp),
        color = if (isExpressive) colorScheme.primary else colorScheme.primaryContainer,
        contentColor = if (isExpressive) colorScheme.onPrimary else colorScheme.onPrimaryContainer
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(R.drawable.ic_proton_plus),
                contentDescription = stringResource(CompR.string.bottom_bar_add_item_icon_content_description)
            )
        }
    }
}

object BottomBarTestTag {
    const val PROFILE_TEST_TAG = "profile"
}

@[Preview Composable]
fun HomeBottomBarContentPreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            HomeBottomBarContent(
                selection = BottomBarSelection.Home,
                showExplore = false,
                onEvent = {},
                state = HomeBottomBarState(
                    planType = PlanType.Unknown(),
                    monitorStatus = MonitorStatusPreference.NoIssues
                )
            )
        }
    }
}

@[Preview Composable]
fun HomeBottomBarContentWithExplorePreview(@PreviewParameter(ThemePreviewProvider::class) isDark: Boolean) {
    PassTheme(isDark = isDark) {
        Surface {
            HomeBottomBarContent(
                selection = BottomBarSelection.Home,
                showExplore = true,
                onEvent = {},
                state = HomeBottomBarState(
                    planType = PlanType.Unknown(),
                    monitorStatus = MonitorStatusPreference.NoIssues
                )
            )
        }
    }
}
