package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.feature.home.presentation.HomeComposer
import com.dezdeqness.feature.home.presentation.HomeSectionsProvider
import com.dezdeqness.feature.home.presentation.models.HomeSlot
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.test.runTest
import org.junit.Test

class HomeSectionsActorTest {

    private val airing = HomeSection.Airing
    private val sectionsProvider = mockk<HomeSectionsProvider>()

    @Test
    fun `WHEN sections observed SHOULD emit their changes`() = runTest {
        every { sectionsProvider.observeSections() } returns flowOf(listOf(airing))

        val slots = listOf(HomeSlot.Section(airing.key))
        val composer = mockk<HomeComposer> { every { composeSlots(listOf(airing)) } returns slots }

        val event = HomeSectionsActor(sectionsProvider, composer).execute(Command.ObserveSections).single()

        assertEquals(Event.SectionsChanged(slots), event)
    }
}
