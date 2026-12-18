package com.dezdeqness.data.shikimori.home.datasource

import com.dezdeqness.contract.home.model.HomeEntity
import com.dezdeqness.data.type.OrderEnum

internal interface ShikimoriHomeRemoteDataSource {

    suspend fun getHomeSections(
        genreIds: List<String>,
        limit: Int,
        order: OrderEnum,
        isAdultContentEnabled: Boolean,
    ): Result<HomeEntity>
}
