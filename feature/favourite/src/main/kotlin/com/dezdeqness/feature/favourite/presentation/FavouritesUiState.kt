package com.dezdeqness.feature.favourite.presentation

import androidx.compose.runtime.Immutable
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.models.FavouritesGroupUiModel

@Immutable
data class FavouritesUiState(
    val status: Status = Status.Initial,
    val groups: List<FavouritesGroupUiModel> = listOf(),
    val selectedGroup: FavouriteGroup? = null,
) {
    val visibleGroups: List<FavouritesGroupUiModel>
        get() = if (selectedGroup == null) groups else groups.filter { it.group == selectedGroup }
}

enum class Status {
    Initial,
    Loading,
    Empty,
    Error,
    Loaded,
}
