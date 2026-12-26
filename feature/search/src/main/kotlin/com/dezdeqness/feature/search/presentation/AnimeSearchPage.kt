package com.dezdeqness.feature.search.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dezdeqness.architecture.store.paging.PageFooter
import com.dezdeqness.architecture.store.paging.PagedContent
import com.dezdeqness.feature.search.presentation.composables.AnimeSearch
import com.dezdeqness.feature.search.presentation.composables.AnimeSearchGrid
import com.dezdeqness.feature.search.presentation.composables.FilterFab
import com.dezdeqness.feature.search.presentation.composables.ShimmerSearchLoading
import com.dezdeqness.feature.search.presentation.history.SearchHistory
import com.dezdeqness.feature.search.presentation.preview.AnimeSearchPreviewData
import com.dezdeqness.foundation.ui.liftAboveSnackbar
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.GeneralError
import com.dezdeqness.foundation.ui.views.GeneralErrorNotFound
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class, ExperimentalMaterial3Api::class)
@Composable
fun AnimeSearchPage(
    stateFlow: StateFlow<AnimeSearchState>,
    historyFlow: StateFlow<List<String>>,
    scrollToTopRequests: Flow<Unit>,
    actions: AnimeSearchActions,
    modifier: Modifier = Modifier,
    onBackClicked: (() -> Unit)? = null,
) {
    val scope = rememberCoroutineScope()

    val state by stateFlow.collectAsStateWithLifecycle()

    val history by historyFlow.collectAsStateWithLifecycle()

    var isListScrolling by remember { mutableStateOf(false) }

    val scrollBehavior = SearchBarDefaults.enterAlwaysSearchBarScrollBehavior()

    Scaffold(
        containerColor = AppTheme.colors.onPrimary,
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AnimeSearch(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                scrollBehavior = scrollBehavior,
                onQueryChanged = actions::onQueryChanged,
                onBackClicked = onBackClicked,
                historyContent = { textFieldState, searchBarState ->
                    SearchHistory(
                        history = history,
                        onItemClick = { item ->
                            textFieldState.setTextAndPlaceCursorAtEnd(item)
                            actions.onQueryChanged(item)
                            scope.launch { searchBarState.animateToCollapsed() }
                        },
                        onRemoveClick = actions::removeSearchHistoryItem,
                        onFillClick = { item -> textFieldState.setTextAndPlaceCursorAtEnd(item) },
                    )
                },
            )
        },
        contentWindowInsets = WindowInsets(0.dp),
        floatingActionButton = {
            val filterButton = state.filterButton
            AnimatedVisibility(
                modifier = Modifier.liftAboveSnackbar(),
                visible = filterButton is FilterButtonState.Shown && isListScrolling.not(),
                enter = slideInVertically(initialOffsetY = { fullHeight -> fullHeight }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { fullHeight -> fullHeight }) + fadeOut(),
            ) {
                FilterFab(
                    isFilterApplied = (filterButton as? FilterButtonState.Shown)?.isApplied == true,
                    onFilterClick = actions::onFabClicked,
                    onClearClick = actions::onFilterChanged,
                )
            }
        },
    ) { contentPadding ->
        val pullRefreshState = rememberPullRefreshState(
            refreshing = state.isRefreshing,
            onRefresh = actions::onPullDownRefreshed,
        )

        Box(
            modifier = modifier
                .padding(top = contentPadding.calculateTopPadding())
                .fillMaxSize()
                .pullRefresh(pullRefreshState),
            contentAlignment = Alignment.Center,
        ) {
            when (val content = state.content) {
                PagedContent.Loading -> {
                    ShimmerSearchLoading()
                }

                PagedContent.Error -> {
                    GeneralError(onRetryClick = actions::onPullDownRefreshed)
                }

                PagedContent.Empty -> {
                    GeneralErrorNotFound()
                }

                is PagedContent.Items -> {
                    AnimeSearchGrid(
                        list = content.items,
                        footer = content.footer,
                        scrollToTopRequests = scrollToTopRequests,
                        onLoadMore = actions::onLoadMore,
                        onAnimeClicked = actions::onAnimeClicked,
                        onScrollInProgress = { isScrolling ->
                            isListScrolling = isScrolling
                        },
                    )
                }
            }

            PullRefreshIndicator(
                refreshing = state.isRefreshing,
                pullRefreshState,
                Modifier.align(Alignment.TopCenter),
            )
        }
    }
}

@PreviewLightDark
@Composable
fun AnimeSearchPagePreview() {
    AppTheme {
        AnimeSearchPage(
            stateFlow = MutableStateFlow(
                AnimeSearchState(
                    content = PagedContent.Items(
                        items = AnimeSearchPreviewData.list,
                        footer = PageFooter.End,
                    ),
                ),
            ),
            historyFlow = MutableStateFlow(listOf()),
            scrollToTopRequests = emptyFlow(),
            actions = AnimeSearchPreviewData.emptyActions,
        )
    }
}

@PreviewLightDark
@Composable
fun AnimeSearchPageLoadingPreview() {
    AppTheme {
        AnimeSearchPage(
            stateFlow = MutableStateFlow(AnimeSearchState(content = PagedContent.Loading)),
            historyFlow = MutableStateFlow(listOf()),
            scrollToTopRequests = emptyFlow(),
            actions = AnimeSearchPreviewData.emptyActions,
        )
    }
}

@PreviewLightDark
@Composable
fun AnimeSearchPageWithBackPreview() {
    AppTheme {
        AnimeSearchPage(
            stateFlow = MutableStateFlow(
                AnimeSearchState(
                    content = PagedContent.Items(
                        items = AnimeSearchPreviewData.list,
                        footer = PageFooter.End,
                    ),
                    filterButton = FilterButtonState.Shown(isApplied = true),
                ),
            ),
            historyFlow = MutableStateFlow(listOf()),
            scrollToTopRequests = emptyFlow(),
            actions = AnimeSearchPreviewData.emptyActions,
            onBackClicked = {},
        )
    }
}
