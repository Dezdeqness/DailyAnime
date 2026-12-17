package com.dezdeqness.feature.details.person.data.model

import com.dezdeqness.data.model.ImageRemote

internal data class PersonWorkTitleRemote(
    val id: Long,
    val name: String,
    val russian: String?,
    val image: ImageRemote?,
)
