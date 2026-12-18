package com.dezdeqness.data.shikimori.home.datasource

import com.apollographql.apollo.ApolloClient
import com.dezdeqness.contract.home.model.HomeEntity
import com.dezdeqness.data.HomeQuery
import com.dezdeqness.data.core.BaseDataSource
import com.dezdeqness.data.core.createGraphqlException
import com.dezdeqness.data.mapper.AnimeMapper
import com.dezdeqness.data.type.OrderEnum
import javax.inject.Inject
import javax.inject.Named

internal class ShikimoriHomeRemoteDataSourceImpl @Inject constructor(
    @Named("shikimori_graphql_client") private val apolloClient: ApolloClient,
    private val animeMapper: AnimeMapper,
) : ShikimoriHomeRemoteDataSource, BaseDataSource() {

    override suspend fun getHomeSections(
        genreIds: List<String>,
        limit: Int,
        order: OrderEnum,
        isAdultContentEnabled: Boolean,
    ) = tryWithCatchSuspend {
        val response = apolloClient.query(
            HomeQuery(
                genre1 = genreIds[0],
                genre2 = genreIds[1],
                genre3 = genreIds[2],
                limit = limit,
                order = order,
                adultContent = isAdultContentEnabled,
            ),
        ).execute()

        val data = response.data

        if (data != null && response.hasErrors().not()) {
            val sectionCalendar = data
                .c
                .filter { it.homeAnime.nextEpisodeAt != null && it.homeAnime.description != null }
                .map { animeMapper.fromResponseCalendar(it.homeAnime) }
                .sortedByDescending { it.nextEpisodeTimestamp }
                .take(5)

            val sectionQ1 = data.q1.map { animeMapper.fromResponse(it.homeAnime) }
            val sectionQ2 = data.q2.map { animeMapper.fromResponse(it.homeAnime) }
            val sectionQ3 = data.q3.map { animeMapper.fromResponse(it.homeAnime) }

            Result.success(
                HomeEntity(
                    calendarSection = sectionCalendar,
                    genreSections = mapOf(
                        genreIds[0] to sectionQ1,
                        genreIds[1] to sectionQ2,
                        genreIds[2] to sectionQ3,
                    ),
                ),
            )
        } else {
            throw response.createGraphqlException()
        }
    }
}
