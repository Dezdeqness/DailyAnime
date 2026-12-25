package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.architecture.store.FeatureActor
import com.dezdeqness.feature.home.presentation.HomeComposer
import com.dezdeqness.feature.home.presentation.HomeSectionsProvider
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeSectionsActor @Inject constructor(
    private val sectionsProvider: HomeSectionsProvider,
    private val composer: HomeComposer,
) : FeatureActor<Command.ObserveSections, Event>(Command.ObserveSections::class) {

    override fun execute(command: Command.ObserveSections): Flow<Event> =
        sectionsProvider.observeSections().map { Event.SectionsChanged(composer.composeSlots(it)) }
}
