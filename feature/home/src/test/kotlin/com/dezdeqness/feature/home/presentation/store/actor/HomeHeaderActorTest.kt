package com.dezdeqness.feature.home.presentation.store.actor

import app.cash.turbine.test
import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.contract.auth.model.SessionState
import com.dezdeqness.feature.home.presentation.HomeComposer
import com.dezdeqness.feature.home.presentation.models.AuthorizedState
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Test

class HomeHeaderActorTest {

    @Test
    fun `WHEN session changes SHOULD emit header changes`() = runTest {
        val session = MutableStateFlow<SessionState>(SessionState.Loading)
        val sessionManager = mockk<SessionManager> { every { sessionState } returns session }
        val header = HomeUiSection.Header(AuthorizedState(isAuthorized = true, userName = "user"))
        val composer = mockk<HomeComposer> {
            every { composeHeader(any()) } returns header
            every { composeHeader(SessionState.Loading) } returns null
        }

        HomeHeaderActor(sessionManager, composer).execute(Command.ObserveHeader).test {
            expectNoEvents()

            session.value = SessionState.Authenticated(userId = 1, nickname = "user", avatar = "avatar")

            assertEquals(Event.HeaderChanged(header), awaitItem())
        }
    }
}
