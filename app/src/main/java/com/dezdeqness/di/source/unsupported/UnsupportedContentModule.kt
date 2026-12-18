package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.achievements.repository.AchievementConfigRepository
import com.dezdeqness.contract.achievements.repository.AchievementRepository
import com.dezdeqness.contract.anime.repository.AnimeChronologyRepository
import com.dezdeqness.contract.anime.repository.AnimeSimilarRepository
import com.dezdeqness.contract.calendar.repository.CalendarRepository
import com.dezdeqness.contract.character.repository.CharacterRepository
import com.dezdeqness.contract.filter.repository.SearchFilterRepository
import com.dezdeqness.contract.forum.repository.ForumRepository
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.contract.person.repository.PersonRepository
import com.dezdeqness.contract.topic.repository.TopicRepository
import dagger.Binds
import dagger.Module

@Module
abstract class UnsupportedContentModule {

    @Binds
    abstract fun bindSearchFilterRepository(impl: UnsupportedSearchFilterRepository): SearchFilterRepository

    @Binds
    abstract fun bindHomeRepository(impl: UnsupportedHomeRepository): HomeRepository

    @Binds
    abstract fun bindCalendarRepository(impl: UnsupportedCalendarRepository): CalendarRepository

    @Binds
    abstract fun bindAnimeSimilarRepository(impl: UnsupportedAnimeSimilarRepository): AnimeSimilarRepository

    @Binds
    abstract fun bindAnimeChronologyRepository(impl: UnsupportedAnimeChronologyRepository): AnimeChronologyRepository

    @Binds
    abstract fun bindCharacterRepository(impl: UnsupportedCharacterRepository): CharacterRepository

    @Binds
    abstract fun bindPersonRepository(impl: UnsupportedPersonRepository): PersonRepository

    @Binds
    abstract fun bindAchievementRepository(impl: UnsupportedAchievementRepository): AchievementRepository

    @Binds
    abstract fun bindAchievementConfigRepository(
        impl: UnsupportedAchievementConfigRepository,
    ): AchievementConfigRepository

    @Binds
    abstract fun bindForumRepository(impl: UnsupportedForumRepository): ForumRepository

    @Binds
    abstract fun bindTopicRepository(impl: UnsupportedTopicRepository): TopicRepository
}
