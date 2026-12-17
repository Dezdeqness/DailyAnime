package com.dezdeqness.feature.userrate.preview

import com.dezdeqness.contract.anime.model.UserRateStatusEntity
import com.dezdeqness.feature.userrate.UserRateActions
import com.dezdeqness.feature.userrate.UserRateState

internal object UserRatePreviewData {

    val newRate = UserRateState(title = "Восстание Лелуша")

    val existingRate = UserRateState(
        rateId = 1L,
        title = "Восстание Лелуша",
        selectedStatus = UserRateStatusEntity.REWATCHING.status,
        score = 9,
        episode = 12,
        rewatches = 2,
        isEditMode = true,
        comment = "Финал второго сезона",
    )

    val actions = object : UserRateActions {
        override fun onStatusChanged(id: String) = Unit
        override fun onScoreChanged(score: Long) = Unit
        override fun onCommentChanged(comment: String) = Unit
        override fun onSelectStatusClicked() = Unit
        override fun onCloseSelectStatusClicked() = Unit
        override fun onResetClicked() = Unit
        override fun onChangeRateClicked() = Unit
        override fun onBackPressed() = Unit
        override fun onIncrementEpisode() = Unit
        override fun onDecrementEpisode() = Unit
        override fun onIncrementRewatches() = Unit
        override fun onDecrementRewatches() = Unit
        override fun onDeleteClicked() = Unit
        override fun onDeleteConfirmed() = Unit
        override fun onDeleteDismissed() = Unit
    }
}
