package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.architecture.store.FeatureActor
import com.dezdeqness.architecture.util.Switcher
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.feature.home.presentation.HomeSectionsProvider
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class HomeSectionsRefreshActor @Inject constructor(
    private val sectionsProvider: HomeSectionsProvider,
    private val homeRepository: HomeRepository,
) : FeatureActor<Command.RefreshSections, Event>(Command.RefreshSections::class) {

    private val switcher = Switcher()

    override fun execute(command: Command.RefreshSections): Flow<Event> = switcher.switch {
        flow {
            val sections = sectionsProvider.getSections()
            homeRepository.refresh(sections, command.force)
            val hasContent = sections.any { !homeRepository.getSectionLocal(it).isNullOrEmpty() }
            emit(Event.SectionsRefreshed(hasContent))
        }
    }
}
