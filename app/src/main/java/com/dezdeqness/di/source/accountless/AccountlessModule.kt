package com.dezdeqness.di.source.accountless

import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.contract.auth.repository.AuthRepository
import com.dezdeqness.contract.favourite.repository.FavouriteRepository
import com.dezdeqness.contract.favourite.usecases.ObserveFavouriteStatusUseCase
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.contract.userrate.repository.UserRatesRepository
import com.dezdeqness.domain.favourite.usecases.ObserveFavouriteStatusUseCaseImpl
import dagger.Binds
import dagger.Module

@Module
abstract class AccountlessModule {

    @Binds
    abstract fun bindAuthRepository(impl: AccountlessAuthRepository): AuthRepository

    @Binds
    abstract fun bindSessionManager(impl: AccountlessSessionManager): SessionManager

    @Binds
    abstract fun bindUserRatesRepository(impl: AccountlessUserRatesRepository): UserRatesRepository

    @Binds
    abstract fun bindLatestHistoryRepository(impl: AccountlessLatestHistoryRepository): LatestHistoryRepository

    @Binds
    abstract fun bindFavouriteRepository(impl: AccountlessFavouriteRepository): FavouriteRepository

    @Binds
    abstract fun bindObserveFavouriteStatusUseCase(
        impl: ObserveFavouriteStatusUseCaseImpl,
    ): ObserveFavouriteStatusUseCase
}
