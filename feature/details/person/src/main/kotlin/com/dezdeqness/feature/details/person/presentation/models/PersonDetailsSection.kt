package com.dezdeqness.feature.details.person.presentation.models

import com.dezdeqness.feature.details.common.presentation.DetailsSection

sealed interface PersonDetailsSection : DetailsSection {
    data class Characters(val items: List<CreditItem>) : PersonDetailsSection {
        override val rendererType: String = TYPE

        companion object {
            const val TYPE = "person_characters"
        }
    }

    data class Works(val items: List<CreditItem>) : PersonDetailsSection {
        override val rendererType: String = TYPE

        companion object {
            const val TYPE = "person_works"
        }
    }
}

data class CreditItem(
    val id: Long,
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val isClickable: Boolean = true,
)
