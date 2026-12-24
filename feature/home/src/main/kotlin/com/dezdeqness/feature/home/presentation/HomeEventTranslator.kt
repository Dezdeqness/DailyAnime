package com.dezdeqness.feature.home.presentation

import com.dezdeqness.feature.details.common.presentation.DetailsEventTranslator
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import javax.inject.Inject

class HomeEventTranslator @Inject constructor() : DetailsEventTranslator<HomeUiEvent, Event> {

    override fun translate(uiEvent: HomeUiEvent): Event = when (uiEvent) {
        HomeUiEvent.PullRefreshed -> Event.PullRefreshed
        is HomeUiEvent.AnimeClicked -> Event.AnimeClicked(animeId = uiEvent.animeId, title = uiEvent.title)
        HomeUiEvent.CalendarClicked -> Event.CalendarClicked
        HomeUiEvent.HistoryClicked -> Event.HistoryClicked
        is HomeUiEvent.GenreClicked -> Event.GenreClicked(id = uiEvent.id, name = uiEvent.name)
        HomeUiEvent.SearchClicked -> Event.SearchClicked
    }
}
