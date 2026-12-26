package com.dezdeqness.data.anilist.home.repository

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.contract.settings.models.AdultContentPreference
import com.dezdeqness.contract.settings.repository.SettingsRepository
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.data.anilist.home.AnilistSeasonResolver
import com.dezdeqness.data.anilist.home.datasource.AnilistHomeRemoteDataSource
import com.dezdeqness.data.core.cache.JsonListCache
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

internal class AnilistHomeRepositoryImpl @Inject constructor(
    private val remoteDataSource: AnilistHomeRemoteDataSource,
    private val cache: JsonListCache<HomeItemEntity>,
    private val settingsRepository: SettingsRepository,
    private val seasonResolver: AnilistSeasonResolver,
) : HomeRepository {

    override fun observeSection(section: HomeSection): Flow<List<HomeItemEntity>?> = cache.observe(section.key)

    override suspend fun getSectionLocal(section: HomeSection): List<HomeItemEntity>? = cache.get(section.key)

    override suspend fun refresh(sections: List<HomeSection>, force: Boolean): Result<Unit> {
        if (!force && sections.all { cache.isFresh(it.key, CACHE_TTL_MILLIS) }) return Result.success(Unit)

        return remoteDataSource
            .getHome(
                seasons = seasonResolver.resolve(),
                isAdultContentHidden = !settingsRepository.getPreference(AdultContentPreference),
            )
            .map { home -> home.forEach { (section, items) -> cache.put(section.key, items) } }
    }

    private companion object {
        const val CACHE_TTL_MILLIS = 15 * 60 * 1000L
    }
}
