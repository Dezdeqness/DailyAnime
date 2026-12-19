package com.dezdeqness.di.source

import com.dezdeqness.contract.source.SourceAchievements
import com.dezdeqness.contract.source.SourceAnimeDetails
import com.dezdeqness.contract.source.SourceAnimeStats
import com.dezdeqness.contract.source.SourceAuth
import com.dezdeqness.contract.source.SourceCalendar
import com.dezdeqness.contract.source.SourceCharacterDetails
import com.dezdeqness.contract.source.SourceChronology
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.SourceFavourites
import com.dezdeqness.contract.source.SourceFeature
import com.dezdeqness.contract.source.SourceGenreInterests
import com.dezdeqness.contract.source.SourceHistory
import com.dezdeqness.contract.source.SourceHome
import com.dezdeqness.contract.source.SourceNews
import com.dezdeqness.contract.source.SourceOnboarding
import com.dezdeqness.contract.source.SourcePersonDetails
import com.dezdeqness.contract.source.SourcePersonalList
import com.dezdeqness.contract.source.SourceSearch
import com.dezdeqness.contract.source.SourceSearchFilter
import com.dezdeqness.contract.source.SourceSimilar
import com.dezdeqness.di.source.anilist.AnilistComponent
import com.dezdeqness.di.source.anilist.AnilistSourceConfig
import com.dezdeqness.di.source.shikimori.ShikimoriComponent
import com.dezdeqness.di.source.shikimori.ShikimoriSourceConfig
import kotlin.reflect.KClass
import org.junit.Assert.assertTrue
import org.junit.Test

class SourceEntryComponentsTest {

    @Test
    fun `WHEN shikimori declares a feature SHOULD provide its entry component`() {
        assertEntries(ShikimoriComponent::class, ShikimoriSourceConfig)
    }

    @Test
    fun `WHEN anilist declares a feature SHOULD provide its entry component`() {
        assertEntries(AnilistComponent::class, AnilistSourceConfig)
    }

    private fun assertEntries(component: KClass<*>, config: SourceConfig) {
        val missing = config.features
            .map { entryOf(it) }
            .filterNot { it.java.isAssignableFrom(component.java) }
            .map { it.simpleName }

        assertTrue("${component.simpleName} misses $missing", missing.isEmpty())
    }

    @Suppress("CyclomaticComplexMethod")
    private fun entryOf(feature: SourceFeature): KClass<*> = when (feature) {
        is SourceSearch -> SearchSourceComponent::class
        is SourceSearchFilter -> SearchFilterSourceComponent::class
        is SourceAnimeDetails -> AnimeDetailsSourceComponent::class
        is SourceChronology -> ChronologySourceComponent::class
        is SourceSimilar -> SimilarSourceComponent::class
        is SourceAnimeStats -> AnimeStatsSourceComponent::class
        is SourceCharacterDetails -> CharacterDetailsSourceComponent::class
        is SourcePersonDetails -> PersonDetailsSourceComponent::class
        is SourceCalendar -> CalendarSourceComponent::class
        is SourcePersonalList -> PersonalListSourceComponent::class
        is SourceHistory -> HistorySourceComponent::class
        is SourceFavourites -> FavouritesSourceComponent::class
        is SourceAchievements -> AchievementsSourceComponent::class
        is SourceNews -> NewsSourceComponent::class
        is SourceHome -> HomeSourceComponent::class
        is SourceAuth -> AccountSourceComponent::class
        is SourceGenreInterests -> GenreInterestsSourceComponent::class
        is SourceOnboarding -> OnboardingSourceComponent::class
    }
}
