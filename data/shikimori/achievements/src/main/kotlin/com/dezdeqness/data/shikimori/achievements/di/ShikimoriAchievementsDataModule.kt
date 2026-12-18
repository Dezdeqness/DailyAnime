package com.dezdeqness.data.shikimori.achievements.di

import com.dezdeqness.contract.achievements.repository.AchievementConfigRepository
import com.dezdeqness.contract.achievements.repository.AchievementRepository
import com.dezdeqness.data.shikimori.achievements.ShikimoriAchievementApiService
import com.dezdeqness.data.shikimori.achievements.ShikimoriAchievementConfigRepositoryImpl
import com.dezdeqness.data.shikimori.achievements.ShikimoriAchievementRemoteDataSource
import com.dezdeqness.data.shikimori.achievements.ShikimoriAchievementRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.achievements.ShikimoriAchievementRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class ShikimoriAchievementsDataModule {
    companion object {
        @Provides
        internal fun provideAchievementApiService(retrofit: Retrofit): ShikimoriAchievementApiService =
            retrofit.create(ShikimoriAchievementApiService::class.java)
    }

    @Binds
    internal abstract fun bindAchievementRemoteDataSource(
        impl: ShikimoriAchievementRemoteDataSourceImpl,
    ): ShikimoriAchievementRemoteDataSource

    @Binds
    internal abstract fun bindAchievementRepository(
        impl: ShikimoriAchievementRepositoryImpl,
    ): AchievementRepository

    @Binds
    internal abstract fun bindAchievementConfigRepository(
        impl: ShikimoriAchievementConfigRepositoryImpl,
    ): AchievementConfigRepository
}
