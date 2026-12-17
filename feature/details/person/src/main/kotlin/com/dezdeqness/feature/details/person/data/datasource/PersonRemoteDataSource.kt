package com.dezdeqness.feature.details.person.data.datasource

import com.dezdeqness.contract.person.model.PersonCreditsEntity
import com.dezdeqness.contract.person.model.PersonDetailsEntity

internal interface PersonRemoteDataSource {
    suspend fun getPersonDetailsById(id: Long): Result<PersonDetailsEntity>

    suspend fun getPersonCredits(id: Long): Result<PersonCreditsEntity>
}
