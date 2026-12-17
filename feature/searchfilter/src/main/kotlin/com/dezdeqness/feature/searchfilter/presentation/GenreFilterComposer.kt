package com.dezdeqness.feature.searchfilter.presentation

import com.dezdeqness.contract.filter.model.AnimeCell
import com.dezdeqness.contract.filter.model.FilterType
import com.dezdeqness.contract.filter.model.SearchSectionUiModel
import com.dezdeqness.contract.filter.repository.SearchFilterRepository
import javax.inject.Inject

class GenreFilterComposer @Inject constructor(
    private val searchFilterRepository: SearchFilterRepository,
    private val animeSearchFilterComposer: AnimeSearchFilterComposer,
) {

    fun compose(genre: SearchGenre): List<SearchSectionUiModel> {
        val sections = animeSearchFilterComposer.compose(searchFilterRepository.getFilterConfiguration())
        val genreSectionId = sections
            .find { section -> section.items.any { it.id == genre.id } }
            ?.innerId

        return sections.map { section ->
            when {
                section.innerId == genreSectionId -> section.copy(selectedCells = setOf(genre.id))

                genreSectionId == null && section.innerId == FilterType.GENRE.filterName -> section.copy(
                    items = section.items + AnimeCell(id = genre.id, displayName = genre.name),
                    selectedCells = setOf(genre.id),
                )

                else -> section
            }
        }
    }
}
