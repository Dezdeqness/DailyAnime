package com.dezdeqness.data.anilist.home.mapper

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.data.anilist.graphql.HomeSectionsQuery
import com.dezdeqness.data.anilist.graphql.fragment.AnimeBrief
import javax.inject.Inject

internal class AnilistHomeMapper @Inject constructor() {

    fun map(data: HomeSectionsQuery.Data): Map<HomeSection, List<HomeItemEntity>> {
        val trending = data.trending?.media.orEmpty().filterNotNull().map { media ->
            mapItem(media.animeBrief) to media.bannerImage
        }

        return mapOf(
            HomeSection.Spotlight to trending.take(1).map { (item, banner) ->
                item.copy(imageUrl = banner ?: item.imageUrl)
            },
            HomeSection.Airing to data.airing?.media.orEmpty().filterNotNull().map { media ->
                mapItem(media.animeBrief).copy(description = media.description.orEmpty())
            },
            HomeSection.Trending to trending.drop(1).map { (item, _) -> item },
            HomeSection.Season to data.season?.media.orEmpty().mapNotNull { it?.animeBrief?.let(::mapItem) },
            HomeSection.Upcoming to data.upcoming?.media.orEmpty().mapNotNull { it?.animeBrief?.let(::mapItem) },
            HomeSection.Top to data.top?.media.orEmpty().mapNotNull { it?.animeBrief?.let(::mapItem) },
        )
    }

    private fun mapItem(item: AnimeBrief) = HomeItemEntity(
        id = item.id.toLong(),
        title = item.title?.let { it.userPreferred ?: it.romaji ?: it.english ?: it.native }.orEmpty(),
        imageUrl = item.coverImage?.let { it.extraLarge ?: it.large ?: it.medium }.orEmpty(),
    )
}
