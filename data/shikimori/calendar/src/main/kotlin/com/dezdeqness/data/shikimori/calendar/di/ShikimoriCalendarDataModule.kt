package com.dezdeqness.data.shikimori.calendar.di

import com.dezdeqness.contract.calendar.repository.CalendarRepository
import com.dezdeqness.data.shikimori.calendar.ShikimoriCalendarApiService
import com.dezdeqness.data.shikimori.calendar.ShikimoriCalendarRemoteDataSource
import com.dezdeqness.data.shikimori.calendar.ShikimoriCalendarRemoteDataSourceImpl
import com.dezdeqness.data.shikimori.calendar.ShikimoriCalendarRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
abstract class ShikimoriCalendarDataModule {
    companion object {
        @Provides
        internal fun provideCalendarApiService(retrofit: Retrofit): ShikimoriCalendarApiService =
            retrofit.create(ShikimoriCalendarApiService::class.java)
    }

    @Binds
    internal abstract fun bindCalendarRemoteDataSource(
        calendarRemoteDataSource: ShikimoriCalendarRemoteDataSourceImpl,
    ): ShikimoriCalendarRemoteDataSource

    @Binds
    internal abstract fun bindCalendarRepository(
        calendarRepositoryImpl: ShikimoriCalendarRepositoryImpl,
    ): CalendarRepository
}
