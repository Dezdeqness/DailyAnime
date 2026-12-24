package com.dezdeqness.contract.anime.model

sealed interface Score {

    data class Decimal(val value: Float) : Score {
        override fun toString() = value.toString()
    }

    data class Whole(val value: Int) : Score {
        override fun toString() = value.toString()
    }
}
