package com.dezdeqness.di.source

import com.dezdeqness.di.subcomponents.AchievementsSubcomponent
import com.dezdeqness.di.subcomponents.AnimeChronologyComponent
import com.dezdeqness.di.subcomponents.AnimeComponent
import com.dezdeqness.di.subcomponents.AnimeDetailsFeatureComponent
import com.dezdeqness.di.subcomponents.AnimeSimilarComponent
import com.dezdeqness.di.subcomponents.AnimeStatsComponent
import com.dezdeqness.di.subcomponents.AuthorizationComponent
import com.dezdeqness.di.subcomponents.CalendarComponent
import com.dezdeqness.di.subcomponents.CharacterDetailsFeatureComponent
import com.dezdeqness.di.subcomponents.FavouriteSubcomponent
import com.dezdeqness.di.subcomponents.ForumComponent
import com.dezdeqness.di.subcomponents.HistoryComponent
import com.dezdeqness.di.subcomponents.HomeComponent
import com.dezdeqness.di.subcomponents.OnboardingSubcomponent
import com.dezdeqness.di.subcomponents.PersonDetailsFeatureComponent
import com.dezdeqness.di.subcomponents.PersonalListComponent
import com.dezdeqness.di.subcomponents.PersonalListSearchComponent
import com.dezdeqness.di.subcomponents.PersonalListTabComponent
import com.dezdeqness.di.subcomponents.ProfileComponent
import com.dezdeqness.di.subcomponents.SearchFilterComponent
import com.dezdeqness.di.subcomponents.SelectGenresSubcomponent
import com.dezdeqness.di.subcomponents.StatsComponent
import com.dezdeqness.di.subcomponents.TopicDetailsComponent
import com.dezdeqness.di.subcomponents.TopicsComponent
import com.dezdeqness.di.subcomponents.UserRateComponent

interface SearchSourceComponent {
    fun animeComponent(): AnimeComponent.Factory
}

interface SearchFilterSourceComponent {
    fun searchFilterComponent(): SearchFilterComponent.Factory
}

interface AnimeDetailsSourceComponent {
    fun animeDetailsFeatureComponent(): AnimeDetailsFeatureComponent.Factory
}

interface AnimeStatsSourceComponent {
    fun animeStatsComponent(): AnimeStatsComponent.Builder
}

interface ChronologySourceComponent {
    fun animeChronologyComponent(): AnimeChronologyComponent.Builder
}

interface SimilarSourceComponent {
    fun animeSimilarComponent(): AnimeSimilarComponent.Builder
}

interface CharacterDetailsSourceComponent {
    fun characterDetailsFeatureComponent(): CharacterDetailsFeatureComponent.Factory
}

interface PersonDetailsSourceComponent {
    fun personDetailsFeatureComponent(): PersonDetailsFeatureComponent.Factory
}

interface CalendarSourceComponent {
    fun calendarComponent(): CalendarComponent.Factory
}

interface HomeSourceComponent {
    fun homeComponent(): HomeComponent.Factory
}

interface HistorySourceComponent {
    fun historyComponent(): HistoryComponent.Factory
}

interface PersonalListSourceComponent {
    fun personalListComponent(): PersonalListComponent.Factory

    fun personalListTabComponent(): PersonalListTabComponent.Factory

    fun personalListSearchComponent(): PersonalListSearchComponent.Factory
}

interface FavouritesSourceComponent {
    fun favouriteComponent(): FavouriteSubcomponent.Builder
}

interface AchievementsSourceComponent {
    fun achievementsComponent(): AchievementsSubcomponent.Builder
}

interface NewsSourceComponent {
    fun forumComponent(): ForumComponent.Factory

    fun topicsComponent(): TopicsComponent.Builder

    fun topicDetailsComponent(): TopicDetailsComponent.Factory
}

interface AccountSourceComponent {
    fun profileComponent(): ProfileComponent.Factory

    fun authorizationComponent(): AuthorizationComponent.Factory

    fun statsComponent(): StatsComponent.Factory

    fun editRateComponent(): UserRateComponent.Builder
}

interface OnboardingSourceComponent {
    fun onboardingComponent(): OnboardingSubcomponent.Factory
}

interface GenreInterestsSourceComponent {
    fun selectGenresComponent(): SelectGenresSubcomponent.Factory
}
