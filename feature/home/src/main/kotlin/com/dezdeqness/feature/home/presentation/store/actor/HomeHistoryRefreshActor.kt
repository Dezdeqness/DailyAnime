package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.architecture.store.FeatureActor
import com.dezdeqness.architecture.util.Switcher
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class HomeHistoryRefreshActor @Inject constructor(
    private val latestHistoryRepository: LatestHistoryRepository,
) : FeatureActor<Command.RefreshHistory, Event>(Command.RefreshHistory::class) {

    private val switcher = Switcher()

    override fun execute(command: Command.RefreshHistory): Flow<Event> = switcher.switch {
        flow {
            latestHistoryRepository.refresh(command.force)
            val history = latestHistoryRepository.getLatestHistoryLocal()
            emit(Event.HistoryRefreshed(hasContent = !history.isNullOrEmpty()))
        }
    }
}
