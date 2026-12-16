package com.dezdeqness.feature.favourite.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dezdeqness.feature.favourite.R
import com.dezdeqness.feature.favourite.presentation.composables.FavouritesContent
import com.dezdeqness.feature.favourite.presentation.composables.FavouritesLoading
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.preview.FavouritesPreviewData
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.GeneralEmpty
import com.dezdeqness.foundation.ui.views.GeneralError
import com.dezdeqness.foundation.ui.views.toolbar.AppToolbar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun FavouritesPage(
    modifier: Modifier = Modifier,
    stateFlow: StateFlow<FavouritesUiState>,
    actions: FavouritesActions,
) {
    val state by stateFlow.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = AppTheme.colors.onPrimary,
        modifier = modifier.fillMaxSize(),
        topBar = {
            AppToolbar(
                title = stringResource(R.string.toolbar_favourite_title),
                navigationClick = {
                    actions.onBackPressed()
                },
            )
        },
    ) { contentPadding ->
        val pullRefreshState = rememberPullRefreshState(
            refreshing = false,
            onRefresh = actions::onRetryClicked,
        )
        val isPullRefreshEnabled = state.status == Status.Error

        Box(
            modifier = modifier
                .padding(contentPadding)
                .fillMaxSize()
                .pullRefresh(pullRefreshState, enabled = isPullRefreshEnabled),
        ) {
            when (state.status) {
                Status.Initial, Status.Loading -> {
                    FavouritesLoading(
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }

                Status.Error -> {
                    GeneralError(onRetryClick = actions::onRetryClicked)
                }

                Status.Empty -> {
                    GeneralEmpty(title = stringResource(R.string.title_empty_state))
                }

                Status.Loaded -> {
                    FavouritesContent(
                        state = state,
                        onGroupSelected = actions::onGroupSelected,
                        onItemClicked = { actions.onItemClicked(it.id, it.type) },
                    )
                }
            }

            if (isPullRefreshEnabled) {
                PullRefreshIndicator(
                    refreshing = false,
                    state = pullRefreshState,
                    modifier = Modifier.align(Alignment.TopCenter),
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
fun FavouritesPageErrorPreview() {
    AppTheme {
        FavouritesPage(
            stateFlow = MutableStateFlow(FavouritesPreviewData.errorState),
            actions = FavouritesPreviewData.emptyActions,
        )
    }
}

@PreviewLightDark
@Composable
fun FavouritesPageGroupPreview() {
    AppTheme {
        FavouritesPage(
            stateFlow = MutableStateFlow(
                FavouritesPreviewData.loadedState.copy(selectedGroup = FavouriteGroup.CHARACTERS),
            ),
            actions = FavouritesPreviewData.emptyActions,
        )
    }
}

@PreviewLightDark
@Composable
fun FavouritesPagePreview() {
    AppTheme {
        FavouritesPage(
            stateFlow = MutableStateFlow(FavouritesPreviewData.loadedState),
            actions = FavouritesPreviewData.emptyActions,
        )
    }
}
