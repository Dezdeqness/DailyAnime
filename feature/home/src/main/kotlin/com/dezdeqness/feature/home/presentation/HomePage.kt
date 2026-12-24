package com.dezdeqness.feature.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dezdeqness.feature.home.R
import com.dezdeqness.feature.home.presentation.models.HomeSlot
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import com.dezdeqness.feature.home.presentation.preview.HomePreviewData
import com.dezdeqness.feature.home.presentation.store.HomeNamespace
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.GeneralEmpty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

private const val EMPTY_HEIGHT_FRACTION = 0.8f
private const val EMPTY_KEY = "empty"

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomePage(
    stateFlow: StateFlow<HomeNamespace.State>,
    sectionOf: @Composable (HomeSlot) -> HomeUiSection?,
    onUiEvent: (HomeUiEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by stateFlow.collectAsStateWithLifecycle()
    val manager = remember { homeRenderManager() }
    val pullRefreshState = rememberPullRefreshState(
        refreshing = state.isPullRefreshing,
        onRefresh = { onUiEvent(HomeUiEvent.PullRefreshed) },
    )

    Box(
        modifier = modifier
            .background(AppTheme.colors.onPrimary)
            .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding())
            .fillMaxSize()
            .pullRefresh(pullRefreshState),
    ) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            state.header?.let { header ->
                item(key = header.rendererType) { manager.OnRenderByType(header, onUiEvent) }
            }

            if (state.isEmpty) {
                item(key = EMPTY_KEY) {
                    GeneralEmpty(
                        modifier = Modifier.fillParentMaxHeight(EMPTY_HEIGHT_FRACTION),
                        title = stringResource(R.string.home_empty_title),
                        description = stringResource(R.string.home_empty_description),
                        actionTitle = stringResource(R.string.home_empty_search),
                        onActionClick = { onUiEvent(HomeUiEvent.SearchClicked) },
                    )
                }
            } else {
                items(items = state.visibleSlots, key = HomeSlot::id) { slot ->
                    sectionOf(slot)
                        ?.takeIf { state.loadOf(slot).isLoading || !it.isLoading }
                        ?.let { manager.OnRenderByType(it, onUiEvent) }
                }
            }
        }

        PullRefreshIndicator(
            refreshing = state.isPullRefreshing,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter),
        )
    }
}

@PreviewLightDark
@Composable
fun HomePagePreview() {
    HomePagePreviewContent(HomePreviewData.loadedState, HomePreviewData.loadedSections)
}

@PreviewLightDark
@Composable
fun HomePageAnilistContentPreview() {
    HomePagePreviewContent(HomePreviewData.anilistLoadedState, HomePreviewData.anilistSections)
}

@PreviewLightDark
@Composable
fun HomePageSectionLoadingPreview() {
    HomePagePreviewContent(HomePreviewData.loadedState, HomePreviewData.partlyLoadedSections)
}

@PreviewLightDark
@Composable
fun HomePageLoadingPreview() {
    HomePagePreviewContent(HomePreviewData.loadedState, HomePreviewData.loadingSections)
}

@PreviewLightDark
@Composable
fun HomePageEmptyPreview() {
    HomePagePreviewContent(HomePreviewData.emptyState, HomePreviewData.loadedSections)
}

@Composable
private fun HomePagePreviewContent(state: HomeNamespace.State, sections: Map<String, HomeUiSection>) {
    AppTheme {
        HomePage(stateFlow = MutableStateFlow(state), sectionOf = { sections[it.id] }, onUiEvent = {})
    }
}
