package com.dezdeqness.feature.home.presentation.renderers

import androidx.compose.runtime.Composable
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.home.presentation.HomeUiEvent
import com.dezdeqness.feature.home.presentation.composables.HomeCalendarSection
import com.dezdeqness.feature.home.presentation.composables.ShimmerHomeLoading
import com.dezdeqness.feature.home.presentation.models.HomeUiSection

object CarouselSectionRenderer : DetailsSectionRenderer<HomeUiSection.Carousel, HomeUiEvent> {
    override val rendererType: String = HomeUiSection.Carousel.TYPE

    @Composable
    override fun Render(section: HomeUiSection.Carousel, onEvent: (HomeUiEvent) -> Unit) {
        val items = section.items
        if (items == null) {
            ShimmerHomeLoading()
            return
        }

        HomeCalendarSection(
            title = section.title,
            items = items,
            onCalendarHeaderClicked = { onEvent(HomeUiEvent.CalendarClicked) }.takeIf { section.isHeaderClickable },
            onAnimeClicked = { id, title -> onEvent(HomeUiEvent.AnimeClicked(id, title)) },
        )
    }
}
