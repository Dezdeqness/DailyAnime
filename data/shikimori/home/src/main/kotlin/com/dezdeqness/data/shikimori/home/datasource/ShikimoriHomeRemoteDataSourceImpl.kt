package com.dezdeqness.data.shikimori.home.datasource

import com.apollographql.apollo.ApolloClient
import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.data.HomeQuery
import com.dezdeqness.data.core.BaseDataSource
import com.dezdeqness.data.core.createGraphqlException
import com.dezdeqness.data.fragment.HomeAnime
import com.dezdeqness.data.type.OrderEnum
import com.dezdeqness.data.util.TimestampConverter
import javax.inject.Inject
import javax.inject.Named

internal class ShikimoriHomeRemoteDataSourceImpl @Inject constructor(
    @Named("shikimori_graphql_client") private val apolloClient: ApolloClient,
    private val timestampConverter: TimestampConverter,
) : ShikimoriHomeRemoteDataSource, BaseDataSource() {

    override suspend fun getHome(
        genres: List<HomeSection.Genre>,
        isAdultContentEnabled: Boolean,
    ) = tryWithCatchSuspend {
        val (genre1, genre2, genre3) = genres.map { it.numericId }
        val response = apolloClient.query(
            HomeQuery(
                genre1 = genre1,
                genre2 = genre2,
                genre3 = genre3,
                limit = ROW_LIMIT,
                order = OrderEnum.popularity,
                adultContent = isAdultContentEnabled,
            ),
        ).execute()

        val data = response.data

        if (data != null && response.hasErrors().not()) {
            val newThisWeek = data
                .c
                .asSequence()
                .map { it.homeAnime }
                .filter { it.nextEpisodeAt != null && it.descriptionHtml != null }
                .sortedByDescending { timestampConverter.convertToTimeStamp(it.nextEpisodeAt.toString()) }
                .take(NEW_THIS_WEEK_LIMIT)
                .map { mapItem(it).copy(description = it.descriptionHtml.orEmpty()) }
                .toList()

            val rows = listOf(
                data.q1.map { mapItem(it.homeAnime) },
                data.q2.map { mapItem(it.homeAnime) },
                data.q3.map { mapItem(it.homeAnime) },
            )

            Result.success(genres.zip(rows).toMap() + (HomeSection.NewThisWeek to newThisWeek))
        } else {
            throw response.createGraphqlException()
        }
    }

    private fun mapItem(anime: HomeAnime) = HomeItemEntity(
        id = anime.id.toLong(),
        title = anime.russian.orEmpty().ifEmpty { anime.name },
        imageUrl = anime.poster?.originalUrl.orEmpty(),
    )

    private companion object {
        const val ROW_LIMIT = 10
        const val NEW_THIS_WEEK_LIMIT = 5
    }
}
