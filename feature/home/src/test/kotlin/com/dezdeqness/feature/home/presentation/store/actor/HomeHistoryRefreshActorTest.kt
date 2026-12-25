package com.dezdeqness.feature.home.presentation.store.actor

import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeHistoryRefreshActorTest {

    private val repository = mockk<LatestHistoryRepository>()

    @Test
    fun `WHEN refresh fails with saved history SHOULD tell there is content`() = runTest {
        coEvery { repository.refresh(true) } returns Result.failure(IllegalStateException())
        coEvery { repository.getLatestHistoryLocal() } returns listOf(mockk())

        val events = HomeHistoryRefreshActor(repository).execute(Command.RefreshHistory(force = true)).toList()

        assertEquals(listOf(Event.HistoryRefreshed(hasContent = true)), events)
    }

    @Test
    fun `WHEN refresh ends without history SHOULD tell there is no content`() = runTest {
        coEvery { repository.refresh(true) } returns Result.success(Unit)
        coEvery { repository.getLatestHistoryLocal() } returns emptyList()

        val events = HomeHistoryRefreshActor(repository).execute(Command.RefreshHistory(force = true)).toList()

        assertEquals(listOf(Event.HistoryRefreshed(hasContent = false)), events)
    }

    @Test
    fun `WHEN new refresh starts SHOULD cancel the previous one`() = runTest {
        coEvery { repository.refresh(false) } coAnswers { awaitCancellation() }
        coEvery { repository.refresh(true) } returns Result.success(Unit)
        coEvery { repository.getLatestHistoryLocal() } returns emptyList()
        val actor = HomeHistoryRefreshActor(repository)

        val previous = async { actor.execute(Command.RefreshHistory(force = false)).toList() }
        runCurrent()
        val next = actor.execute(Command.RefreshHistory(force = true)).toList()

        assertEquals(emptyList<Event>(), previous.await())
        assertEquals(listOf(Event.HistoryRefreshed(hasContent = false)), next)
    }
}
