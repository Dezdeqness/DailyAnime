package com.dezdeqness.di.modules

import androidx.lifecycle.ViewModel
import com.dezdeqness.feature.home.presentation.HomeViewModel
import com.dezdeqness.feature.home.presentation.section.HomeHistoryViewModel
import com.dezdeqness.feature.home.presentation.store.HomeStoreModule
import com.dezdeqness.foundation.di.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module(includes = [HomeStoreModule::class])
abstract class HomeModule {

    @Binds
    @IntoMap
    @ViewModelKey(HomeViewModel::class)
    abstract fun bindHomeViewModel(viewModel: HomeViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(HomeHistoryViewModel::class)
    abstract fun bindHomeHistoryViewModel(viewModel: HomeHistoryViewModel): ViewModel
}
