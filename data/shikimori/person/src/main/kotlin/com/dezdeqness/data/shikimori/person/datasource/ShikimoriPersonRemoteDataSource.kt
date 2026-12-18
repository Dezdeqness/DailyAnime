package com.dezdeqness.data.shikimori.person.datasource

import com.dezdeqness.contract.person.model.PersonCreditsEntity
import com.dezdeqness.contract.person.model.PersonDetailsEntity

internal interface ShikimoriPersonRemoteDataSource {
    suspend fun getPersonDetailsById(id: Long): Result<PersonDetailsEntity>

    suspend fun getPersonCredits(id: Long): Result<PersonCreditsEntity>
}
