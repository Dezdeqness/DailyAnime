package com.dezdeqness.di.modules

import com.dezdeqness.contract.filter.model.SearchSectionUiModel
import com.dezdeqness.contract.filter.repository.SearchFilterRepository
import com.dezdeqness.feature.search.presentation.store.InitialFilters
import com.dezdeqness.feature.searchfilter.presentation.AnimeSearchFilterComposer
import com.dezdeqness.feature.searchfilter.presentation.GenreFilterComposer
import com.dezdeqness.feature.searchfilter.presentation.SearchGenre
import dagger.BindsOptionalOf
import dagger.Module
import dagger.Provides
import java.util.Optional

@Module(includes = [SearchFilterComposerModule::class])
abstract class SearchInitialFiltersModule {

    @BindsOptionalOf
    abstract fun optionalSearchFilterRepository(): SearchFilterRepository

    companion object {

        @InitialFilters
        @Provides
        fun provideInitialFilters(
            genre: SearchGenre?,
            searchFilterRepository: Optional<SearchFilterRepository>,
            animeSearchFilterComposer: AnimeSearchFilterComposer,
        ): List<SearchSectionUiModel> {
            if (genre == null || !searchFilterRepository.isPresent) return emptyList()

            return GenreFilterComposer(
                searchFilterRepository = searchFilterRepository.get(),
                animeSearchFilterComposer = animeSearchFilterComposer,
            ).compose(genre)
        }
    }
}
