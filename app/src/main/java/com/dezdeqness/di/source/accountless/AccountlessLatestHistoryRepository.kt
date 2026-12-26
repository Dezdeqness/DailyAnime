package com.dezdeqness.di.source.accountless

import com.dezdeqness.contract.history.model.HistoryEntity
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class AccountlessLatestHistoryRepository @Inject constructor() : LatestHistoryRepository {

    override fun observeLatestHistory(): Flow<List<HistoryEntity>?> = flowOf(emptyList())

    override suspend fun getLatestHistoryLocal(): List<HistoryEntity> = emptyList()

    override suspend fun refresh(force: Boolean): Result<Unit> = Result.success(Unit)

    override suspend fun clear() = Unit
}
