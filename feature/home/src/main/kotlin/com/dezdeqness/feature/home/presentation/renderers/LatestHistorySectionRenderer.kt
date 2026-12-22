package com.dezdeqness.feature.home.presentation.renderers

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.history.presentation.composables.HistoryShimmerItem
import com.dezdeqness.feature.home.presentation.HomeUiEvent
import com.dezdeqness.feature.home.presentation.composables.HistoryLatestSection
import com.dezdeqness.feature.home.presentation.models.HomeUiSection

object LatestHistorySectionRenderer : DetailsSectionRenderer<HomeUiSection.LatestHistory, HomeUiEvent> {
    override val rendererType: String = HomeUiSection.LatestHistory.TYPE

    @Composable
    override fun Render(section: HomeUiSection.LatestHistory, onEvent: (HomeUiEvent) -> Unit) {
        val item = section.item
        if (item == null) {
            HistoryShimmerItem(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            return
        }

        HistoryLatestSection(
            modifier = Modifier.padding(vertical = 8.dp),
            title = section.title,
            item = item,
            onHistoryHeaderClicked = { onEvent(HomeUiEvent.HistoryClicked) },
        )
    }
}
