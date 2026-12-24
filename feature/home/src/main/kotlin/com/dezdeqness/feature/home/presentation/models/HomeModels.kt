package com.dezdeqness.feature.home.presentation.models

data class AuthorizedState(
    val isAuthorized: Boolean = false,
    val userName: String = "",
    val avatarUrl: String = "",
)

data class HomeItemUiModel(
    val id: Long,
    val title: String,
    val imageUrl: String,
    val description: String = "",
)
