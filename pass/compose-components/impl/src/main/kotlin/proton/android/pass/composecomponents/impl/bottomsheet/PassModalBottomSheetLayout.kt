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

package proton.android.pass.composecomponents.impl.bottomsheet

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetState
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material.rememberModalBottomSheetState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.google.accompanist.navigation.material.ExperimentalMaterialNavigationApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import proton.android.pass.commonui.api.PassTheme
import proton.android.pass.log.api.PassLogger
import proton.android.pass.navigation.api.PassBottomSheetNavigator
import kotlin.coroutines.cancellation.CancellationException

private const val TAG = "PassBottomSheetBackHandler"

@Composable
private fun Material3SheetDragHandle() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(36.dp)
                .height(4.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
        )
    }
}

@ExperimentalMaterialApi
@Composable
fun PassModalBottomSheetLayout(
    modifier: Modifier = Modifier,
    sheetContent: @Composable ColumnScope.() -> Unit,
    sheetState: ModalBottomSheetState = rememberModalBottomSheetState(
        initialValue = ModalBottomSheetValue.Hidden,
        skipHalfExpanded = true
    ),
    content: @Composable () -> Unit
) {
    ModalBottomSheetLayout(
        modifier = modifier,
        sheetState = sheetState,
        sheetContent = {
            Material3SheetDragHandle()
            sheetContent()
        },
        sheetShape = PassTheme.shapes.bottomsheetShape,
        sheetElevation = 0.dp,
        sheetBackgroundColor = MaterialTheme.colorScheme.surfaceContainerLow,
        sheetContentColor = MaterialTheme.colorScheme.onSurface,
        scrimColor = MaterialTheme.colorScheme.scrim.copy(alpha = 0.36f),
        content = content
    )
}

@OptIn(ExperimentalMaterialNavigationApi::class)
@Composable
fun PassModalBottomSheetLayout(
    bottomSheetNavigator: PassBottomSheetNavigator,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) = with(bottomSheetNavigator) {
    ModalBottomSheetLayout(
        sheetState = sheetState,
        sheetContent = {
            Material3SheetDragHandle()
            sheetContent()
        },
        modifier = modifier,
        sheetShape = PassTheme.shapes.bottomsheetShape,
        sheetElevation = 0.dp,
        sheetBackgroundColor = MaterialTheme.colorScheme.surfaceContainerLow,
        sheetContentColor = MaterialTheme.colorScheme.onSurface,
        scrimColor = MaterialTheme.colorScheme.scrim.copy(alpha = 0.36f),
        content = content
    )
}

@Composable
fun PassBottomSheetBackHandler(bottomSheetState: ModalBottomSheetState) {
    val coroutineScope: CoroutineScope = rememberCoroutineScope()

    // We're not using BackHandler enable property here so we can preserve the order of the
    // back handlers and the app drawer doesn't close before bottom sheets are dismissed
    if (bottomSheetState.isVisible) {
        BackHandler {
            coroutineScope.launch {
                try {
                    bottomSheetState.hide()
                } catch (e: CancellationException) {
                    PassLogger.d(TAG, e, "Bottom sheet hidden animation interrupted")
                }
            }
        }
    }
}
