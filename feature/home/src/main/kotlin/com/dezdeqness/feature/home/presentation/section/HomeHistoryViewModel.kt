package com.dezdeqness.feature.home.presentation.section

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.feature.home.presentation.HomeComposer
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class HomeHistoryViewModel @Inject constructor(
    latestHistoryRepository: LatestHistoryRepository,
    composer: HomeComposer,
) : ViewModel() {

    val state: StateFlow<HomeUiSection?> = latestHistoryRepository
        .observeLatestHistory()
        .map(composer::composeHistory)
        .stateIn(viewModelScope, SharingStarted.Eagerly, composer.composeHistory(history = null))
}
