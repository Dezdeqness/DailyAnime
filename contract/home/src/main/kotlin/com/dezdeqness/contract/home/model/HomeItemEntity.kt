package com.dezdeqness.contract.home.model

import kotlinx.serialization.Serializable

@Serializable
data class HomeItemEntity(
    val id: Long,
    val title: String,
    val imageUrl: String,
    val description: String = "",
)
