package com.dezdeqness.data.shikimori.home.repository

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.contract.settings.models.AdultContentPreference
import com.dezdeqness.contract.settings.repository.SettingsRepository
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.data.core.cache.JsonListCache
import com.dezdeqness.data.shikimori.home.datasource.ShikimoriHomeRemoteDataSource
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

internal class ShikimoriHomeRepositoryImpl @Inject constructor(
    private val remoteDataSource: ShikimoriHomeRemoteDataSource,
    private val cache: JsonListCache<HomeItemEntity>,
    private val settingsRepository: SettingsRepository,
) : HomeRepository {

    override fun observeSection(section: HomeSection): Flow<List<HomeItemEntity>?> = cache.observe(section.key)

    override suspend fun getSectionLocal(section: HomeSection): List<HomeItemEntity>? = cache.get(section.key)

    override suspend fun refresh(sections: List<HomeSection>, force: Boolean): Result<Unit> {
        if (!force && sections.all { cache.isFresh(it.key, CACHE_TTL_MILLIS) }) return Result.success(Unit)

        return remoteDataSource
            .getHome(
                genres = sections.filterIsInstance<HomeSection.Genre>(),
                isAdultContentEnabled = settingsRepository.getPreference(AdultContentPreference),
            )
            .map { home -> home.forEach { (section, items) -> cache.put(section.key, items) } }
    }

    private companion object {
        const val CACHE_TTL_MILLIS = 15 * 60 * 1000L
    }
}
