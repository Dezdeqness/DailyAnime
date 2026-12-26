package com.dezdeqness.presentation.features.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dezdeqness.di.source.HomeSourceComponent
import com.dezdeqness.di.subcomponents.HomeComponent
import com.dezdeqness.feature.home.presentation.HomePage
import com.dezdeqness.feature.home.presentation.HomeViewModel
import com.dezdeqness.feature.home.presentation.models.HomeSlot
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import com.dezdeqness.feature.home.presentation.section.HomeHistoryViewModel
import com.dezdeqness.feature.home.presentation.section.HomeSectionViewModel
import com.dezdeqness.feature.home.presentation.store.HomeNamespace
import com.dezdeqness.foundation.utils.collectEvents
import com.dezdeqness.presentation.AnimeDetails
import com.dezdeqness.presentation.BottomBarNav
import com.dezdeqness.presentation.GenreSearch
import com.dezdeqness.presentation.History
import com.dezdeqness.presentation.routing.navigateToTab
import com.dezdeqness.requireSourceComponent

@Composable
fun HomePageStandalone(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    rootController: NavHostController,
    sourceComponent: HomeSourceComponent = LocalContext.current.requireSourceComponent(),
) {
    val homeComponent = remember(sourceComponent) {
        sourceComponent
            .homeComponent()
            .create()
    }

    val viewModel = viewModel<HomeViewModel>(factory = homeComponent.viewModelFactory())
    val analyticsManager = homeComponent.analyticsManager()

    HomePage(
        modifier = modifier,
        stateFlow = viewModel.state,
        sectionOf = { slot -> homeSection(slot, homeComponent) },
        onUiEvent = viewModel::onUiEvent,
    )

    viewModel.effects.collectEvents { effect ->
        when (effect) {
            is HomeNamespace.Effect.NavigateToAnime -> {
                analyticsManager.detailsTracked(id = effect.animeId.toString(), title = effect.title)
                rootController.navigate(AnimeDetails(effect.animeId))
            }

            HomeNamespace.Effect.NavigateToCalendar -> navController.navigateToTab(BottomBarNav.Calendar)
            HomeNamespace.Effect.NavigateToHistory -> rootController.navigate(History)
            is HomeNamespace.Effect.NavigateToGenreSearch ->
                rootController.navigate(GenreSearch(id = effect.id, name = effect.name))

            HomeNamespace.Effect.NavigateToSearch -> navController.navigateToTab(BottomBarNav.Search)
        }
    }
}

@Composable
private fun homeSection(slot: HomeSlot, homeComponent: HomeComponent): HomeUiSection? {
    val state = when (slot) {
        HomeSlot.History -> viewModel<HomeHistoryViewModel>(factory = homeComponent.viewModelFactory()).state
        is HomeSlot.Section -> {
            val sectionComponent = remember(homeComponent, slot.id) {
                homeComponent.homeSectionComponent().create(slot.id)
            }
            viewModel<HomeSectionViewModel>(key = slot.id, factory = sectionComponent.viewModelFactory()).state
        }
    }
    return state.collectAsStateWithLifecycle().value
}
