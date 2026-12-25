package com.dezdeqness.feature.home.presentation.store.reducer

import com.dezdeqness.architecture.store.FeatureReducer
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.NavigationEvent
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import javax.inject.Inject
import money.vivid.elmslie.core.store.dsl.ResultBuilder

class HomeNavigationReducer @Inject constructor() :
    FeatureReducer<NavigationEvent, State, Effect, Any>(NavigationEvent::class) {

    override fun ResultBuilder<State, Effect, Any>.reduce(event: NavigationEvent) {
        effects {
            when (event) {
                is Event.AnimeClicked -> +Effect.NavigateToAnime(event.animeId, event.title)
                Event.CalendarClicked -> +Effect.NavigateToCalendar
                Event.HistoryClicked -> +Effect.NavigateToHistory
                is Event.GenreClicked -> +Effect.NavigateToGenreSearch(event.id, event.name)
                Event.SearchClicked -> +Effect.NavigateToSearch
            }
        }
    }
}
