package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.character.model.CharacterDetailsEntity
import com.dezdeqness.contract.character.repository.CharacterRepository
import javax.inject.Inject

class UnsupportedCharacterRepository @Inject constructor() : CharacterRepository {

    override fun getCharacterDetailsById(id: Long): Result<CharacterDetailsEntity> = unsupported()
}
