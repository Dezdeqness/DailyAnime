package com.dezdeqness.feature.home.presentation.models

import com.dezdeqness.feature.details.common.presentation.DetailsSection
import com.dezdeqness.feature.history.presentation.models.HistoryModel

sealed interface HomeUiSection : DetailsSection {
    val isLoading: Boolean

    data class Header(val account: AuthorizedState) : HomeUiSection {
        override val rendererType: String = TYPE
        override val isLoading: Boolean = false

        companion object {
            const val TYPE = "home_header"
        }
    }

    data class Spotlight(
        val label: String,
        val item: HomeItemUiModel?,
    ) : HomeUiSection {
        override val rendererType: String = TYPE
        override val isLoading: Boolean = item == null

        companion object {
            const val TYPE = "home_spotlight"
        }
    }

    data class Carousel(
        val title: String,
        val items: List<HomeItemUiModel>?,
        val isHeaderClickable: Boolean,
    ) : HomeUiSection {
        override val rendererType: String = TYPE
        override val isLoading: Boolean = items == null

        companion object {
            const val TYPE = "home_carousel"
        }
    }

    data class LatestHistory(
        val title: String,
        val item: HistoryModel.HistoryUiModel?,
    ) : HomeUiSection {
        override val rendererType: String = TYPE
        override val isLoading: Boolean = item == null

        companion object {
            const val TYPE = "home_latest_history"
        }
    }

    data class AnimeRow(
        val title: String,
        val items: List<HomeItemUiModel>?,
        val genreId: String? = null,
    ) : HomeUiSection {
        override val rendererType: String = TYPE
        override val isLoading: Boolean = items == null

        companion object {
            const val TYPE = "home_anime_row"
        }
    }
}
