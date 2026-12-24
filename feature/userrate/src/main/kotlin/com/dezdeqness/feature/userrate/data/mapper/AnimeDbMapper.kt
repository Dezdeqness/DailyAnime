package com.dezdeqness.feature.userrate.data.mapper

import com.dezdeqness.contract.anime.model.AnimeBriefEntity
import com.dezdeqness.contract.anime.model.AnimeKind
import com.dezdeqness.contract.anime.model.AnimeStatus
import com.dezdeqness.contract.anime.model.Score
import com.dezdeqness.feature.userrate.data.database.AnimeLocal
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class AnimeDbMapper @Inject constructor(
    private val imageDbMapper: ImageDbMapper,
) {

    fun toDatabase(item: AnimeBriefEntity?): AnimeLocal? {
        if (item == null) return null
        return AnimeLocal(
            id = item.id,
            name = item.name,
            russian = item.russian,
            image = imageDbMapper.toDatabase(item.image),
            url = item.url,
            kind = item.kind.kind,
            score = toDatabase(item.score),
            status = item.status.status,
            episodes = item.episodes,
            episodesAired = item.episodesAired,
            airedOnTimestamp = item.airedOnTimestamp,
            releasedOnTimestamp = item.releasedOnTimestamp,
        )
    }

    fun fromDatabase(item: AnimeLocal) = AnimeBriefEntity(
        id = item.id,
        name = item.name,
        russian = item.russian,
        image = imageDbMapper.fromDatabase(item.image),
        url = item.url,
        kind = AnimeKind.fromString(item.kind),
        score = Score.Decimal(item.score),
        status = AnimeStatus.fromString(item.status),
        episodes = item.episodes,
        episodesAired = item.episodesAired,
        airedOnTimestamp = item.airedOnTimestamp,
        releasedOnTimestamp = item.releasedOnTimestamp,
    )

    private fun toDatabase(score: Score): Float = when (score) {
        is Score.Decimal -> score.value
        is Score.Whole -> score.value.toFloat()
    }
}
