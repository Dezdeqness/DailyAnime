package com.dezdeqness.contract.userrate.repository

import com.dezdeqness.contract.anime.model.UserRateEntity

interface UserRatesRepository {

    suspend fun getUserRates(status: String, page: Int = 1, limit: Int = 50): Result<List<UserRateEntity>>

    suspend fun searchUserRates(
        search: String,
        statuses: String = "planned,watching,rewatching,completed,on_hold,dropped",
        page: Int = 1,
        limit: Int = 50,
    ): Result<List<UserRateEntity>>

    fun getLocalUserRate(rateId: Long): UserRateEntity?

    fun updateUserRate(
        rateId: Long,
        status: String,
        episodes: Long,
        score: Float,
        comment: String,
        rewatches: Long,
    ): Result<UserRateEntity>

    fun createUserRate(
        targetId: String,
        status: String,
        episodes: Long,
        score: Float,
        comment: String,
        rewatches: Long,
    ): Result<UserRateEntity>

    fun incrementUserRate(rateId: Long): Result<UserRateEntity>

    fun deleteUserRate(rateId: Long): Result<Unit>

    fun updateLocalUserRate(userRateEntity: UserRateEntity)
}
