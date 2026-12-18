package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.person.model.PersonDetailsEntity
import com.dezdeqness.contract.person.repository.PersonRepository
import javax.inject.Inject

class UnsupportedPersonRepository @Inject constructor() : PersonRepository {

    override suspend fun getPersonDetailsById(id: Long): Result<PersonDetailsEntity> = unsupported()
}
