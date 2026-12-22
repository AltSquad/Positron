/*
 * Copyright (c) 2025-2026 Proton AG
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

package proton.android.pass.features.welcome

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.brand.AltSquadFooter
import proton.android.pass.composecomponents.impl.brand.PositronBrandLockup
import proton.android.pass.features.onboarding.R

val onboardingSlides = listOf(
    Triple(
        R.string.onboarding_slide_1_title,
        R.string.onboarding_slide_1_subtitle,
        R.drawable.onboarding_slide_1
    ),
    Triple(
        R.string.onboarding_slide_2_title,
        R.string.onboarding_slide_2_subtitle,
        R.drawable.onboarding_slide_2
    ),
    Triple(
        R.string.onboarding_slide_3_title,
        R.string.onboarding_slide_3_subtitle,
        R.drawable.onboarding_slide_3
    ),
    Triple(
        R.string.onboarding_slide_4_title,
        R.string.onboarding_slide_4_subtitle,
        R.drawable.onboarding_slide_4
    )
)

@Composable
internal fun WelcomeContent(
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { onboardingSlides.size }
    ),
    onSignUp: () -> Unit,
    onSignIn: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorScheme.surface)
            .systemBarsPadding()
            .imePadding()
            .padding(horizontal = Spacing.medium),
        verticalArrangement = Arrangement.spacedBy(Spacing.small),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(Spacing.small))
        PositronBrandLockup(
            logoSize = 40.dp,
            showTagline = true
        )
        LineIndicator(pagerState = pagerState)

        val coroutineScope = rememberCoroutineScope()
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        val screenWidth = size.width
                        coroutineScope.launch {
                            if (offset.x < screenWidth / 2) {
                                if (pagerState.currentPage > 0) {
                                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                }
                            } else {
                                if (pagerState.currentPage < pagerState.pageCount - 1) {
                                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                }
                            }
                        }
                    }
                }
        ) {
            HorizontalPager(
                modifier = Modifier.fillMaxSize(),
                state = pagerState,
                pageSpacing = Spacing.medium
            ) { page ->
                val (titleRes, subtitleRes, imageRes) = onboardingSlides[page]
                val configuration = LocalConfiguration.current
                val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(28.dp),
                    color = colorScheme.surfaceContainerLow
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .then(if (isLandscape) Modifier.verticalScroll(rememberScrollState()) else Modifier)
                            .padding(horizontal = Spacing.medium, vertical = Spacing.large),
                        verticalArrangement = Arrangement.spacedBy(Spacing.small),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(titleRes),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.W700
                            ),
                            color = colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = stringResource(subtitleRes),
                            style = MaterialTheme.typography.bodyLarge,
                            color = colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(Spacing.small))
                        Box(
                            modifier = Modifier
                                .weight(1f, fill = true)
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = imageRes),
                                contentDescription = stringResource(titleRes),
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(Spacing.small))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.small)
        ) {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ),
                onClick = onSignUp
            ) {
                Text(
                    text = stringResource(R.string.create_an_account_button),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.W600
                    ),
                    maxLines = 1
                )
            }
            OutlinedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(28.dp),
                border = BorderStroke(1.dp, colorScheme.outlineVariant),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = colorScheme.surfaceContainerLow,
                    contentColor = colorScheme.onSurface
                ),
                onClick = onSignIn
            ) {
                Text(
                    text = stringResource(R.string.sign_in_button),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.W600
                    ),
                    maxLines = 1
                )
            }
        }

        AltSquadFooter(
            modifier = Modifier.padding(top = Spacing.extraSmall, bottom = Spacing.medium),
            showProtonAttribution = true
        )
    }
}

@Preview
@Composable
fun WelcomeContentSlide0Preview() {
    PassTheme(isDark = true) {
        Surface {
            WelcomeContent(
                pagerState = rememberPagerState(
                    initialPage = 0,
                    pageCount = { onboardingSlides.size }
                ),
                onSignUp = {},
                onSignIn = {}
            )
        }
    }
}

@Preview
@Composable
fun WelcomeContentSlide1Preview() {
    PassTheme(isDark = false) {
        Surface {
            WelcomeContent(
                pagerState = rememberPagerState(
                    initialPage = 1,
                    pageCount = { onboardingSlides.size }
                ),
                onSignUp = {},
                onSignIn = {}
            )
        }
    }
}

@Preview
@Composable
fun WelcomeContentSlide2Preview() {
    PassTheme(isDark = true) {
        Surface {
            WelcomeContent(
                pagerState = rememberPagerState(
                    initialPage = 2,
                    pageCount = { onboardingSlides.size }
                ),
                onSignUp = {},
                onSignIn = {}
            )
        }
    }
}

@Preview
@Composable
fun WelcomeContentSlide3Preview() {
    PassTheme(isDark = true) {
        Surface {
            WelcomeContent(
                pagerState = rememberPagerState(
                    initialPage = 3,
                    pageCount = { onboardingSlides.size }
                ),
                onSignUp = {},
                onSignIn = {}
            )
        }
    }
}
