package com.dezdeqness.feature.home.presentation.renderers

import androidx.compose.runtime.Composable
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.home.presentation.HomeUiEvent
import com.dezdeqness.feature.home.presentation.composables.HomeSection
import com.dezdeqness.feature.home.presentation.composables.ShimmerHomeLoading
import com.dezdeqness.feature.home.presentation.models.HomeUiSection

object AnimeRowSectionRenderer : DetailsSectionRenderer<HomeUiSection.AnimeRow, HomeUiEvent> {
    override val rendererType: String = HomeUiSection.AnimeRow.TYPE

    @Composable
    override fun Render(section: HomeUiSection.AnimeRow, onEvent: (HomeUiEvent) -> Unit) {
        val items = section.items
        if (items == null) {
            ShimmerHomeLoading()
            return
        }

        HomeSection(
            title = section.title,
            items = items,
            onAnimeClicked = { id, title -> onEvent(HomeUiEvent.AnimeClicked(id, title)) },
            onHeaderClicked = section.genreId?.let { genreId ->
                { onEvent(HomeUiEvent.GenreClicked(id = genreId, name = section.title)) }
            },
        )
    }
}
