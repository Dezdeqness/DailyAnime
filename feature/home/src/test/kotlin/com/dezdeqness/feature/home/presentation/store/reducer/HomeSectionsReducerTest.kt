package com.dezdeqness.feature.home.presentation.store.reducer

import app.cash.turbine.test
import com.dezdeqness.feature.home.presentation.models.HomeSlot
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
class HomeSectionsReducerTest : StoreTest() {

    private val slots = listOf(HomeSlot.Section("airing"))

    @Test
    fun `WHEN Init SHOULD observe sections`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeSectionsReducer())

        store.commands.test {
            store.accept(Event.Init)

            assertEquals(Command.ObserveSections, awaitItem())
        }
    }

    @Test
    fun `WHEN sections changed SHOULD store them and refresh without force`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeSectionsReducer())

        store.commands.test {
            store.accept(Event.SectionsChanged(slots))

            assertEquals(Command.RefreshSections(force = false), awaitItem())
            assertEquals(State(slots = slots, sectionsLoad = Load(LoadStatus.Loading)), store.state)
        }
    }

    @Test
    fun `WHEN pulled to refresh SHOULD force refresh`() = runTest(dispatcher) {
        val store = PluginStore(State(slots = slots, sectionsLoad = Load(LoadStatus.Idle)), HomeSectionsReducer())

        store.commands.test {
            store.accept(Event.PullRefreshed)

            assertEquals(Command.RefreshSections(force = true), awaitItem())
            assertEquals(LoadStatus.PullRefreshing, store.state.sectionsLoad.status)
        }
    }

    @Test
    fun `WHEN refresh finished SHOULD stop loading and store content presence`() = runTest(dispatcher) {
        val sectionsLoad = Load(LoadStatus.PullRefreshing)
        val store = PluginStore(State(sectionsLoad = sectionsLoad), HomeSectionsReducer())

        store.accept(Event.SectionsRefreshed(hasContent = true))
        advanceUntilIdle()

        assertEquals(Load(LoadStatus.Idle, hasContent = true), store.state.sectionsLoad)
    }
}
