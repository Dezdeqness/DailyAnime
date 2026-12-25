package com.dezdeqness.contract.history.repository

import com.dezdeqness.contract.history.model.HistoryEntity
import kotlinx.coroutines.flow.Flow

interface LatestHistoryRepository {
    fun observeLatestHistory(): Flow<List<HistoryEntity>?>
    suspend fun getLatestHistoryLocal(): List<HistoryEntity>?
    suspend fun refresh(force: Boolean): Result<Unit>
    suspend fun clear()
}
