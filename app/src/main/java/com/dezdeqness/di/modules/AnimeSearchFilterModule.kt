package com.dezdeqness.di.modules

import androidx.lifecycle.ViewModel
import com.dezdeqness.contract.filter.model.SearchSectionUiModel
import com.dezdeqness.feature.search.presentation.store.InitialFilters
import com.dezdeqness.feature.searchfilter.di.SearchFilterModule
import com.dezdeqness.feature.searchfilter.presentation.AnimeSearchFilterComposer
import com.dezdeqness.feature.searchfilter.presentation.AnimeSearchFilterViewModel
import com.dezdeqness.feature.searchfilter.presentation.AnimeSeasonCellComposer
import com.dezdeqness.feature.searchfilter.presentation.GenreFilterComposer
import com.dezdeqness.feature.searchfilter.presentation.SearchGenre
import com.dezdeqness.foundation.di.ViewModelKey
import com.dezdeqness.foundation.provider.ResourceProvider
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoMap

@Module(includes = [SearchFilterModule::class])
abstract class AnimeSearchFilterModule {

    companion object {

        @InitialFilters
        @Provides
        fun provideInitialFilters(
            genre: SearchGenre?,
            genreFilterComposer: GenreFilterComposer,
        ): List<SearchSectionUiModel> = genre?.let(genreFilterComposer::compose).orEmpty()

        @Provides
        fun provideAnimeSearchFilterComposer(
            resourceManager: ResourceProvider,
            animeSeasonCellComposer: AnimeSeasonCellComposer,
        ) = AnimeSearchFilterComposer(
            resourceManager = resourceManager,
            animeSeasonCellComposer = animeSeasonCellComposer,
        )

        @Provides
        fun providesAnimeSeasonCellComposer(resourceManager: ResourceProvider) =
            AnimeSeasonCellComposer(resourceManager)
    }

    @Binds
    @IntoMap
    @ViewModelKey(AnimeSearchFilterViewModel::class)
    abstract fun bindAnimeSearchFilterViewModel(viewModel: AnimeSearchFilterViewModel): ViewModel
}
