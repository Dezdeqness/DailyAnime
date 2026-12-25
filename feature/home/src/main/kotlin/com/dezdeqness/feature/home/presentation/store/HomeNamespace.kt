package com.dezdeqness.feature.home.presentation.store

import com.dezdeqness.feature.home.presentation.models.HomeSlot
import com.dezdeqness.feature.home.presentation.models.HomeUiSection

interface HomeNamespace {

    data class State(
        val header: HomeUiSection.Header? = null,
        val slots: List<HomeSlot> = emptyList(),
        val sectionsLoad: Load = Load(LoadStatus.Loading),
        val historyLoad: Load = Load(LoadStatus.Unavailable),
    ) {
        private val loads = listOf(sectionsLoad, historyLoad).filter { it.isAvailable }

        val visibleSlots = slots.filter { loadOf(it).isAvailable }
        val isEmpty = loads.none { it.isLoading || it.hasContent }
        val isPullRefreshing = loads.any { it.status == LoadStatus.PullRefreshing }

        fun loadOf(slot: HomeSlot) = when (slot) {
            is HomeSlot.Section -> sectionsLoad
            HomeSlot.History -> historyLoad
        }
    }

    data class Load(val status: LoadStatus, val hasContent: Boolean = false) {
        val isAvailable = status != LoadStatus.Unavailable
        val isLoading = status == LoadStatus.Loading || status == LoadStatus.PullRefreshing

        fun finish(hasContent: Boolean) = if (isAvailable) Load(LoadStatus.Idle, hasContent) else this
    }

    enum class LoadStatus { Unavailable, Idle, Loading, PullRefreshing }

    sealed interface SectionsEvent

    sealed interface HistoryEvent

    sealed interface HeaderEvent

    sealed interface NavigationEvent

    sealed interface Event {
        data object Init : Event, SectionsEvent, HistoryEvent, HeaderEvent

        data class SectionsChanged(val slots: List<HomeSlot>) : Event, SectionsEvent

        data object PullRefreshed : Event, SectionsEvent, HistoryEvent

        data class SectionsRefreshed(val hasContent: Boolean) : Event, SectionsEvent

        data class HistoryAvailabilityChanged(val isAvailable: Boolean) : Event, HistoryEvent

        data class HistoryRefreshed(val hasContent: Boolean) : Event, HistoryEvent

        data class HeaderChanged(val header: HomeUiSection.Header) : Event, HeaderEvent

        data class AnimeClicked(val animeId: Long, val title: String) : Event, NavigationEvent

        data object CalendarClicked : Event, NavigationEvent

        data object HistoryClicked : Event, NavigationEvent

        data class GenreClicked(val id: String, val name: String) : Event, NavigationEvent

        data object SearchClicked : Event, NavigationEvent
    }

    sealed interface Command {
        data object ObserveSections : Command

        data class RefreshSections(val force: Boolean) : Command

        data object ObserveHistoryAvailability : Command

        data class RefreshHistory(val force: Boolean) : Command

        data object ObserveHeader : Command
    }

    sealed interface Effect {
        data class NavigateToAnime(val animeId: Long, val title: String) : Effect

        data object NavigateToCalendar : Effect

        data object NavigateToHistory : Effect

        data class NavigateToGenreSearch(val id: String, val name: String) : Effect

        data object NavigateToSearch : Effect
    }
}
