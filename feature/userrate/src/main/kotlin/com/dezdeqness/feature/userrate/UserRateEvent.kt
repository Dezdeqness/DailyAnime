package com.dezdeqness.feature.userrate

sealed interface UserRateEvent {
    data class Save(val userRate: EditRateUiModel) : UserRateEvent
    data class Delete(val rateId: Long) : UserRateEvent
}
