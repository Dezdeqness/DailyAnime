package com.dezdeqness.feature.home.presentation

import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Event
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import com.dezdeqness.feature.home.presentation.store.HomeStore
import com.dezdeqness.foundation.BaseStoreViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import money.vivid.elmslie.core.store.ElmStore

class HomeViewModel @Inject constructor(
    @HomeStore store: ElmStore<Any, State, Effect, Any>,
    private val translator: HomeEventTranslator,
) : BaseStoreViewModel<Any, State, Effect, Any>(
    store = store,
    initialState = State(),
    sharingStarted = SharingStarted.Eagerly,
    initialEvent = Event.Init,
) {

    fun onUiEvent(uiEvent: HomeUiEvent) {
        accept(translator.translate(uiEvent))
    }
}
