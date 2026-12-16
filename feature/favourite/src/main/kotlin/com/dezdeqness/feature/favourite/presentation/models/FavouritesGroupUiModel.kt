package com.dezdeqness.feature.favourite.presentation.models

data class FavouritesGroupUiModel(
    val group: FavouriteGroup,
    val items: List<FavouritesUiModel>,
)
