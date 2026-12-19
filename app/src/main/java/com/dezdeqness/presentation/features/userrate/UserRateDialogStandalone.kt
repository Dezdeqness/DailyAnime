package com.dezdeqness.presentation.features.userrate

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dezdeqness.di.source.AccountSourceComponent
import com.dezdeqness.feature.userrate.EditRateUiModel
import com.dezdeqness.feature.userrate.UserRateActions
import com.dezdeqness.feature.userrate.UserRateContent
import com.dezdeqness.feature.userrate.UserRateEvent
import com.dezdeqness.feature.userrate.UserRateViewModel
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.utils.collectEvents
import com.dezdeqness.requireSourceComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserRateDialogStandalone(
    modifier: Modifier = Modifier,
    userRateId: Long,
    title: String,
    onSaveClicked: (EditRateUiModel) -> Unit,
    onDeleteClicked: (Long) -> Unit,
    onClosed: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
        confirmValueChange = { newValue ->
            newValue != SheetValue.Hidden
        },
    )

    val context = LocalContext.current
    val editRateComponent = remember {
        context.requireSourceComponent<AccountSourceComponent>()
            .editRateComponent()
            .build()
    }

    val viewModel =
        viewModel<UserRateViewModel>(factory = editRateComponent.viewModelFactory())

    LaunchedEffect(title, userRateId) {
        viewModel.onUserRateUpdated(rateId = userRateId, title = title)
    }

    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = { onClosed() },
        sheetState = sheetState,
        dragHandle = null,
        sheetGesturesEnabled = false,
        properties = ModalBottomSheetProperties(),
        containerColor = AppTheme.colors.onPrimary,
    ) {
        UserRateContent(
            stateFlow = viewModel.userRateStateFlow,
            actions = object : UserRateActions {
                override fun onStatusChanged(id: String) {
                    viewModel.onStatusChanged(id)
                }

                override fun onScoreChanged(score: Long) {
                    viewModel.onScoreChanged(score)
                }

                override fun onSelectStatusClicked() {
                    viewModel.onSelectStatusClicked()
                }

                override fun onCloseSelectStatusClicked() {
                    viewModel.onCloseSelectStatusClicked()
                }

                override fun onResetClicked() {
                    viewModel.onResetButtonClicked()
                }

                override fun onChangeRateClicked() {
                    viewModel.onApplyButtonClicked()
                }

                override fun onBackPressed() {
                    onClosed()
                }

                override fun onIncrementEpisode() {
                    viewModel.onEpisodesPlusClicked()
                }

                override fun onDecrementEpisode() {
                    viewModel.onEpisodesMinusClicked()
                }

                override fun onIncrementRewatches() {
                    viewModel.onRewatchesPlusClicked()
                }

                override fun onDecrementRewatches() {
                    viewModel.onRewatchesMinusClicked()
                }

                override fun onDeleteClicked() {
                    viewModel.onDeleteClicked()
                }

                override fun onDeleteConfirmed() {
                    viewModel.onDeleteConfirmed()
                }

                override fun onDeleteDismissed() {
                    viewModel.onDeleteDismissed()
                }

                override fun onCommentChanged(comment: String) {
                    viewModel.onCommentChanged(comment)
                }
            },
        )
    }

    viewModel.events.collectEvents { event ->
        when (event) {
            is UserRateEvent.Save -> onSaveClicked(event.userRate)
            is UserRateEvent.Delete -> onDeleteClicked(event.rateId)
        }
        onClosed()
    }
}
