package com.dezdeqness.feature.home.presentation.store.reducer

import app.cash.turbine.test
import com.dezdeqness.feature.home.presentation.models.AuthorizedState
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import com.dezdeqness.foundation.test.PluginStore
import com.dezdeqness.foundation.test.StoreTest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeHeaderReducerTest : StoreTest() {

    @Test
    fun `WHEN Init SHOULD observe header`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeHeaderReducer())

        store.commands.test {
            store.accept(Event.Init)

            assertEquals(Command.ObserveHeader, awaitItem())
        }
    }

    @Test
    fun `WHEN header changed SHOULD store it`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeHeaderReducer())
        val header = HomeUiSection.Header(AuthorizedState(isAuthorized = true, userName = "user"))

        store.accept(Event.HeaderChanged(header))
        advanceUntilIdle()

        assertEquals(header, store.state.header)
    }
}
