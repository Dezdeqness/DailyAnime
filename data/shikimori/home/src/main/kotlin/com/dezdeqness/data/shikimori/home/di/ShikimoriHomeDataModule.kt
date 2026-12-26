package com.dezdeqness.data.shikimori.home.di

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.data.core.cache.JsonCacheStore
import com.dezdeqness.data.core.cache.JsonListCache
import com.dezdeqness.data.shikimori.home.datasource.ShikimoriHomeRemoteDataSource
import com.dezdeqness.data.shikimori.home.datasource.ShikimoriHomeRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.home.repository.ShikimoriHomeRepositoryImpl
import com.dezdeqness.foundation.di.SourceScope
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
abstract class ShikimoriHomeDataModule {

    @Binds
    internal abstract fun bindHomeRemoteDataSource(
        impl: ShikimoriHomeRemoteDataSourceImpl,
    ): ShikimoriHomeRemoteDataSource

    @SourceScope
    @Binds
    internal abstract fun bindHomeRepository(impl: ShikimoriHomeRepositoryImpl): HomeRepository

    companion object {

        @SourceScope
        @Provides
        fun provideHomeCache(
            store: JsonCacheStore,
        ): JsonListCache<HomeItemEntity> = JsonListCache(
            name = "shikimori_home",
            store = store,
            itemSerializer = HomeItemEntity.serializer(),
        )
    }
}
