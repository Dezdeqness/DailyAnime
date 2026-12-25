package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.feature.home.presentation.HomeSectionsProvider
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeSectionsRefreshActorTest {

    private val airing = HomeSection.Airing
    private val top = HomeSection.Top
    private val homeRepository = mockk<HomeRepository>()
    private val sectionsProvider = mockk<HomeSectionsProvider>()

    @Test
    fun `WHEN refresh ends without items SHOULD tell there is no content`() = runTest {
        coEvery { sectionsProvider.getSections() } returns listOf(airing, top)
        coEvery { homeRepository.getSectionLocal(airing) } returns null
        coEvery { homeRepository.getSectionLocal(top) } returns emptyList()
        coEvery { homeRepository.refresh(listOf(airing, top), true) } returns Result.success(Unit)
        val actor = HomeSectionsRefreshActor(sectionsProvider, homeRepository)

        val event = actor.execute(Command.RefreshSections(force = true)).single()

        assertEquals(Event.SectionsRefreshed(hasContent = false), event)
        coVerify { homeRepository.refresh(listOf(airing, top), true) }
    }

    @Test
    fun `WHEN refresh fails with saved items SHOULD tell there is content`() = runTest {
        coEvery { sectionsProvider.getSections() } returns listOf(airing, top)
        coEvery { homeRepository.getSectionLocal(airing) } returns null
        coEvery { homeRepository.getSectionLocal(top) } returns listOf(HomeItemEntity(1, "Frieren", "1.jpg"))
        coEvery { homeRepository.refresh(any(), any()) } returns Result.failure(IllegalStateException())
        val actor = HomeSectionsRefreshActor(sectionsProvider, homeRepository)

        val event = actor.execute(Command.RefreshSections(force = true)).single()

        assertEquals(Event.SectionsRefreshed(hasContent = true), event)
    }

    @Test
    fun `WHEN new refresh starts SHOULD cancel the previous one before it`() = runTest {
        val log = mutableListOf<String>()
        coEvery { sectionsProvider.getSections() } returns listOf(airing)
        coEvery { homeRepository.getSectionLocal(airing) } returns null
        coEvery { homeRepository.refresh(any(), false) } coAnswers {
            try {
                awaitCancellation()
            } finally {
                log += "cancelled"
            }
        }
        coEvery { homeRepository.refresh(any(), true) } coAnswers {
            log += "started"
            Result.success(Unit)
        }
        val actor = HomeSectionsRefreshActor(sectionsProvider, homeRepository)

        val previous = async { actor.execute(Command.RefreshSections(force = false)).toList() }
        runCurrent()
        val next = actor.execute(Command.RefreshSections(force = true)).toList()

        assertEquals(emptyList<Event>(), previous.await())
        assertEquals(listOf(Event.SectionsRefreshed(hasContent = false)), next)
        assertEquals(listOf("cancelled", "started"), log)
    }
}
