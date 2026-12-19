package com.dezdeqness.di.modules

import com.dezdeqness.feature.searchfilter.presentation.AnimeSearchFilterComposer
import com.dezdeqness.feature.searchfilter.presentation.AnimeSeasonCellComposer
import com.dezdeqness.foundation.provider.ResourceProvider
import dagger.Module
import dagger.Provides

@Module
object SearchFilterComposerModule {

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
