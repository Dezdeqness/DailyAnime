package com.dezdeqness.feature.favourite.presentation.models

import androidx.annotation.StringRes
import com.dezdeqness.contract.favourite.model.FavouriteType
import com.dezdeqness.feature.favourite.R

enum class FavouriteGroup(@StringRes val titleId: Int) {
    ANIME(R.string.favourite_group_anime),
    MANGA(R.string.favourite_group_manga),
    RANOBE(R.string.favourite_group_ranobe),
    CHARACTERS(R.string.favourite_group_characters),
    PEOPLE(R.string.favourite_group_people),
    ;

    companion object {
        fun from(type: FavouriteType): FavouriteGroup = when (type) {
            FavouriteType.ANIME -> ANIME
            FavouriteType.MANGA -> MANGA
            FavouriteType.RANOBE -> RANOBE
            FavouriteType.CHARACTER -> CHARACTERS
            FavouriteType.PERSON,
            FavouriteType.MANGAKA,
            FavouriteType.SEYU,
            FavouriteType.PRODUCER,
            -> PEOPLE
        }
    }
}
