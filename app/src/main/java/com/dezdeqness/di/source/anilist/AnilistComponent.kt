package com.dezdeqness.di.source.anilist

import com.dezdeqness.data.anilist.anime.di.AnilistAnimeDataModule
import com.dezdeqness.data.anilist.home.di.AnilistHomeDataModule
import com.dezdeqness.data.anilist.remote.di.AnilistRemoteModule
import com.dezdeqness.di.source.AnimeDetailsSourceComponent
import com.dezdeqness.di.source.AnimeStatsSourceComponent
import com.dezdeqness.di.source.HomeSourceComponent
import com.dezdeqness.di.source.SearchSourceComponent
import com.dezdeqness.di.source.SourceComponent
import com.dezdeqness.di.source.accountless.AccountlessModule
import com.dezdeqness.foundation.di.SourceScope
import dagger.Subcomponent

@SourceScope
@Subcomponent(
    modules = [
        AnilistSourceModule::class,
        AnilistRemoteModule::class,
        AnilistAnimeDataModule::class,
        AnilistHomeDataModule::class,
        AccountlessModule::class,
    ],
)
interface AnilistComponent :
    SourceComponent,
    SearchSourceComponent,
    AnimeDetailsSourceComponent,
    AnimeStatsSourceComponent,
    HomeSourceComponent {

    @Subcomponent.Factory
    interface Factory {
        fun create(): AnilistComponent
    }
}
