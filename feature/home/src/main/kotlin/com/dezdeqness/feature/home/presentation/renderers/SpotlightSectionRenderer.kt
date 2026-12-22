package com.dezdeqness.feature.home.presentation.renderers

import androidx.compose.runtime.Composable
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.home.presentation.HomeUiEvent
import com.dezdeqness.feature.home.presentation.composables.HomeSpotlight
import com.dezdeqness.feature.home.presentation.composables.ShimmerHomeSpotlight
import com.dezdeqness.feature.home.presentation.models.HomeUiSection

object SpotlightSectionRenderer : DetailsSectionRenderer<HomeUiSection.Spotlight, HomeUiEvent> {
    override val rendererType: String = HomeUiSection.Spotlight.TYPE

    @Composable
    override fun Render(section: HomeUiSection.Spotlight, onEvent: (HomeUiEvent) -> Unit) {
        val item = section.item
        if (item == null) {
            ShimmerHomeSpotlight()
            return
        }

        HomeSpotlight(
            label = section.label,
            item = item,
            onAnimeClicked = { id, title -> onEvent(HomeUiEvent.AnimeClicked(id, title)) },
        )
    }
}
