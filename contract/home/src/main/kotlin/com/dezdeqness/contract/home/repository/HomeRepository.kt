package com.dezdeqness.contract.home.repository

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.source.HomeSection
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun observeSection(section: HomeSection): Flow<List<HomeItemEntity>?>

    suspend fun getSectionLocal(section: HomeSection): List<HomeItemEntity>?

    suspend fun refresh(sections: List<HomeSection>, force: Boolean): Result<Unit>
}
