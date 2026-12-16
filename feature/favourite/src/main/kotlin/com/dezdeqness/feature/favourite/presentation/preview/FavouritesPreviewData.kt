package com.dezdeqness.feature.favourite.presentation.preview

import com.dezdeqness.contract.favourite.model.FavouriteType
import com.dezdeqness.feature.favourite.presentation.FavouritesActions
import com.dezdeqness.feature.favourite.presentation.FavouritesUiState
import com.dezdeqness.feature.favourite.presentation.Status
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.models.FavouritesGroupUiModel
import com.dezdeqness.feature.favourite.presentation.models.FavouritesUiModel

object FavouritesPreviewData {

    val errorState = FavouritesUiState(status = Status.Error)

    val loadedState = FavouritesUiState(
        status = Status.Loaded,
        groups = listOf(
            group(FavouriteGroup.ANIME, FavouriteType.ANIME, "Стальной алхимик", "Ван-Пис", "Врата Штейна", "Монстр"),
            group(FavouriteGroup.CHARACTERS, FavouriteType.CHARACTER, "Леви Аккерман", "Курису Макисэ"),
            group(FavouriteGroup.PEOPLE, FavouriteType.PERSON, "Хаяо Миядзаки"),
        ),
    )

    val emptyActions = object : FavouritesActions {
        override fun onBackPressed() = Unit
        override fun onRetryClicked() = Unit
        override fun onGroupSelected(group: FavouriteGroup?) = Unit
        override fun onItemClicked(id: Long, type: FavouriteType) = Unit
    }

    private fun group(group: FavouriteGroup, type: FavouriteType, vararg titles: String) = FavouritesGroupUiModel(
        group = group,
        items = titles.mapIndexed { index, title ->
            FavouritesUiModel(id = index.toLong(), title = title, imageUrl = "", type = type)
        },
    )
}
