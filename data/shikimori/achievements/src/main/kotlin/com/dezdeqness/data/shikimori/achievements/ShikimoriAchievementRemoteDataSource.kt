package com.dezdeqness.data.shikimori.achievements

import com.dezdeqness.contract.achievements.model.AchievementEntity

internal interface ShikimoriAchievementRemoteDataSource {
    fun getAchievementList(userId: Long): Result<List<AchievementEntity>>
}
