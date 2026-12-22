/*
 * Copyright (c) 2023-2026 Proton AG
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

package proton.android.pass.features.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import me.proton.core.presentation.R as CoreR
import proton.android.pass.commonui.api.Spacing
import proton.android.pass.composecomponents.impl.container.Circle
import proton.android.pass.composecomponents.impl.dialogs.ConfirmDialog
import proton.android.pass.composecomponents.impl.topbar.BackArrowTopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogViewContent(
    modifier: Modifier = Modifier,
    content: LogViewUiState,
    onUpClick: () -> Unit,
    onShareLogsClick: () -> Unit,
    onClearLogsClick: () -> Unit,
    onRefreshLogs: () -> Unit,
    onLoadOlderLogsClick: () -> Unit,
    onClearLogsDismiss: () -> Unit,
    onClearLogsConfirm: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    Scaffold(
        modifier = modifier.systemBarsPadding(),
        containerColor = colorScheme.surface,
        topBar = {
            BackArrowTopAppBar(
                title = stringResource(R.string.view_logs_title),
                onUpClick = onUpClick,
                actions = {
                    Circle(
                        modifier = Modifier
                            .padding(vertical = Spacing.extraSmall)
                            .padding(end = Spacing.small),
                        backgroundColor = colorScheme.errorContainer,
                        onClick = onClearLogsClick
                    ) {
                        Icon(
                            painter = painterResource(CoreR.drawable.ic_proton_trash),
                            contentDescription = stringResource(R.string.view_logs_clear_logs),
                            tint = colorScheme.onErrorContainer
                        )
                    }
                    Circle(
                        modifier = Modifier.padding(vertical = Spacing.extraSmall),
                        backgroundColor = colorScheme.primaryContainer,
                        onClick = onShareLogsClick
                    ) {
                        Icon(
                            painter = painterResource(CoreR.drawable.ic_proton_arrow_up_from_square),
                            contentDescription = stringResource(R.string.view_logs_share_logs),
                            tint = colorScheme.onPrimaryContainer
                        )
                    }
                }
            )
        }
    ) { contentPadding ->
        PullToRefreshBox(
            isRefreshing = content.isRefreshing,
            onRefresh = onRefreshLogs,
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .background(colorScheme.surface)
        ) {
            if (content.lines.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = stringResource(R.string.view_logs_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(Spacing.medium),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(
                        items = content.lines,
                        key = { line -> line.id }
                    ) { line ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = colorScheme.surfaceContainerLow
                        ) {
                            SelectionContainer {
                                Text(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 6.dp),
                                    text = line.text,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontFamily = FontFamily.Monospace
                                    ),
                                    color = colorScheme.onSurface
                                )
                            }
                        }
                    }

                    if (content.hasOlderLogs || content.isLoadingOlder) {
                        item(key = "load-older") {
                            FilledTonalButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = Spacing.small),
                                enabled = !content.isLoadingOlder,
                                shape = RoundedCornerShape(20.dp),
                                onClick = onLoadOlderLogsClick
                            ) {
                                Text(
                                    text = stringResource(
                                        if (content.isLoadingOlder) {
                                            R.string.view_logs_loading_older_logs
                                        } else {
                                            R.string.view_logs_load_older_logs
                                        }
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    ConfirmDialog(
        title = stringResource(R.string.view_logs_clear_logs_confirmation_title),
        message = stringResource(R.string.view_logs_clear_logs_confirmation_message),
        confirmText = stringResource(R.string.view_logs_clear_logs),
        state = content.showClearLogsDialog.takeIf { it },
        onDismiss = onClearLogsDismiss,
        onConfirm = { onClearLogsConfirm() }
    )
}
