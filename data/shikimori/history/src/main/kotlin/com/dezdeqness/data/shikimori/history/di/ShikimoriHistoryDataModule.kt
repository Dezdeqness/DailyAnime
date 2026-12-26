package com.dezdeqness.data.shikimori.history.di

import com.dezdeqness.contract.history.model.HistoryEntity
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.data.core.cache.JsonCacheStore
import com.dezdeqness.data.core.cache.JsonListCache
import com.dezdeqness.data.shikimori.history.repository.ShikimoriLatestHistoryRepositoryImpl
import com.dezdeqness.foundation.di.SourceScope
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
abstract class ShikimoriHistoryDataModule {

    @SourceScope
    @Binds
    internal abstract fun bindLatestHistoryRepository(
        impl: ShikimoriLatestHistoryRepositoryImpl,
    ): LatestHistoryRepository

    companion object {

        @SourceScope
        @Provides
        fun provideHistoryCache(
            store: JsonCacheStore,
        ): JsonListCache<HistoryEntity> = JsonListCache(
            name = "shikimori_history",
            store = store,
            itemSerializer = HistoryEntity.serializer(),
        )
    }
}
