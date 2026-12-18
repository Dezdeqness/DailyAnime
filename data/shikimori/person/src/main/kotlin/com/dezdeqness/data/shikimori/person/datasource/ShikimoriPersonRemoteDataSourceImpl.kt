package com.dezdeqness.data.shikimori.person.datasource

import com.apollographql.apollo.ApolloClient
import com.dezdeqness.data.PersonQuery
import com.dezdeqness.data.core.BaseDataSource
import com.dezdeqness.data.core.createApiException
import com.dezdeqness.data.core.createGraphqlException
import com.dezdeqness.data.mapper.PersonMapper
import com.dezdeqness.data.shikimori.person.mapper.PersonCreditsMapper
import dagger.Lazy
import javax.inject.Inject
import javax.inject.Named

internal class ShikimoriPersonRemoteDataSourceImpl @Inject constructor(
    @Named("shikimori_graphql_client") private val apolloClient: ApolloClient,
    private val apiService: Lazy<ShikimoriPersonApiService>,
    private val personMapper: PersonMapper,
    private val personCreditsMapper: PersonCreditsMapper,
) : BaseDataSource(), ShikimoriPersonRemoteDataSource {

    override suspend fun getPersonDetailsById(id: Long) = tryWithCatchSuspend {
        val response = apolloClient.query(PersonQuery(id.toString())).execute()

        val data = response.data

        if (data != null && response.hasErrors().not()) {
            val person = data.people.first()
            Result.success(personMapper.fromResponse(person))
        } else {
            throw response.createGraphqlException()
        }
    }

    override suspend fun getPersonCredits(id: Long) = tryWithCatchSuspend {
        val response = apiService.get().getPersonCredits(id).execute()

        val responseBody = response.body()

        if (response.isSuccessful && responseBody != null) {
            Result.success(personCreditsMapper.fromResponse(responseBody))
        } else {
            throw response.createApiException()
        }
    }
}
