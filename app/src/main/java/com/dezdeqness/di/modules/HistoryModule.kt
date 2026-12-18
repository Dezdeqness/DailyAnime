package com.dezdeqness.di.modules

import androidx.lifecycle.ViewModel
import com.dezdeqness.feature.history.di.HistoryModule as FeatureHistoryModule
import com.dezdeqness.feature.history.presentation.HistoryViewModel
import com.dezdeqness.feature.history.presentation.store.HistoryActor
import com.dezdeqness.feature.history.presentation.store.HistoryNamespace.Command
import com.dezdeqness.feature.history.presentation.store.HistoryNamespace.Effect
import com.dezdeqness.feature.history.presentation.store.HistoryNamespace.Event
import com.dezdeqness.feature.history.presentation.store.HistoryNamespace.State
import com.dezdeqness.feature.history.presentation.store.historyReducer
import com.dezdeqness.foundation.di.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoMap
import money.vivid.elmslie.core.store.ElmStore

@Module(includes = [FeatureHistoryModule::class, HistoryUseCaseModule::class])
abstract class HistoryModule {

    companion object {

        @Provides
        fun provideHistoryStore(actor: HistoryActor): ElmStore<Event, State, Effect, Command> = ElmStore(
            initialState = State(),
            reducer = historyReducer,
            actor = actor,
        )
    }

    @Binds
    @IntoMap
    @ViewModelKey(HistoryViewModel::class)
    abstract fun bindHistoryViewModel(viewModel: HistoryViewModel): ViewModel
}
