package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.calendar.model.AnimeCalendarEntity
import com.dezdeqness.contract.calendar.repository.CalendarRepository
import javax.inject.Inject

class UnsupportedCalendarRepository @Inject constructor() : CalendarRepository {

    override suspend fun getCalendar(): Result<List<AnimeCalendarEntity>> = unsupported()
}
