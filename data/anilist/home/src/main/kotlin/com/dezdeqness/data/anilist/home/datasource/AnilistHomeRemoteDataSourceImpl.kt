package com.dezdeqness.data.anilist.home.datasource

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import com.dezdeqness.data.anilist.graphql.HomeSectionsQuery
import com.dezdeqness.data.anilist.home.AnilistSeasons
import com.dezdeqness.data.anilist.home.mapper.AnilistHomeMapper
import com.dezdeqness.data.anilist.remote.di.AnilistRemoteModule
import com.dezdeqness.data.core.BaseDataSource
import com.dezdeqness.data.core.createGraphqlException
import javax.inject.Inject
import javax.inject.Named

internal class AnilistHomeRemoteDataSourceImpl @Inject constructor(
    @Named(AnilistRemoteModule.GRAPHQL_CLIENT) private val apolloClient: ApolloClient,
    private val mapper: AnilistHomeMapper,
) : BaseDataSource(), AnilistHomeRemoteDataSource {

    override suspend fun getHome(seasons: AnilistSeasons, isAdultContentHidden: Boolean) = tryWithCatchSuspend {
        val query = HomeSectionsQuery(
            perPage = ROW_SIZE,
            airingPerPage = AIRING_SIZE,
            season = seasons.current.season,
            seasonYear = seasons.current.year,
            nextSeason = seasons.next.season,
            nextSeasonYear = seasons.next.year,
            isAdult = if (isAdultContentHidden) Optional.present(false) else Optional.absent(),
        )
        val response = apolloClient.query(query).execute()
        val data = response.data

        if (data == null || response.hasErrors()) throw response.createGraphqlException()

        Result.success(mapper.map(data))
    }

    private companion object {
        const val ROW_SIZE = 10
        const val AIRING_SIZE = 5
    }
}
