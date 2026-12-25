package com.dezdeqness.feature.home.presentation.store.actor

import app.cash.turbine.test
import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.contract.auth.model.SessionState
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.SourceFeature
import com.dezdeqness.contract.source.SourceHistory
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Test

class HomeHistoryAvailabilityActorTest {

    private val authenticated = SessionState.Authenticated(userId = 1, nickname = "user", avatar = "avatar")

    @Test
    fun `WHEN user logs in SHOULD make history available`() = runTest {
        val session = MutableStateFlow<SessionState>(SessionState.Loading)

        availabilityActor(session, setOf(History)).execute(Command.ObserveHistoryAvailability).test {
            expectNoEvents()

            session.value = SessionState.Unauthenticated
            assertEquals(Event.HistoryAvailabilityChanged(isAvailable = false), awaitItem())

            session.value = authenticated
            assertEquals(Event.HistoryAvailabilityChanged(isAvailable = true), awaitItem())
        }
    }

    @Test
    fun `WHEN source has no history SHOULD emit nothing`() = runTest {
        val session = MutableStateFlow<SessionState>(authenticated)

        availabilityActor(session, emptySet()).execute(Command.ObserveHistoryAvailability).test {
            awaitComplete()
        }
    }

    private fun availabilityActor(session: MutableStateFlow<SessionState>, features: Set<SourceFeature>) =
        HomeHistoryAvailabilityActor(
            sourceConfig = mockk<SourceConfig> { every { this@mockk.features } returns features },
            sessionManager = mockk<SessionManager> { every { sessionState } returns session },
        )

    private object History : SourceHistory
}
