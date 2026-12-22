package com.dezdeqness.feature.home.presentation.renderers

import androidx.compose.runtime.Composable
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.home.presentation.composables.HomeBanner
import com.dezdeqness.feature.home.presentation.models.HomeUiSection

object HeaderSectionRenderer : DetailsSectionRenderer<HomeUiSection.Header, Nothing> {
    override val rendererType: String = HomeUiSection.Header.TYPE

    @Composable
    override fun Render(section: HomeUiSection.Header, onEvent: (Nothing) -> Unit) {
        HomeBanner(authorizedState = section.account)
    }
}
