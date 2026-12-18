package com.dezdeqness.data.shikimori.forum.di

import com.dezdeqness.contract.forum.repository.ForumRepository
import com.dezdeqness.data.shikimori.forum.ShikimoriForumApiService
import com.dezdeqness.data.shikimori.forum.ShikimoriForumRemoteDataSource
import com.dezdeqness.data.shikimori.forum.ShikimoriForumRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.forum.ShikimoriForumRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class ShikimoriForumDataModule {
    companion object {
        @Provides
        internal fun provideForumApiService(retrofit: Retrofit): ShikimoriForumApiService =
            retrofit.create(ShikimoriForumApiService::class.java)
    }

    @Binds
    internal abstract fun bindForumRemoteDataSource(
        impl: ShikimoriForumRemoteDataSourceImpl,
    ): ShikimoriForumRemoteDataSource

    @Binds
    internal abstract fun bindForumRepository(impl: ShikimoriForumRepositoryImpl): ForumRepository
}
