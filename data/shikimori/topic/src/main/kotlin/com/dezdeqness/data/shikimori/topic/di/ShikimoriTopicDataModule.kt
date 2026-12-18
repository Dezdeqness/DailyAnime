package com.dezdeqness.data.shikimori.topic.di

import com.dezdeqness.contract.topic.repository.TopicRepository
import com.dezdeqness.data.shikimori.topic.ShikimoriTopicApiService
import com.dezdeqness.data.shikimori.topic.ShikimoriTopicRemoteDataSource
import com.dezdeqness.data.shikimori.topic.ShikimoriTopicRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.topic.ShikimoriTopicRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class ShikimoriTopicDataModule {
    companion object {
        @Provides
        internal fun provideTopicApiService(retrofit: Retrofit): ShikimoriTopicApiService =
            retrofit.create(ShikimoriTopicApiService::class.java)
    }

    @Binds
    internal abstract fun bindTopicRemoteDataSource(
        impl: ShikimoriTopicRemoteDataSourceImpl,
    ): ShikimoriTopicRemoteDataSource

    @Binds
    internal abstract fun bindTopicRepository(impl: ShikimoriTopicRepositoryImpl): TopicRepository
}
