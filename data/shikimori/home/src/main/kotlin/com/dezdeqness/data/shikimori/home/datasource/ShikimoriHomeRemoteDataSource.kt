package com.dezdeqness.data.shikimori.home.datasource

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.source.HomeSection

internal interface ShikimoriHomeRemoteDataSource {

    suspend fun getHome(
        genres: List<HomeSection.Genre>,
        isAdultContentEnabled: Boolean,
    ): Result<Map<HomeSection, List<HomeItemEntity>>>
}
