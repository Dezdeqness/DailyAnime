package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.home.model.HomeEntity
import com.dezdeqness.contract.home.repository.HomeRepository
import javax.inject.Inject

class UnsupportedHomeRepository @Inject constructor() : HomeRepository {

    override suspend fun getHomeSections(genreIds: List<String>): Result<HomeEntity> = unsupported()
}
