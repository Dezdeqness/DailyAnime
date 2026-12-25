package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.architecture.store.FeatureActor
import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.feature.home.presentation.HomeComposer
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull

class HomeHeaderActor @Inject constructor(
    private val sessionManager: SessionManager,
    private val composer: HomeComposer,
) : FeatureActor<Command.ObserveHeader, Event>(Command.ObserveHeader::class) {

    override fun execute(command: Command.ObserveHeader): Flow<Event> = sessionManager
        .sessionState
        .mapNotNull(composer::composeHeader)
        .distinctUntilChanged()
        .map(Event::HeaderChanged)
}
