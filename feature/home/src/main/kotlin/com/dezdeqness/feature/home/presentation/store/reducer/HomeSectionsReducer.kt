package com.dezdeqness.feature.home.presentation.store.reducer

import com.dezdeqness.architecture.store.FeatureReducer
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.LoadStatus
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.SectionsEvent
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import javax.inject.Inject
import money.vivid.elmslie.core.store.dsl.ResultBuilder

class HomeSectionsReducer @Inject constructor() :
    FeatureReducer<SectionsEvent, State, Effect, Any>(SectionsEvent::class) {

    override fun ResultBuilder<State, Effect, Any>.reduce(event: SectionsEvent) {
        when (event) {
            Event.Init -> commands { +Command.ObserveSections }

            is Event.SectionsChanged -> {
                state { copy(slots = event.slots, sectionsLoad = sectionsLoad.copy(status = LoadStatus.Loading)) }
                commands { +Command.RefreshSections(force = false) }
            }

            Event.PullRefreshed -> {
                state { copy(sectionsLoad = sectionsLoad.copy(status = LoadStatus.PullRefreshing)) }
                commands { +Command.RefreshSections(force = true) }
            }

            is Event.SectionsRefreshed -> state { copy(sectionsLoad = sectionsLoad.finish(event.hasContent)) }
        }
    }
}
