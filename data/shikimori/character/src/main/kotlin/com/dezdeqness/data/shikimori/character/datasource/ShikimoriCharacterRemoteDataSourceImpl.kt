package com.dezdeqness.data.shikimori.character.datasource

import com.dezdeqness.contract.character.model.CharacterDetailsEntity
import com.dezdeqness.data.core.BaseDataSource
import com.dezdeqness.data.core.createApiException
import com.dezdeqness.data.mapper.CharacterMapper
import dagger.Lazy
import javax.inject.Inject

internal class ShikimoriCharacterRemoteDataSourceImpl @Inject constructor(
    private val apiService: Lazy<ShikimoriCharacterApiService>,
    private val characterMapper: CharacterMapper,
) : ShikimoriCharacterRemoteDataSource, BaseDataSource() {

    override fun getCharacterDetailsById(id: Long): Result<CharacterDetailsEntity> = tryWithCatch {
        val response = apiService.get().getCharacterDetails(id).execute()

        val responseBody = response.body()

        if (response.isSuccessful && responseBody != null) {
            val screenshots = characterMapper.fromResponse(responseBody)
            Result.success(screenshots)
        } else {
            throw response.createApiException()
        }
    }
}
