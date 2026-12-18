package com.dezdeqness.data.shikimori.character.datasource

import com.dezdeqness.contract.character.model.CharacterDetailsEntity

internal interface ShikimoriCharacterRemoteDataSource {
    fun getCharacterDetailsById(id: Long): Result<CharacterDetailsEntity>
}
