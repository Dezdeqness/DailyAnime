package com.dezdeqness.data.shikimori.character.repository

import com.dezdeqness.contract.character.repository.CharacterRepository
import com.dezdeqness.data.shikimori.character.datasource.ShikimoriCharacterRemoteDataSource
import javax.inject.Inject

internal class ShikimoriCharacterRepositoryImpl @Inject constructor(
    private val characterRemoteDataSource: ShikimoriCharacterRemoteDataSource,
) : CharacterRepository {
    override fun getCharacterDetailsById(id: Long) = characterRemoteDataSource.getCharacterDetailsById(id)
}
