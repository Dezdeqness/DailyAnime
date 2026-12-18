package com.dezdeqness.data.shikimori.calendar

import com.dezdeqness.contract.calendar.model.AnimeCalendarEntity

internal interface ShikimoriCalendarRemoteDataSource {

    fun getCalendar(isAdultContentEnabled: Boolean): Result<List<AnimeCalendarEntity>>
}
