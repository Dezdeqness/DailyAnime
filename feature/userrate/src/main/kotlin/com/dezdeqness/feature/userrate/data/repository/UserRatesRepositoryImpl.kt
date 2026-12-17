package com.dezdeqness.feature.userrate.data.repository

import com.dezdeqness.contract.anime.model.UserRateEntity
import com.dezdeqness.contract.settings.models.AdultContentPreference
import com.dezdeqness.contract.settings.repository.SettingsRepository
import com.dezdeqness.contract.user.repository.UserRepository
import com.dezdeqness.contract.userrate.repository.UserRatesRepository
import com.dezdeqness.data.core.UserLocalNotFound
import com.dezdeqness.feature.userrate.data.datasource.UserRatesLocalDataSource
import com.dezdeqness.feature.userrate.data.datasource.UserRatesRemoteDataSource
import javax.inject.Inject

internal class UserRatesRepositoryImpl @Inject constructor(
    private val userRepository: UserRepository,
    private val userRatesRemoteDataSource: UserRatesRemoteDataSource,
    private val userRatesLocalDataSource: UserRatesLocalDataSource,
    private val settingsRepository: SettingsRepository,
) : UserRatesRepository {

    override suspend fun getUserRates(
        status: String,
        page: Int,
        limit: Int,
    ): Result<List<UserRateEntity>> {
        val profile = userRepository.getProfileLocal() ?: return Result.failure(UserLocalNotFound())

        return userRatesRemoteDataSource
            .getUserRates(
                userId = profile.id,
                page = page,
                status = status,
                limit = limit,
            )
            .onSuccess { list ->
                userRatesLocalDataSource.saveUserRates(list)
            }
    }

    override suspend fun searchUserRates(
        search: String,
        statuses: String,
        page: Int,
        limit: Int,
    ): Result<List<UserRateEntity>> {
        val isAdultContentEnabled = settingsRepository.getPreference(AdultContentPreference)

        return userRatesRemoteDataSource
            .searchUserRates(
                search = search,
                statuses = statuses,
                page = page,
                limit = limit,
                isAdultContentEnabled = isAdultContentEnabled,
            )
            .onSuccess { list ->
                userRatesLocalDataSource.saveUserRates(list)
            }
    }

    override fun getLocalUserRate(rateId: Long) = userRatesLocalDataSource.getUserRate(rateId = rateId)

    override fun updateUserRate(
        rateId: Long,
        status: String,
        episodes: Long,
        score: Float,
        comment: String,
        rewatches: Long,
    ): Result<UserRateEntity> {
        val localUserRate = userRatesLocalDataSource.getUserRate(rateId)
            ?: return Result.failure(UserLocalNotFound())

        val result = userRatesRemoteDataSource.updateUserRate(
            rateId = rateId,
            score = score,
            status = status,
            episodes = episodes,
            volumes = localUserRate.volumes,
            rewatches = rewatches,
            chapters = localUserRate.chapters,
            comment = comment,
        )
        return result
            .onSuccess { entity ->
                userRatesLocalDataSource.updateUserRate(entity)
            }
    }

    override fun incrementUserRate(rateId: Long): Result<UserRateEntity> {
        val result = userRatesRemoteDataSource.incrementUserRate(
            rateId = rateId,
        )
        return result
            .onSuccess { entity ->
                userRatesLocalDataSource.updateUserRate(entity)
            }
    }

    override fun createUserRate(
        targetId: String,
        status: String,
        episodes: Long,
        score: Float,
        comment: String,
        rewatches: Long,
    ): Result<UserRateEntity> {
        val profile = userRepository.getProfileLocal()
            ?: return Result.failure(UserLocalNotFound())

        val result = userRatesRemoteDataSource.createUserRate(
            userId = profile.id,
            targetId = targetId,
            targetType = "Anime",
            score = score,
            status = status,
            episodes = episodes,
            volumes = 0,
            rewatches = rewatches,
            chapters = 0,
            comment = comment,
        )
        return result
            .onSuccess { entity ->
                userRatesLocalDataSource.insertUserRate(entity)
            }
    }

    override fun deleteUserRate(rateId: Long) = userRatesRemoteDataSource
        .deleteUserRateByRateId(rateId)
        .onSuccess { userRatesLocalDataSource.deleteUserRatesByRateId(rateId) }

    override fun updateLocalUserRate(userRateEntity: UserRateEntity) {
        userRatesLocalDataSource.updateUserRate(userRateEntity)
    }
}
