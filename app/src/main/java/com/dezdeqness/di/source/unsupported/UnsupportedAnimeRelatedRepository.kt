package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.anime.model.AnimeBriefEntity
import com.dezdeqness.contract.anime.model.AnimeChronologyEntity
import com.dezdeqness.contract.anime.repository.AnimeChronologyRepository
import com.dezdeqness.contract.anime.repository.AnimeSimilarRepository
import javax.inject.Inject

class UnsupportedAnimeSimilarRepository @Inject constructor() : AnimeSimilarRepository {

    override suspend fun getSimilar(id: Long): Result<List<AnimeBriefEntity>> = unsupported()
}

class UnsupportedAnimeChronologyRepository @Inject constructor() : AnimeChronologyRepository {

    override suspend fun getChronology(id: Long): Result<List<AnimeChronologyEntity>> = unsupported()
}
