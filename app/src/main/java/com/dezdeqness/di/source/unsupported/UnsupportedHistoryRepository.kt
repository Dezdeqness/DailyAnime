package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.history.model.HistoryEntity
import com.dezdeqness.contract.history.repository.HistoryRepository
import javax.inject.Inject

class UnsupportedHistoryRepository @Inject constructor() : HistoryRepository {

    override fun getUserHistory(page: Int, limit: Int): Result<List<HistoryEntity>> = unsupported()
}
