package com.dezdeqness.data.shikimori.person.repository

import com.dezdeqness.contract.person.model.PersonDetailsEntity
import com.dezdeqness.contract.person.repository.PersonRepository
import com.dezdeqness.data.shikimori.person.datasource.ShikimoriPersonRemoteDataSource
import com.dezdeqness.foundation.Logger
import javax.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

internal class ShikimoriPersonRepositoryImpl @Inject constructor(
    private val personRemoteDataSource: ShikimoriPersonRemoteDataSource,
    private val logger: Logger,
) : PersonRepository {

    override suspend fun getPersonDetailsById(id: Long): Result<PersonDetailsEntity> = coroutineScope {
        val credits = async { personRemoteDataSource.getPersonCredits(id) }

        personRemoteDataSource.getPersonDetailsById(id).map { details ->
            credits.await().fold(
                onSuccess = { details.copy(characters = it.characters, works = it.works) },
                onFailure = { error ->
                    logger.logInfo(TAG, "Error during loading person credits, id: $id", error)
                    details
                },
            )
        }
    }

    private companion object {
        const val TAG = "ShikimoriPersonRepositoryImpl"
    }
}
