package com.dezdeqness.data.shikimori.achievements

import com.dezdeqness.contract.achievements.repository.AchievementRepository
import javax.inject.Inject

internal class ShikimoriAchievementRepositoryImpl @Inject constructor(
    private val achievementRemoteDataSource: ShikimoriAchievementRemoteDataSource,
) : AchievementRepository {
    override fun fetchAchievementsByUserId(id: Long) =
        achievementRemoteDataSource.getAchievementList(userId = id)
}
