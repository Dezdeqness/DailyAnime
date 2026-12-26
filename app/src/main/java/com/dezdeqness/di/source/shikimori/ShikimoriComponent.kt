package com.dezdeqness.di.source.shikimori

import com.dezdeqness.data.shikimori.achievements.di.ShikimoriAchievementsDataModule
import com.dezdeqness.data.shikimori.anime.di.ShikimoriAnimeDataModule
import com.dezdeqness.data.shikimori.calendar.di.ShikimoriCalendarDataModule
import com.dezdeqness.data.shikimori.character.di.ShikimoriCharacterDataModule
import com.dezdeqness.data.shikimori.forum.di.ShikimoriForumDataModule
import com.dezdeqness.data.shikimori.history.di.ShikimoriHistoryDataModule
import com.dezdeqness.data.shikimori.home.di.ShikimoriHomeDataModule
import com.dezdeqness.data.shikimori.person.di.ShikimoriPersonDataModule
import com.dezdeqness.data.shikimori.searchfilter.di.ShikimoriSearchFilterDataModule
import com.dezdeqness.data.shikimori.topic.di.ShikimoriTopicDataModule
import com.dezdeqness.di.modules.AccountModule
import com.dezdeqness.di.modules.FavouriteModule
import com.dezdeqness.di.source.AccountSourceComponent
import com.dezdeqness.di.source.AchievementsSourceComponent
import com.dezdeqness.di.source.AnimeDetailsSourceComponent
import com.dezdeqness.di.source.AnimeStatsSourceComponent
import com.dezdeqness.di.source.CalendarSourceComponent
import com.dezdeqness.di.source.CharacterDetailsSourceComponent
import com.dezdeqness.di.source.ChronologySourceComponent
import com.dezdeqness.di.source.FavouritesSourceComponent
import com.dezdeqness.di.source.FeatureSubcomponents
import com.dezdeqness.di.source.GenreInterestsSourceComponent
import com.dezdeqness.di.source.HistorySourceComponent
import com.dezdeqness.di.source.HomeSourceComponent
import com.dezdeqness.di.source.NewsSourceComponent
import com.dezdeqness.di.source.OnboardingSourceComponent
import com.dezdeqness.di.source.PersonDetailsSourceComponent
import com.dezdeqness.di.source.PersonalListSourceComponent
import com.dezdeqness.di.source.SearchFilterSourceComponent
import com.dezdeqness.di.source.SearchSourceComponent
import com.dezdeqness.di.source.SimilarSourceComponent
import com.dezdeqness.di.source.SourceComponent
import com.dezdeqness.di.source.SourceSharedModule
import com.dezdeqness.feature.auth.di.AuthModule
import com.dezdeqness.feature.userrate.di.UserRatesModule
import com.dezdeqness.foundation.di.SourceScope
import dagger.Subcomponent

@SourceScope
@Subcomponent(
    modules = [
        ShikimoriSourceModule::class,
        FeatureSubcomponents::class,
        SourceSharedModule::class,
        ShikimoriRemoteModule::class,
        ShikimoriAnimeDataModule::class,
        ShikimoriSearchFilterDataModule::class,
        ShikimoriHomeDataModule::class,
        ShikimoriHistoryDataModule::class,
        ShikimoriCalendarDataModule::class,
        ShikimoriCharacterDataModule::class,
        ShikimoriPersonDataModule::class,
        ShikimoriAchievementsDataModule::class,
        ShikimoriTopicDataModule::class,
        ShikimoriForumDataModule::class,
        AccountModule::class,
        FavouriteModule::class,
        AuthModule::class,
        UserRatesModule::class,
    ],
)
interface ShikimoriComponent :
    SourceComponent,
    SearchSourceComponent,
    SearchFilterSourceComponent,
    AnimeDetailsSourceComponent,
    AnimeStatsSourceComponent,
    ChronologySourceComponent,
    SimilarSourceComponent,
    CharacterDetailsSourceComponent,
    PersonDetailsSourceComponent,
    CalendarSourceComponent,
    HomeSourceComponent,
    HistorySourceComponent,
    PersonalListSourceComponent,
    FavouritesSourceComponent,
    AchievementsSourceComponent,
    NewsSourceComponent,
    AccountSourceComponent,
    GenreInterestsSourceComponent,
    OnboardingSourceComponent {

    @Subcomponent.Factory
    interface Factory {
        fun create(): ShikimoriComponent
    }
}
