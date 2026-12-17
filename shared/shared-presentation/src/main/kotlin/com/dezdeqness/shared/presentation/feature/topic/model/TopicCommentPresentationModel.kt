package com.dezdeqness.shared.presentation.feature.topic.model

data class TopicCommentPresentationModel(
    val id: Long,
    val userNickname: String,
    val userAvatarUrl: String,
    val date: String,
    val contentBlocks: List<ParagraphBlock>,
)
