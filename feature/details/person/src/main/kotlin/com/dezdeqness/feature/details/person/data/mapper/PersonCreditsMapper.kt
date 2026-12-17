package com.dezdeqness.feature.details.person.data.mapper

import com.dezdeqness.contract.anime.model.CharacterEntity
import com.dezdeqness.contract.anime.model.ImageEntity
import com.dezdeqness.contract.person.model.PersonCharacterEntity
import com.dezdeqness.contract.person.model.PersonCreditsEntity
import com.dezdeqness.contract.person.model.PersonWorkEntity
import com.dezdeqness.contract.person.model.PersonWorkType
import com.dezdeqness.data.mapper.AnimeBriefMapper
import com.dezdeqness.data.model.CharacterRemote
import com.dezdeqness.data.model.ImageRemote
import com.dezdeqness.feature.details.person.data.model.PersonCreditsRemote
import com.dezdeqness.feature.details.person.data.model.PersonWorkRemote
import com.dezdeqness.feature.details.person.data.model.PersonWorkTitleRemote
import javax.inject.Inject

internal class PersonCreditsMapper @Inject constructor(
    private val animeBriefMapper: AnimeBriefMapper,
) {

    fun fromResponse(remote: PersonCreditsRemote) = PersonCreditsEntity(
        characters = remote.roles.orEmpty()
            .flatMap { role ->
                val animes = role.animes.map(animeBriefMapper::fromResponse)
                role.characters.map { PersonCharacterEntity(character = fromResponse(it), animes = animes) }
            }
            .distinctBy { it.character.id },
        works = remote.works.orEmpty().mapNotNull(::fromResponse),
    )

    private fun fromResponse(work: PersonWorkRemote): PersonWorkEntity? {
        val role = work.role.orEmpty()

        return work.anime?.let { fromResponse(it, role, PersonWorkType.ANIME) }
            ?: work.manga?.let { fromResponse(it, role, PersonWorkType.MANGA) }
    }

    private fun fromResponse(title: PersonWorkTitleRemote, role: String, type: PersonWorkType) = PersonWorkEntity(
        id = title.id,
        name = title.name,
        russian = title.russian.orEmpty(),
        image = fromResponse(title.image),
        role = role,
        type = type,
    )

    private fun fromResponse(character: CharacterRemote) = CharacterEntity(
        id = character.id,
        name = character.name,
        russian = character.russian,
        image = fromResponse(character.image),
        url = character.url,
    )

    private fun fromResponse(image: ImageRemote?) = ImageEntity(
        original = image?.original.orEmpty(),
        preview = image?.preview.orEmpty(),
        x96 = image?.x96.orEmpty(),
        x48 = image?.x48.orEmpty(),
    )
}
