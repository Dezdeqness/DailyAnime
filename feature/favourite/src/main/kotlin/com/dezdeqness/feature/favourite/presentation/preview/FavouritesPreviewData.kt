package com.dezdeqness.feature.favourite.presentation.preview

import com.dezdeqness.contract.favourite.model.FavouriteType
import com.dezdeqness.feature.favourite.presentation.FavouritesActions
import com.dezdeqness.feature.favourite.presentation.FavouritesUiState
import com.dezdeqness.feature.favourite.presentation.Status
import com.dezdeqness.feature.favourite.presentation.models.FavouritesUiModel

object FavouritesPreviewData {

    val errorState = FavouritesUiState(status = Status.Error)

    val loadedState = FavouritesUiState(
        status = Status.Loaded,
        items = listOf(
            FavouritesUiModel(id = 1L, title = "Стальной алхимик", imageUrl = "", type = FavouriteType.ANIME),
            FavouritesUiModel(id = 2L, title = "Леви Аккерман", imageUrl = "", type = FavouriteType.CHARACTER),
            FavouritesUiModel(id = 3L, title = "Хаяо Миядзаки", imageUrl = "", type = FavouriteType.PERSON),
        ),
    )

    val emptyActions = object : FavouritesActions {
        override fun onBackPressed() = Unit
        override fun onRetryClicked() = Unit
        override fun onItemClicked(id: Long, type: FavouriteType) = Unit
    }
}
