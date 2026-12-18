package com.dezdeqness.feature.calendar.di

import androidx.lifecycle.ViewModel
import com.dezdeqness.feature.calendar.presentation.CalendarViewModel
import com.dezdeqness.foundation.di.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
abstract class CalendarModule {
    @Binds
    @IntoMap
    @ViewModelKey(CalendarViewModel::class)
    internal abstract fun bindCalendarViewModel(viewModel: CalendarViewModel): ViewModel
}
