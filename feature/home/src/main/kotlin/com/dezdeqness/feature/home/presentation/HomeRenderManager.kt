package com.dezdeqness.feature.home.presentation

import com.dezdeqness.feature.details.common.presentation.DetailsRenderManager
import com.dezdeqness.feature.home.presentation.renderers.AnimeRowSectionRenderer
import com.dezdeqness.feature.home.presentation.renderers.CarouselSectionRenderer
import com.dezdeqness.feature.home.presentation.renderers.HeaderSectionRenderer
import com.dezdeqness.feature.home.presentation.renderers.LatestHistorySectionRenderer
import com.dezdeqness.feature.home.presentation.renderers.SpotlightSectionRenderer

fun homeRenderManager() = DetailsRenderManager(
    renderers = listOf(
        HeaderSectionRenderer,
        SpotlightSectionRenderer,
        CarouselSectionRenderer,
        LatestHistorySectionRenderer,
        AnimeRowSectionRenderer,
    ),
)
