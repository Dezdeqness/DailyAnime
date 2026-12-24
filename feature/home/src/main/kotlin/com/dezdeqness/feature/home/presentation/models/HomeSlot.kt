package com.dezdeqness.feature.home.presentation.models

sealed interface HomeSlot {
    val id: String

    data class Section(override val id: String) : HomeSlot

    data object History : HomeSlot {
        override val id = "latest_history"
    }
}
