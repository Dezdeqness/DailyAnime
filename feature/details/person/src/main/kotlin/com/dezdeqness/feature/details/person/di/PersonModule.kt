package com.dezdeqness.feature.details.person.di

import com.dezdeqness.contract.person.repository.PersonRepository
import com.dezdeqness.feature.details.person.data.datasource.PersonApiService
import com.dezdeqness.feature.details.person.data.datasource.PersonRemoteDataSource
import com.dezdeqness.feature.details.person.data.datasource.PersonRemoteDataSourceImpl
import com.dezdeqness.feature.details.person.data.repository.PersonRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class PersonModule {

    @Binds
    internal abstract fun bindPersonRepository(repository: PersonRepositoryImpl): PersonRepository

    @Binds
    internal abstract fun bindPersonRemoteDataSource(dataSourceImpl: PersonRemoteDataSourceImpl): PersonRemoteDataSource

    companion object {
        @Provides
        internal fun providePersonApiService(retrofit: Retrofit): PersonApiService =
            retrofit.create(PersonApiService::class.java)
    }
}
