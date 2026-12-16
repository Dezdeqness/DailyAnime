package com.dezdeqness.feature.favourite.presentation

import com.dezdeqness.contract.favourite.model.FavouriteType
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup

interface FavouritesActions {
    fun onBackPressed()
    fun onRetryClicked()
    fun onGroupSelected(group: FavouriteGroup?)
    fun onItemClicked(id: Long, type: FavouriteType)
}
