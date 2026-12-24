package com.dezdeqness.feature.home.presentation.preview

import com.dezdeqness.feature.history.presentation.models.HistoryModel
import com.dezdeqness.feature.home.presentation.models.AuthorizedState
import com.dezdeqness.feature.home.presentation.models.HomeItemUiModel
import com.dezdeqness.feature.home.presentation.models.HomeSlot
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Load
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.LoadStatus
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State

object HomePreviewData {

    private val authorizedHeader =
        HomeUiSection.Header(AuthorizedState(isAuthorized = true, userName = "Astaroth", avatarUrl = ""))
    private val guestHeader = HomeUiSection.Header(AuthorizedState())

    private val animeItems = listOf(
        HomeItemUiModel(id = 1L, title = "Стальной алхимик", imageUrl = ""),
        HomeItemUiModel(id = 2L, title = "Наруто", imageUrl = ""),
        HomeItemUiModel(id = 3L, title = "Атака титанов", imageUrl = ""),
    )

    private val newThisWeek = HomeUiSection.Carousel(
        title = "New this week",
        items = listOf(
            HomeItemUiModel(4L, "Ван-Пис", imageUrl = "", description = "Эпизод 1122 выйдет в воскресенье"),
            HomeItemUiModel(5L, "Блич", imageUrl = "", description = "Эпизод 14 выйдет в субботу"),
        ),
        isHeaderClickable = true,
    )
    private val latestHistory = HomeUiSection.LatestHistory(
        title = "Latest history",
        item = HistoryModel.HistoryUiModel(name = "Стальной алхимик", action = "Просмотрен 51 эпизод", imageUrl = ""),
    )
    private val shounen = HomeUiSection.AnimeRow(title = "Сёнен", items = animeItems, genreId = "27-Shounen")
    private val drama = HomeUiSection.AnimeRow(title = "Драма", items = animeItems.reversed(), genreId = "8-Drama")

    private val newThisWeekSlot = HomeSlot.Section("new_this_week")
    private val historySlot = HomeSlot.History
    private val shounenSlot = HomeSlot.Section("genre_27-Shounen")
    private val dramaSlot = HomeSlot.Section("genre_8-Drama")

    val loadedState = State(
        header = authorizedHeader,
        slots = listOf(newThisWeekSlot, historySlot, shounenSlot, dramaSlot),
        historyLoad = Load(LoadStatus.Loading),
    )

    val loadedSections = mapOf(
        newThisWeekSlot.id to newThisWeek,
        historySlot.id to latestHistory,
        shounenSlot.id to shounen,
        dramaSlot.id to drama,
    )

    val partlyLoadedSections = mapOf(
        newThisWeekSlot.id to newThisWeek,
        historySlot.id to latestHistory,
        shounenSlot.id to shounen,
        dramaSlot.id to drama.copy(items = null),
    )

    val loadingSections = mapOf(
        newThisWeekSlot.id to newThisWeek.copy(items = null),
        historySlot.id to latestHistory.copy(item = null),
        shounenSlot.id to shounen.copy(items = null),
        dramaSlot.id to drama.copy(items = null),
    )

    val emptyState = State(header = guestHeader, sectionsLoad = Load(LoadStatus.Idle))

    val anilistLoadedState = State(
        header = guestHeader,
        slots = listOf("spotlight", "airing", "trending", "season").map(HomeSlot::Section),
        sectionsLoad = Load(LoadStatus.Idle, hasContent = true),
    )

    val anilistSections = mapOf(
        "spotlight" to HomeUiSection.Spotlight(
            label = "#1 in trending",
            item = HomeItemUiModel(id = 154587L, title = "Sousou no Frieren", imageUrl = ""),
        ),
        "airing" to HomeUiSection.Carousel(
            title = "Airing now",
            items = listOf(
                HomeItemUiModel(
                    id = 21L,
                    title = "ONE PIECE",
                    imageUrl = "",
                    description = "Gold Roger was known as the Pirate King, the strongest and most infamous " +
                        "being to have sailed the Grand Line.",
                ),
            ),
            isHeaderClickable = false,
        ),
        "trending" to HomeUiSection.AnimeRow(
            title = "Trending now",
            items = listOf(
                HomeItemUiModel(id = 221347L, title = "Dandadan Movie", imageUrl = ""),
                HomeItemUiModel(id = 195604L, title = "Black Clover 2nd Season", imageUrl = ""),
                HomeItemUiModel(id = 16498L, title = "Shingeki no Kyojin", imageUrl = ""),
            ),
        ),
        "season" to HomeUiSection.AnimeRow(
            title = "Popular this season",
            items = listOf(
                HomeItemUiModel(id = 189323L, title = "Shangri-La Frontier 3rd Season", imageUrl = ""),
                HomeItemUiModel(
                    id = 177704L,
                    title = "MASHLE: Sanma Taisou Shinkakusha Saishuu Shiken-hen",
                    imageUrl = "",
                ),
            ),
        ),
    )
}
