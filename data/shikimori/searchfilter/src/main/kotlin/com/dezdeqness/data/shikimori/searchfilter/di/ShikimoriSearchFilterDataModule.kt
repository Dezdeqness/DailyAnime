package com.dezdeqness.data.shikimori.searchfilter.di

import com.dezdeqness.contract.filter.repository.SearchFilterRepository
import com.dezdeqness.data.shikimori.searchfilter.repository.ShikimoriSearchFilterRepositoryImpl
import dagger.Binds
import dagger.Module

@Module
abstract class ShikimoriSearchFilterDataModule {

    @Binds
    internal abstract fun bindSearchFilterRepository(
        impl: ShikimoriSearchFilterRepositoryImpl,
    ): SearchFilterRepository
}
