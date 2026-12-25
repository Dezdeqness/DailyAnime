package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.architecture.store.FeatureActor
import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.contract.auth.model.SessionState
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.SourceHistory
import com.dezdeqness.contract.source.hasFeature
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.map

class HomeHistoryAvailabilityActor @Inject constructor(
    private val sourceConfig: SourceConfig,
    private val sessionManager: SessionManager,
) : FeatureActor<Command.ObserveHistoryAvailability, Event>(Command.ObserveHistoryAvailability::class) {

    override fun execute(command: Command.ObserveHistoryAvailability): Flow<Event> =
        if (sourceConfig.hasFeature<SourceHistory>()) {
            sessionManager
                .sessionState
                .filterNot { it is SessionState.Loading }
                .map { it is SessionState.Authenticated }
                .distinctUntilChanged()
                .map(Event::HistoryAvailabilityChanged)
        } else {
            emptyFlow()
        }
}
