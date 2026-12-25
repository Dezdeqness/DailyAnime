package com.dezdeqness.feature.home.presentation.store.reducer

import app.cash.turbine.test
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Command
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Load
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.LoadStatus
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import com.dezdeqness.foundation.test.PluginStore
import com.dezdeqness.foundation.test.StoreTest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeHistoryReducerTest : StoreTest() {

    @Test
    fun `WHEN Init SHOULD observe history availability`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeHistoryReducer())

        store.commands.test {
            store.accept(Event.Init)

            assertEquals(Command.ObserveHistoryAvailability, awaitItem())
        }
    }

    @Test
    fun `WHEN history becomes available SHOULD load it`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeHistoryReducer())

        store.commands.test {
            store.accept(Event.HistoryAvailabilityChanged(isAvailable = true))
            assertEquals(Command.RefreshHistory(force = false), awaitItem())
            assertEquals(State(historyLoad = Load(LoadStatus.Loading)), store.state)
        }
    }

    @Test
    fun `WHEN pulled to refresh SHOULD refresh only available history`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeHistoryReducer())
        store.commands.test {
            store.accept(Event.PullRefreshed)
            advanceUntilIdle()
            expectNoEvents()
        }

        val availableStore = PluginStore(State(historyLoad = Load(LoadStatus.Idle)), HomeHistoryReducer())
        availableStore.commands.test {
            availableStore.accept(Event.PullRefreshed)
            assertEquals(Command.RefreshHistory(force = true), awaitItem())
            assertEquals(LoadStatus.PullRefreshing, availableStore.state.historyLoad.status)
        }
    }

    @Test
    fun `WHEN history is refreshed SHOULD stop loading and store content presence`() = runTest(dispatcher) {
        val store = PluginStore(State(historyLoad = Load(LoadStatus.PullRefreshing)), HomeHistoryReducer())

        store.accept(Event.HistoryRefreshed(hasContent = true))
        advanceUntilIdle()

        assertEquals(Load(LoadStatus.Idle, hasContent = true), store.state.historyLoad)
    }

    @Test
    fun `WHEN history is gone while refreshing SHOULD stay unavailable`() = runTest(dispatcher) {
        val store = PluginStore(State(historyLoad = Load(LoadStatus.PullRefreshing)), HomeHistoryReducer())

        store.accept(Event.HistoryAvailabilityChanged(isAvailable = false))
        store.accept(Event.HistoryRefreshed(hasContent = true))
        advanceUntilIdle()

        assertEquals(LoadStatus.Unavailable, store.state.historyLoad.status)
    }
}
