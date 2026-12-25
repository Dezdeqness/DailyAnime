package com.dezdeqness.feature.home.presentation.store.reducer

import com.dezdeqness.architecture.store.FeatureReducer
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.HeaderEvent
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import javax.inject.Inject
import money.vivid.elmslie.core.store.dsl.ResultBuilder

class HomeHeaderReducer @Inject constructor() : FeatureReducer<HeaderEvent, State, Effect, Any>(HeaderEvent::class) {

    override fun ResultBuilder<State, Effect, Any>.reduce(event: HeaderEvent) {
        when (event) {
            Event.Init -> commands { +Command.ObserveHeader }
            is Event.HeaderChanged -> state { copy(header = event.header) }
        }
    }
}
