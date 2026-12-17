package com.dezdeqness.contract.person.model

import com.dezdeqness.contract.anime.model.AnimeBriefEntity
import com.dezdeqness.contract.anime.model.CharacterEntity
import com.dezdeqness.contract.anime.model.ImageEntity

data class PersonCreditsEntity(
    val characters: List<PersonCharacterEntity>,
    val works: List<PersonWorkEntity>,
)

data class PersonCharacterEntity(
    val character: CharacterEntity,
    val animes: List<AnimeBriefEntity>,
)

data class PersonWorkEntity(
    val id: Long,
    val name: String,
    val russian: String,
    val image: ImageEntity,
    val role: String,
    val type: PersonWorkType,
)

enum class PersonWorkType {
    ANIME,
    MANGA,
}
