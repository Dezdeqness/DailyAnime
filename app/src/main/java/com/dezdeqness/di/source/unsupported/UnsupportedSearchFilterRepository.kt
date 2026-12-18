package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.filter.model.FilterEntity
import com.dezdeqness.contract.filter.repository.SearchFilterRepository
import javax.inject.Inject

class UnsupportedSearchFilterRepository @Inject constructor() : SearchFilterRepository {

    override fun getFilterConfiguration(): List<FilterEntity> = emptyList()
}
