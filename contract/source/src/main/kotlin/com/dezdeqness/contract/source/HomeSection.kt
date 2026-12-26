package com.dezdeqness.contract.source

sealed interface HomeSection {
    val key: String

    data object Spotlight : HomeSection {
        override val key = "spotlight"
    }

    data object NewThisWeek : HomeSection {
        override val key = "new_this_week"
    }

    data object Airing : HomeSection {
        override val key = "airing"
    }

    data class Genre(val id: String, val numericId: String, val name: String) : HomeSection {
        override val key = "genre_$id"
    }

    data object Trending : HomeSection {
        override val key = "trending"
    }

    data object Season : HomeSection {
        override val key = "season"
    }

    data object Upcoming : HomeSection {
        override val key = "upcoming"
    }

    data object Top : HomeSection {
        override val key = "top"
    }
}
