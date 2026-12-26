package com.dezdeqness.di.modules

import androidx.lifecycle.ViewModel
import com.dezdeqness.feature.home.presentation.section.HomeSectionViewModel
import com.dezdeqness.foundation.di.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
abstract class HomeSectionModule {

    @Binds
    @IntoMap
    @ViewModelKey(HomeSectionViewModel::class)
    abstract fun bindHomeSectionViewModel(viewModel: HomeSectionViewModel): ViewModel
}
