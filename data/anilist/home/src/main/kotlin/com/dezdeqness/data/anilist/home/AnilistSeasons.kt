package com.dezdeqness.data.anilist.home

import com.dezdeqness.data.anilist.graphql.type.MediaSeason
import com.dezdeqness.data.utils.DateTimeUtils
import java.util.Calendar
import javax.inject.Inject

internal data class AnilistSeason(val season: MediaSeason, val year: Int)

internal data class AnilistSeasons(val current: AnilistSeason, val next: AnilistSeason)

internal class AnilistSeasonResolver @Inject constructor(
    private val dateTimeUtils: DateTimeUtils,
) {

    fun resolve(): AnilistSeasons {
        val calendar = dateTimeUtils.currentUtcCalendar()
        val month = calendar.get(Calendar.MONTH)
        val year = calendar.get(Calendar.YEAR)

        val current = when (month) {
            Calendar.DECEMBER -> AnilistSeason(MediaSeason.WINTER, year + 1)
            in Calendar.JANUARY..Calendar.FEBRUARY -> AnilistSeason(MediaSeason.WINTER, year)
            in Calendar.MARCH..Calendar.MAY -> AnilistSeason(MediaSeason.SPRING, year)
            in Calendar.JUNE..Calendar.AUGUST -> AnilistSeason(MediaSeason.SUMMER, year)
            else -> AnilistSeason(MediaSeason.FALL, year)
        }
        return AnilistSeasons(current = current, next = nextSeason(current))
    }

    private fun nextSeason(current: AnilistSeason) = when (current.season) {
        MediaSeason.WINTER -> AnilistSeason(MediaSeason.SPRING, current.year)
        MediaSeason.SPRING -> AnilistSeason(MediaSeason.SUMMER, current.year)
        MediaSeason.SUMMER -> AnilistSeason(MediaSeason.FALL, current.year)
        else -> AnilistSeason(MediaSeason.WINTER, current.year + 1)
    }
}
