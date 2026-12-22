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

package proton.android.pass.features.onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import proton.android.pass.commonui.api.BrowserUtils.openWebsite
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.brand.AltSquadFooter

@Composable
fun OnBoardingPageV2(
    modifier: Modifier = Modifier,
    onBoardingPageData: OnBoardingPageUiState,
    onMainButtonClick: (OnBoardingPageName) -> Unit,
    onSkipButtonClick: (OnBoardingPageName) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.mediumLarge),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.small)
        ) {
            Spacer(modifier = Modifier.height(56.dp))
            Spacer(modifier = Modifier.weight(0.5f))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = colorScheme.surfaceContainerLow
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.medium, vertical = Spacing.large),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        onBoardingPageData.image(this@Column)
                    }

                    Spacer(modifier = Modifier.height(Spacing.mediumLarge))

                    Text(
                        color = colorScheme.onSurface,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.W700
                        ),
                        text = onBoardingPageData.title,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(Spacing.small))

                    Text(
                        text = onBoardingPageData.subtitle,
                        color = colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                modifier = Modifier
                    .testTag(OnBoardingPageTestTag.mainButton)
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ),
                onClick = { onMainButtonClick(onBoardingPageData.page) }
            ) {
                Text(
                    text = onBoardingPageData.mainButton,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.W600
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }

            if (onBoardingPageData.showVideoTutorialButton) {
                val context = LocalContext.current
                OutlinedButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(28.dp),
                    border = BorderStroke(1.dp, colorScheme.outlineVariant),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = colorScheme.surfaceContainerLow,
                        contentColor = colorScheme.onSurface
                    ),
                    onClick = { openWebsite(context, PASS_TUTORIAL) }
                ) {
                    Text(
                        text = stringResource(R.string.on_boarding_tutorial_v2),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.W600
                        ),
                        maxLines = 1
                    )
                }
            } else {
                Spacer(modifier = Modifier.height(52.dp))
            }

            AltSquadFooter(
                modifier = Modifier.padding(top = Spacing.extraSmall, bottom = Spacing.small),
                showProtonAttribution = false
            )
        }

        if (onBoardingPageData.showSkipButton) {
            TextButton(
                modifier = Modifier
                    .testTag(OnBoardingPageTestTag.skipButton)
                    .padding(horizontal = Spacing.medium, vertical = Spacing.small)
                    .align(alignment = Alignment.TopEnd)
                    .statusBarsPadding()
                    .height(44.dp),
                shape = RoundedCornerShape(22.dp),
                onClick = { onSkipButtonClick(onBoardingPageData.page) }
            ) {
                Text(
                    text = stringResource(R.string.on_boarding_skip),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    color = colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.W600
                    )
                )
            }
        }
    }
}
