package com.dezdeqness.data.utils

import java.util.Calendar
import java.util.TimeZone
import javax.inject.Inject

class DateTimeUtils @Inject constructor() {

    fun currentUtcCalendar(): Calendar =
        Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = System.currentTimeMillis() }
}
