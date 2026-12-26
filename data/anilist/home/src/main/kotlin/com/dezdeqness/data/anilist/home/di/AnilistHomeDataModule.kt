package com.dezdeqness.data.anilist.home.di

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.data.anilist.home.datasource.AnilistHomeRemoteDataSource
import com.dezdeqness.data.anilist.home.datasource.AnilistHomeRemoteDataSourceImpl
import com.dezdeqness.data.anilist.home.repository.AnilistHomeRepositoryImpl
import com.dezdeqness.data.core.cache.JsonCacheStore
import com.dezdeqness.data.core.cache.JsonListCache
import com.dezdeqness.foundation.di.SourceScope
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
abstract class AnilistHomeDataModule {

    @Binds
    internal abstract fun bindHomeRemoteDataSource(
        impl: AnilistHomeRemoteDataSourceImpl,
    ): AnilistHomeRemoteDataSource

    @SourceScope
    @Binds
    internal abstract fun bindHomeRepository(impl: AnilistHomeRepositoryImpl): HomeRepository

    companion object {

        @SourceScope
        @Provides
        fun provideHomeCache(
            store: JsonCacheStore,
        ): JsonListCache<HomeItemEntity> = JsonListCache(
            name = "anilist_home",
            store = store,
            itemSerializer = HomeItemEntity.serializer(),
        )
    }
}
