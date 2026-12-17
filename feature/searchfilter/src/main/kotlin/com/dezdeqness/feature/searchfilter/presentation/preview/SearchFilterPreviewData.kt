package com.dezdeqness.feature.searchfilter.presentation.preview

import com.dezdeqness.contract.filter.model.AnimeCell
import com.dezdeqness.contract.filter.model.SearchSectionUiModel
import com.dezdeqness.contract.filter.model.SectionType

object SearchFilterPreviewData {

    val orderSection = SearchSectionUiModel(
        innerId = "order",
        displayName = "Сортировка",
        items = listOf(
            AnimeCell(id = "ranked", displayName = "По рейтингу"),
            AnimeCell(id = "popularity", displayName = "По популярности"),
            AnimeCell(id = "aired_on", displayName = "По дате выхода"),
            AnimeCell(id = "name", displayName = "По алфавиту"),
            AnimeCell(id = "episodes", displayName = "По числу эпизодов"),
        ),
        selectedCells = setOf("popularity"),
        sectionType = SectionType.ChipSingleChoice,
    )

    val chipSection = SearchSectionUiModel(
        innerId = "kind",
        displayName = "Type",
        items = listOf(
            AnimeCell(id = "tv", displayName = "TV Сериал"),
            AnimeCell(id = "movie", displayName = "Фильм"),
            AnimeCell(id = "ova", displayName = "OVA"),
            AnimeCell(id = "ona", displayName = "ONA"),
            AnimeCell(id = "special", displayName = "Спешл"),
        ),
        selectedCells = setOf("tv", "movie"),
        sectionType = SectionType.ChipMultipleChoice,
    )

    val checkboxSection = SearchSectionUiModel(
        innerId = "genre",
        displayName = "Genre",
        items = listOf(
            AnimeCell(id = "1", displayName = "Экшен"),
            AnimeCell(id = "2", displayName = "Приключения"),
            AnimeCell(id = "3", displayName = "Комедия"),
        ),
        selectedCells = setOf("1"),
        isExpandable = true,
        sectionType = SectionType.CheckBox,
    )
}
