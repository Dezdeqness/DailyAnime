package com.dezdeqness.data.anilist.home.datasource

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.data.anilist.home.AnilistSeasons

internal interface AnilistHomeRemoteDataSource {
    suspend fun getHome(
        seasons: AnilistSeasons,
        isAdultContentHidden: Boolean,
    ): Result<Map<HomeSection, List<HomeItemEntity>>>
}
