package com.dezdeqness.data.shikimori.person.model

import com.dezdeqness.data.model.AnimeBriefRemote
import com.dezdeqness.data.model.CharacterRemote

internal data class PersonCharactersRemote(
    val characters: List<CharacterRemote>,
    val animes: List<AnimeBriefRemote>,
)
