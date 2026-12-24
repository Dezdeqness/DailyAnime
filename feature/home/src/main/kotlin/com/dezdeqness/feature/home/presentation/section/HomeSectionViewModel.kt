package com.dezdeqness.feature.home.presentation.section

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dezdeqness.contract.home.repository.HomeRepository
import com.dezdeqness.feature.home.presentation.HomeComposer
import com.dezdeqness.feature.home.presentation.HomeSectionsProvider
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import javax.inject.Inject
import javax.inject.Named
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@OptIn(ExperimentalCoroutinesApi::class)
class HomeSectionViewModel @Inject constructor(
    @Named("sectionId") sectionId: String,
    sectionsProvider: HomeSectionsProvider,
    homeRepository: HomeRepository,
    composer: HomeComposer,
) : ViewModel() {

    val state: StateFlow<HomeUiSection?> = sectionsProvider
        .observeSection(sectionId)
        .flatMapLatest { section -> homeRepository.observeSection(section).map { composer.compose(section, it) } }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)
}
