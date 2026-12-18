package com.dezdeqness.data.shikimori.topic

import com.squareup.moshi.Json

internal data class CommentRemote(
    val id: Long,
    @field:Json("html_body")
    val htmlBody: String?,
    @field:Json("created_at")
    val createdAt: String?,
    val user: UserRemote?,
)
