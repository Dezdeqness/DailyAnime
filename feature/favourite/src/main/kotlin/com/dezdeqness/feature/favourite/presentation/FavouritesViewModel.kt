package com.dezdeqness.feature.favourite.presentation

import androidx.lifecycle.viewModelScope
import com.dezdeqness.contract.favourite.model.FavouriteEntity
import com.dezdeqness.contract.favourite.model.FavouritesCacheState
import com.dezdeqness.contract.favourite.repository.FavouriteRepository
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.models.FavouritesGroupUiModel
import com.dezdeqness.foundation.BaseViewModel
import com.dezdeqness.foundation.Logger
import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import javax.inject.Inject
import javax.inject.Named
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class FavouritesViewModel @Inject constructor(
    @Named("userId") private val userId: Long,
    coroutineDispatcherProvider: CoroutineDispatcherProvider,
    logger: Logger,
    private val favouriteRepository: FavouriteRepository,
    private val favouriteMapper: FavouriteMapper,
) : BaseViewModel(coroutineDispatcherProvider, logger) {

    override val viewModelTag = "FavouritesViewModel"

    private val selectedGroup = MutableStateFlow<FavouriteGroup?>(null)

    val favouritesState: StateFlow<FavouritesUiState> =
        favouriteRepository.favourites
            .onStart { fetchFavourites() }
            .combine(selectedGroup, ::toUiState)
            .catch { throwable ->
                logInfo("Error in favourites flow", throwable)
                emit(FavouritesUiState(status = Status.Error))
            }
            .flowOn(coroutineDispatcherProvider.io())
            .distinctUntilChanged()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Lazily,
                initialValue = FavouritesUiState(status = Status.Initial),
            )

    fun onGroupSelected(group: FavouriteGroup?) {
        selectedGroup.value = group
    }

    fun onRetryClicked() {
        fetchFavourites()
    }

    private fun fetchFavourites() {
        launchOnIo {
            favouriteRepository.fetchFavourites(userId)
                .onFailure { logInfo("Error fetching favourites", it) }
        }
    }

    private fun toUiState(
        cache: FavouritesCacheState,
        selectedGroup: FavouriteGroup?,
    ): FavouritesUiState = when (cache) {
        FavouritesCacheState.Empty -> FavouritesUiState(status = Status.Initial)
        FavouritesCacheState.Loading -> FavouritesUiState(status = Status.Loading)
        is FavouritesCacheState.Error -> FavouritesUiState(status = Status.Error)
        is FavouritesCacheState.Loaded -> {
            val groups = toGroups(cache.items)
            FavouritesUiState(
                status = if (groups.isEmpty()) Status.Empty else Status.Loaded,
                groups = groups,
                selectedGroup = selectedGroup.takeIf { selected -> groups.any { it.group == selected } },
            )
        }
    }

    private fun toGroups(items: List<FavouriteEntity>): List<FavouritesGroupUiModel> {
        val itemsByGroup = items.groupBy { FavouriteGroup.from(it.type) }

        return FavouriteGroup.entries.mapNotNull { group ->
            itemsByGroup[group]?.let { groupItems ->
                FavouritesGroupUiModel(
                    group = group,
                    items = groupItems.distinctBy { it.id }.map(favouriteMapper::map),
                )
            }
        }
    }
}
