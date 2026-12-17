package com.dezdeqness.feature.userrate

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dezdeqness.feature.userrate.composable.CommentTextField
import com.dezdeqness.feature.userrate.composable.CounterRow
import com.dezdeqness.feature.userrate.composable.DeleteUserRateDialog
import com.dezdeqness.feature.userrate.composable.ScoreSlider
import com.dezdeqness.feature.userrate.composable.SelectStatusDialog
import com.dezdeqness.feature.userrate.composable.SelectStatusItem
import com.dezdeqness.feature.userrate.composable.rememberCommentState
import com.dezdeqness.feature.userrate.preview.UserRatePreviewData
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.header.Header
import com.dezdeqness.foundation.ui.views.toolbar.AppToolbar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserRateContent(
    modifier: Modifier = Modifier,
    stateFlow: StateFlow<UserRateState>,
    actions: UserRateActions,
) {
    val state by stateFlow.collectAsState()

    val context = LocalContext.current

    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
    )

    val listStatuses = remember {
        SelectStatusItem.composeList(context)
    }

    val verticalState = rememberScrollState()

    Column(
        modifier = modifier
            .background(AppTheme.colors.onPrimary)
            .verticalScroll(verticalState),
    ) {
        AppToolbar(
            navigationIcon = Icons.Default.Close,
            actions = {
                TextButton(
                    shape = AppTheme.shapes.medium,
                    onClick = { actions.onResetClicked() },
                ) {
                    Text(
                        text = stringResource(id = R.string.userrate_edit_rate_reset_title),
                        style = AppTheme.typography.titleMedium,
                    )
                }

                val changeTitleId =
                    if (state.isEditMode) {
                        R.string.userrate_edit_rate_update_title
                    } else {
                        R.string.userrate_edit_rate_create_title
                    }

                TextButton(
                    shape = AppTheme.shapes.medium,
                    onClick = { actions.onChangeRateClicked() },
                    enabled = state.isContentChanged,
                    colors = ButtonDefaults
                        .textButtonColors()
                        .copy(
                            disabledContentColor = ButtonDefaults
                                .textButtonColors()
                                .contentColor
                                .copy(alpha = 0.4F),
                        ),
                ) {
                    Text(
                        text = stringResource(id = changeTitleId),
                        style = AppTheme.typography.titleMedium,
                    )
                }
            },
            navigationClick = actions::onBackPressed,
        )

        Text(
            text = state.title,
            style = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            ),
            color = AppTheme.colors.textPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(
                vertical = 8.dp,
                horizontal = 16.dp,
            ),
        )

        Header(
            title = stringResource(id = R.string.userrate_edit_rate_status_title),
            titleStyle = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            ),
            verticalPadding = 8.dp,
        )

        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .border(
                    BorderStroke(1.dp, AppTheme.colors.primary),
                    RoundedCornerShape(8.dp),
                )
                .clickable(
                    onClick = actions::onSelectStatusClicked,
                    interactionSource = remember { MutableInteractionSource() },
                    indication = ripple(color = AppTheme.colors.ripple),
                ),
        ) {
            Text(
                text = listStatuses
                    .firstOrNull { it.id == state.selectedStatus }
                    ?.title
                    ?: stringResource(id = R.string.userrate_edit_rate_status_no_status),
                modifier = Modifier.padding(16.dp),
                color = AppTheme.colors.textPrimary,
            )
        }

        Header(
            title = stringResource(id = R.string.userrate_edit_rate_score_title),
            titleStyle = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            ),
            verticalPadding = 8.dp,
        )

        ScoreSlider(
            modifier = Modifier.padding(horizontal = 16.dp),
            score = state.score,
            onScoreChanged = actions::onScoreChanged,
        )

        Header(
            title = stringResource(id = R.string.userrate_edit_rate_episodes_header),
            titleStyle = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            ),
            verticalPadding = 4.dp,
        )

        CounterRow(
            title = stringResource(id = R.string.userrate_edit_rate_episodes_title),
            value = state.episode,
            onDecrementClick = actions::onDecrementEpisode,
            onIncrementClick = actions::onIncrementEpisode,
        )

        Header(
            title = stringResource(id = R.string.userrate_edit_rate_rewatches_header),
            titleStyle = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            ),
            verticalPadding = 4.dp,
        )

        CounterRow(
            title = stringResource(id = R.string.userrate_edit_rate_rewatches_title),
            value = state.rewatches,
            onDecrementClick = actions::onDecrementRewatches,
            onIncrementClick = actions::onIncrementRewatches,
        )

        Header(
            title = stringResource(id = R.string.userrate_edit_rate_comment_header),
            titleStyle = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            ),
            verticalPadding = 8.dp,
        )

        val commentState = rememberCommentState(state.comment)

        CommentTextField(
            state = commentState,
            onCommentChanged = {
                actions.onCommentChanged(it)
            },
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp),
            trailingIcon = {
                IconButton(
                    onClick = {
                        commentState.comment = ""
                        actions.onCommentChanged("")
                    },
                ) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = null,
                        tint = AppTheme.colors.onSurface,
                    )
                }
            },
        )

        if (state.isEditMode) {
            TextButton(
                shape = AppTheme.shapes.medium,
                onClick = actions::onDeleteClicked,
                colors = ButtonDefaults.textButtonColors(contentColor = AppTheme.colors.error),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 16.dp),
            ) {
                Text(
                    text = stringResource(id = R.string.userrate_edit_rate_delete_title),
                    style = AppTheme.typography.titleMedium,
                )
            }
        }

        if (state.isDeleteDialogShowed) {
            DeleteUserRateDialog(
                title = state.title,
                onConfirmClick = actions::onDeleteConfirmed,
                onDismissClick = actions::onDeleteDismissed,
            )
        }

        if (state.isSelectStatusDialogShowed) {
            SelectStatusDialog(
                selectedId = state.selectedStatus,
                state = sheetState,
                statuses = listStatuses,
                onSelectedItem = actions::onStatusChanged,
                onCloseClicked = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (sheetState.isVisible.not()) {
                            actions.onCloseSelectStatusClicked()
                        }
                    }
                },
            )
        }
    }
}

@PreviewLightDark
@Composable
fun UserRatePagePreview() {
    UserRateContentPreview(state = UserRatePreviewData.newRate)
}

@PreviewLightDark
@Composable
fun UserRatePageEditPreview() {
    UserRateContentPreview(state = UserRatePreviewData.existingRate)
}

@Composable
private fun UserRateContentPreview(state: UserRateState) {
    AppTheme {
        UserRateContent(
            stateFlow = MutableStateFlow(state),
            actions = UserRatePreviewData.actions,
        )
    }
}
