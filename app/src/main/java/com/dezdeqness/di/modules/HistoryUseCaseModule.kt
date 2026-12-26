package com.dezdeqness.di.modules

import com.dezdeqness.contract.history.usecases.GetHistoryUseCase
import com.dezdeqness.domain.history.usecases.GetHistoryUseCaseImpl
import dagger.Binds
import dagger.Module

@Module
abstract class HistoryUseCaseModule {

    @Binds
    abstract fun bindGetHistoryUseCase(impl: GetHistoryUseCaseImpl): GetHistoryUseCase
}
