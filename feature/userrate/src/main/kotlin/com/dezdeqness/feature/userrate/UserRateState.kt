package com.dezdeqness.feature.userrate

import com.dezdeqness.contract.anime.model.UserRateStatusEntity

data class UserRateState(
    val rateId: Long = -1,
    val title: String = "",
    val selectedStatus: String = UserRateStatusEntity.NONE.status,
    val score: Long = 0,
    val episode: Long = 0,
    val rewatches: Long = 0,
    val isEditMode: Boolean = false,
    val isContentChanged: Boolean = false,
    val isSelectStatusDialogShowed: Boolean = false,
    val isDeleteDialogShowed: Boolean = false,
    val comment: String = "",
)
