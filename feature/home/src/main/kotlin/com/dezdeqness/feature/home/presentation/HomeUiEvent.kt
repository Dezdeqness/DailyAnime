package com.dezdeqness.feature.home.presentation

sealed interface HomeUiEvent {
    data object PullRefreshed : HomeUiEvent
    data class AnimeClicked(val animeId: Long, val title: String) : HomeUiEvent
    data object CalendarClicked : HomeUiEvent
    data object HistoryClicked : HomeUiEvent
    data class GenreClicked(val id: String, val name: String) : HomeUiEvent
    data object SearchClicked : HomeUiEvent
}
