package com.dezdeqness.di.source.accountless

import com.dezdeqness.contract.anime.model.UserRateEntity
import com.dezdeqness.contract.userrate.repository.UserRatesRepository
import javax.inject.Inject

class AccountlessUserRatesRepository @Inject constructor() : UserRatesRepository {

    override suspend fun getUserRates(status: String, page: Int, limit: Int): Result<List<UserRateEntity>> =
        noAccount()

    override suspend fun searchUserRates(
        search: String,
        statuses: String,
        page: Int,
        limit: Int,
    ): Result<List<UserRateEntity>> = noAccount()

    override fun getLocalUserRate(rateId: Long): UserRateEntity? = null

    override fun updateUserRate(
        rateId: Long,
        status: String,
        episodes: Long,
        score: Float,
        comment: String,
        rewatches: Long,
    ): Result<UserRateEntity> = noAccount()

    override fun createUserRate(
        targetId: String,
        status: String,
        episodes: Long,
        score: Float,
        comment: String,
        rewatches: Long,
    ): Result<UserRateEntity> = noAccount()

    override fun incrementUserRate(rateId: Long): Result<UserRateEntity> = noAccount()

    override fun deleteUserRate(rateId: Long): Result<Unit> = noAccount()

    override fun updateLocalUserRate(userRateEntity: UserRateEntity) = Unit
}
