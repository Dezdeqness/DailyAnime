package com.dezdeqness.feature.achievements.di

import androidx.lifecycle.ViewModel
import com.dezdeqness.feature.achievements.presentation.AchievementsViewModel
import com.dezdeqness.foundation.di.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
abstract class AchievementsModule {
    @Binds
    @IntoMap
    @ViewModelKey(AchievementsViewModel::class)
    internal abstract fun bindAchievementsViewModel(viewModel: AchievementsViewModel): ViewModel
}
