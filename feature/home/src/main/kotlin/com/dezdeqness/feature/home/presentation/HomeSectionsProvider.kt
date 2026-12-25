package com.dezdeqness.feature.home.presentation

import com.dezdeqness.contract.home.HomeBlock
import com.dezdeqness.contract.home.HomeConfig
import com.dezdeqness.contract.settings.repository.UserInterestsProvider
import com.dezdeqness.contract.source.HomeSection
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull

class HomeSectionsProvider @Inject constructor(
    private val homeConfig: HomeConfig,
    private val userInterestsProvider: UserInterestsProvider,
) {

    fun observeSections(): Flow<List<HomeSection>> = userInterestsProvider
        .observeInterests()
        .map { interests ->
            val genres = interests.map { HomeSection.Genre(id = it.id, numericId = it.numericId, name = it.name) }
            homeConfig.blocks.flatMap { block ->
                when (block) {
                    is HomeBlock.Section -> listOf(block.section)
                    is HomeBlock.Genres -> genres.take(block.limit)
                    HomeBlock.LatestHistory -> emptyList()
                }
            }
        }
        .distinctUntilChanged()

    suspend fun getSections(): List<HomeSection> {
        val genres = userInterestsProvider
            .getInterests()
            .map { HomeSection.Genre(id = it.id, numericId = it.numericId, name = it.name) }

        return homeConfig.blocks.flatMap { block ->
            when (block) {
                is HomeBlock.Section -> listOf(block.section)
                is HomeBlock.Genres -> genres.take(block.limit)
                HomeBlock.LatestHistory -> emptyList()
            }
        }
    }

    fun observeSection(id: String): Flow<HomeSection> = observeSections()
        .mapNotNull { sections -> sections.find { it.key == id } }
        .distinctUntilChanged()
}
