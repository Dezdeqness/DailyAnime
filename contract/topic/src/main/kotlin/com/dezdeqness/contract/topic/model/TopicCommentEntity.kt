package com.dezdeqness.contract.topic.model

data class TopicCommentEntity(
    val id: Long,
    val htmlBody: String,
    val createdAt: String,
    val userNickname: String,
    val userAvatarUrl: String,
)
