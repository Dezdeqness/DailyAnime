package com.dezdeqness.data.shikimori.person.di

import com.dezdeqness.contract.person.repository.PersonRepository
import com.dezdeqness.data.shikimori.person.datasource.ShikimoriPersonApiService
import com.dezdeqness.data.shikimori.person.datasource.ShikimoriPersonRemoteDataSource
import com.dezdeqness.data.shikimori.person.datasource.ShikimoriPersonRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.person.repository.ShikimoriPersonRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class ShikimoriPersonDataModule {
    @Binds
    internal abstract fun bindPersonRepository(repository: ShikimoriPersonRepositoryImpl): PersonRepository

    @Binds
    internal abstract fun bindPersonRemoteDataSource(
        dataSourceImpl: ShikimoriPersonRemoteDataSourceImpl,
    ): ShikimoriPersonRemoteDataSource

    companion object {
        @Provides
        internal fun providePersonApiService(retrofit: Retrofit): ShikimoriPersonApiService =
            retrofit.create(ShikimoriPersonApiService::class.java)
    }
}
