package com.dezdeqness.feature.home.presentation

import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import money.vivid.elmslie.core.store.ElmStore
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val store = mockk<ElmStore<Any, State, Effect, Any>>(relaxUnitFun = true)

    private val states = MutableStateFlow(State())
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        every { store.states } returns states
        every { store.effects } returns MutableSharedFlow()

        viewModel = HomeViewModel(store, HomeEventTranslator())
    }

    @After
    fun dispose() {
        Dispatchers.resetMain()
    }

    @Test
    fun `WHEN created SHOULD send Init to the store`() = runTest(dispatcher) {
        verify(exactly = 1) { store.accept(Event.Init) }
    }

    @Test
    fun `WHEN pulled to refresh SHOULD send PullRefreshed to the store`() = runTest(dispatcher) {
        viewModel.onUiEvent(HomeUiEvent.PullRefreshed)

        verify(exactly = 1) { store.accept(Event.PullRefreshed) }
    }

    @Test
    fun `WHEN anime is clicked SHOULD send AnimeClicked to the store`() = runTest(dispatcher) {
        viewModel.onUiEvent(HomeUiEvent.AnimeClicked(1, "Clannad"))

        verify(exactly = 1) { store.accept(Event.AnimeClicked(1, "Clannad")) }
    }

    @Test
    fun `WHEN calendar is clicked SHOULD send CalendarClicked to the store`() = runTest(dispatcher) {
        viewModel.onUiEvent(HomeUiEvent.CalendarClicked)

        verify(exactly = 1) { store.accept(Event.CalendarClicked) }
    }

    @Test
    fun `WHEN history is clicked SHOULD send HistoryClicked to the store`() = runTest(dispatcher) {
        viewModel.onUiEvent(HomeUiEvent.HistoryClicked)

        verify(exactly = 1) { store.accept(Event.HistoryClicked) }
    }

    @Test
    fun `WHEN genre is clicked SHOULD send GenreClicked to the store`() = runTest(dispatcher) {
        viewModel.onUiEvent(HomeUiEvent.GenreClicked("8-Drama", "Drama"))

        verify(exactly = 1) { store.accept(Event.GenreClicked("8-Drama", "Drama")) }
    }

    @Test
    fun `WHEN search is clicked SHOULD send SearchClicked to the store`() = runTest(dispatcher) {
        viewModel.onUiEvent(HomeUiEvent.SearchClicked)

        verify(exactly = 1) { store.accept(Event.SearchClicked) }
    }
}
