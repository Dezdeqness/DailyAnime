package com.dezdeqness.feature.userrate.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
internal interface UserRatesDao {

    @Query("SELECT * FROM 'user_rate'")
    fun getUserRates(): List<UserRateLocal>

    @Query("SELECT * FROM 'user_rate' WHERE status = :status")
    fun getUserRates(status: String): List<UserRateLocal>

    @Query("SELECT * FROM 'user_rate' WHERE id = :rateId")
    fun getUserRateByRateId(rateId: Long): UserRateLocal?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun saveUserRates(list: List<UserRateLocal>)

    @Query("DELETE FROM 'user_rate' WHERE id = :rateId")
    fun deleteUserRateByRateId(rateId: Long)

    @Query("DELETE FROM 'user_rate'")
    fun deleteUserRates()

    @Query("DELETE FROM 'user_rate' WHERE status = :status")
    fun deleteUserRatesByStatus(status: String)

    @Suppress("ktlint:standard:max-line-length")
    @Query(
        "UPDATE 'user_rate' SET score = :score, status = :status, episodes = :episodes, text = :text, rewatches = :rewatches WHERE id = :rateId",
    )
    fun updateUserRate(
        rateId: Int,
        score: Int,
        status: String,
        episodes: Int,
        text: String,
        rewatches: Long,
    )

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertUserRate(userRate: UserRateLocal)
}
