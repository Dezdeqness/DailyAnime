package com.dezdeqness.feature.home.presentation.store.reducer

import com.dezdeqness.architecture.store.FeatureReducer
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.HistoryEvent
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.LoadStatus
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import javax.inject.Inject
import money.vivid.elmslie.core.store.dsl.ResultBuilder

class HomeHistoryReducer @Inject constructor() :
    FeatureReducer<HistoryEvent, State, Effect, Any>(HistoryEvent::class) {

    override fun ResultBuilder<State, Effect, Any>.reduce(event: HistoryEvent) {
        when (event) {
            Event.Init -> commands { +Command.ObserveHistoryAvailability }

            is Event.HistoryAvailabilityChanged -> if (event.isAvailable) {
                state { copy(historyLoad = historyLoad.copy(status = LoadStatus.Loading)) }
                commands { +Command.RefreshHistory(force = false) }
            } else {
                state { copy(historyLoad = historyLoad.copy(status = LoadStatus.Unavailable)) }
            }

            Event.PullRefreshed -> if (state.historyLoad.isAvailable) {
                state { copy(historyLoad = historyLoad.copy(status = LoadStatus.PullRefreshing)) }
                commands { +Command.RefreshHistory(force = true) }
            }

            is Event.HistoryRefreshed -> state { copy(historyLoad = historyLoad.finish(event.hasContent)) }
        }
    }
}
