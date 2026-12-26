package com.dezdeqness.data.shikimori.history.repository

import com.dezdeqness.contract.history.model.HistoryEntity
import com.dezdeqness.contract.history.repository.HistoryRepository
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.data.core.cache.JsonListCache
import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

internal class ShikimoriLatestHistoryRepositoryImpl @Inject constructor(
    private val historyRepository: HistoryRepository,
    private val cache: JsonListCache<HistoryEntity>,
    private val dispatcherProvider: CoroutineDispatcherProvider,
) : LatestHistoryRepository {

    override fun observeLatestHistory(): Flow<List<HistoryEntity>?> = cache.observe(LATEST_KEY)

    override suspend fun getLatestHistoryLocal(): List<HistoryEntity>? = cache.get(LATEST_KEY)

    override suspend fun refresh(force: Boolean): Result<Unit> {
        if (!force && cache.isFresh(LATEST_KEY, CACHE_TTL_MILLIS)) return Result.success(Unit)

        return withContext(dispatcherProvider.io()) { historyRepository.getUserHistory(page = 1, limit = 1) }
            .map { history -> cache.put(LATEST_KEY, history.take(1)) }
    }

    override suspend fun clear() = cache.remove(LATEST_KEY)

    private companion object {
        const val LATEST_KEY = "latest"
        const val CACHE_TTL_MILLIS = 10 * 60 * 1000L
    }
}
