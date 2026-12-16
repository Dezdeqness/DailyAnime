package com.dezdeqness.feature.favourite.presentation.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import com.dezdeqness.feature.favourite.presentation.FavouritesUiState
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.models.FavouritesUiModel

@Composable
fun FavouritesContent(
    state: FavouritesUiState,
    onGroupSelected: (FavouriteGroup?) -> Unit,
    onItemClicked: (FavouritesUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        if (state.groups.size > 1) {
            FavouriteGroupChips(
                groups = state.groups,
                selectedGroup = state.selectedGroup,
                onGroupSelected = onGroupSelected,
            )
        }

        key(state.selectedGroup) {
            FavouritesGrid(
                groups = state.visibleGroups,
                isHeaderVisible = state.selectedGroup == null,
                onItemClicked = onItemClicked,
            )
        }
    }
}
