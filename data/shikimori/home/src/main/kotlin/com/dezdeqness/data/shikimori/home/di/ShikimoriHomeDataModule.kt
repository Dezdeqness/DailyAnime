package com.dezdeqness.data.shikimori.home.di

import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.data.shikimori.home.datasource.ShikimoriHomeRemoteDataSource
import com.dezdeqness.data.shikimori.home.datasource.ShikimoriHomeRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.home.repository.ShikimoriHomeRepositoryImpl
import dagger.Binds
import dagger.Module

@Module
abstract class ShikimoriHomeDataModule {

    @Binds
    internal abstract fun bindHomeRepository(impl: ShikimoriHomeRepositoryImpl): HomeRepository

    @Binds
    internal abstract fun bindHomeRemoteDataSource(
        impl: ShikimoriHomeRemoteDataSourceImpl,
    ): ShikimoriHomeRemoteDataSource
}
