package com.dezdeqness.feature.home.presentation.store.reducer

import app.cash.turbine.test
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import com.dezdeqness.foundation.test.PluginStore
import com.dezdeqness.foundation.test.StoreTest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeNavigationReducerTest : StoreTest() {

    @Test
    fun `WHEN anime is clicked SHOULD open anime details`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeNavigationReducer())

        store.effects.test {
            store.accept(Event.AnimeClicked(1, "Clannad"))

            assertEquals(Effect.NavigateToAnime(1, "Clannad"), awaitItem())
        }
    }

    @Test
    fun `WHEN calendar is clicked SHOULD open calendar`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeNavigationReducer())

        store.effects.test {
            store.accept(Event.CalendarClicked)

            assertEquals(Effect.NavigateToCalendar, awaitItem())
        }
    }

    @Test
    fun `WHEN history is clicked SHOULD open history`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeNavigationReducer())

        store.effects.test {
            store.accept(Event.HistoryClicked)

            assertEquals(Effect.NavigateToHistory, awaitItem())
        }
    }

    @Test
    fun `WHEN genre is clicked SHOULD open genre search`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeNavigationReducer())

        store.effects.test {
            store.accept(Event.GenreClicked("8-Drama", "Drama"))

            assertEquals(Effect.NavigateToGenreSearch("8-Drama", "Drama"), awaitItem())
        }
    }

    @Test
    fun `WHEN search is clicked SHOULD open search`() = runTest(dispatcher) {
        val store = PluginStore(State(), HomeNavigationReducer())

        store.effects.test {
            store.accept(Event.SearchClicked)

            assertEquals(Effect.NavigateToSearch, awaitItem())
        }
    }
}
