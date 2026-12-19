package com.dezdeqness.di.source.accountless

import com.dezdeqness.contract.favourite.model.FavouriteKind
import com.dezdeqness.contract.favourite.model.FavouriteLinkedType
import com.dezdeqness.contract.favourite.model.FavouritesCacheState
import com.dezdeqness.contract.favourite.repository.FavouriteRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AccountlessFavouriteRepository @Inject constructor() : FavouriteRepository {

    override val favourites: StateFlow<FavouritesCacheState> =
        MutableStateFlow<FavouritesCacheState>(FavouritesCacheState.Empty).asStateFlow()

    override suspend fun fetchFavourites(userId: Long, force: Boolean): Result<Unit> = noAccount()

    override suspend fun toggleFavourite(
        userId: Long,
        targetId: Long,
        type: FavouriteLinkedType,
        kind: FavouriteKind?,
    ): Result<Unit> = noAccount()

    override fun clearCache() = Unit
}
