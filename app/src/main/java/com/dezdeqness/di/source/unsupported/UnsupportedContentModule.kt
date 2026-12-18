package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.filter.repository.SearchFilterRepository
import dagger.Binds
import dagger.Module

@Module
abstract class UnsupportedContentModule {

    @Binds
    abstract fun bindSearchFilterRepository(impl: UnsupportedSearchFilterRepository): SearchFilterRepository
}
