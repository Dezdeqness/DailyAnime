package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.achievements.model.AchievementConfigDataEntity
import com.dezdeqness.contract.achievements.model.AchievementEntity
import com.dezdeqness.contract.achievements.repository.AchievementConfigRepository
import com.dezdeqness.contract.achievements.repository.AchievementRepository
import javax.inject.Inject

class UnsupportedAchievementRepository @Inject constructor() : AchievementRepository {

    override fun fetchAchievementsByUserId(id: Long): Result<List<AchievementEntity>> = unsupported()
}

class UnsupportedAchievementConfigRepository @Inject constructor() : AchievementConfigRepository {

    override fun getConfig() = AchievementConfigDataEntity()
}
