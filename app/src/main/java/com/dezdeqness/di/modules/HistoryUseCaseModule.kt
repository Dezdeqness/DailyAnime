package com.dezdeqness.di.modules

import com.dezdeqness.contract.history.usecases.GetHistoryUseCase
import com.dezdeqness.contract.history.usecases.GetLatestHistoryItemUseCase
import com.dezdeqness.domain.history.usecases.GetHistoryUseCaseImpl
import com.dezdeqness.domain.history.usecases.GetLatestHistoryItemUseCaseImpl
import dagger.Binds
import dagger.Module

@Module
abstract class HistoryUseCaseModule {

    @Binds
    abstract fun bindGetHistoryUseCase(impl: GetHistoryUseCaseImpl): GetHistoryUseCase

    @Binds
    abstract fun bindGetLatestHistoryItemUseCase(impl: GetLatestHistoryItemUseCaseImpl): GetLatestHistoryItemUseCase
}
