package com.dezdeqness.data.shikimori.character.di

import com.dezdeqness.contract.character.repository.CharacterRepository
import com.dezdeqness.data.shikimori.character.datasource.ShikimoriCharacterApiService
import com.dezdeqness.data.shikimori.character.datasource.ShikimoriCharacterRemoteDataSource
import com.dezdeqness.data.shikimori.character.datasource.ShikimoriCharacterRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.character.repository.ShikimoriCharacterRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class ShikimoriCharacterDataModule {
    @Binds
    internal abstract fun bindCharacterRepository(repository: ShikimoriCharacterRepositoryImpl): CharacterRepository

    @Binds
    internal abstract fun bindCharacterRemoteDataSource(
        dataSourceImpl: ShikimoriCharacterRemoteDataSourceImpl,
    ): ShikimoriCharacterRemoteDataSource

    companion object {
        @Provides
        internal fun provideCharacterApiService(retrofit: Retrofit): ShikimoriCharacterApiService =
            retrofit.create(ShikimoriCharacterApiService::class.java)
    }
}
