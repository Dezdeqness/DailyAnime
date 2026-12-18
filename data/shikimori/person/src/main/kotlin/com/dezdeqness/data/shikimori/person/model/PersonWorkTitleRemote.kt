package com.dezdeqness.data.shikimori.person.model

import com.dezdeqness.data.model.ImageRemote

internal data class PersonWorkTitleRemote(
    val id: Long,
    val name: String,
    val russian: String?,
    val image: ImageRemote?,
)
