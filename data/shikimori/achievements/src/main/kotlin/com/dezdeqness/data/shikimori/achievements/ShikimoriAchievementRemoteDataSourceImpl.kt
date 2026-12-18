package com.dezdeqness.data.shikimori.achievements

import com.dezdeqness.data.core.BaseDataSource
import com.dezdeqness.data.core.createApiException
import dagger.Lazy
import javax.inject.Inject

internal class ShikimoriAchievementRemoteDataSourceImpl @Inject constructor(
    private val achievementApiService: Lazy<ShikimoriAchievementApiService>,
    private val achievementMapper: AchievementMapper,
) : ShikimoriAchievementRemoteDataSource, BaseDataSource() {
    override fun getAchievementList(userId: Long) = tryWithCatch {
        val response = achievementApiService.get().getAchievementList(userId = userId).execute()

        val responseBody = response.body()
        if (response.isSuccessful && responseBody != null) {
            Result.success(
                responseBody.map(achievementMapper::fromResponse),
            )
        } else {
            throw response.createApiException()
        }
    }
}
