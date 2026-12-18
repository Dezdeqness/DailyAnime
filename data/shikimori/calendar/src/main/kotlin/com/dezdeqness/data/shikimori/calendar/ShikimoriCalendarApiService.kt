package com.dezdeqness.data.shikimori.calendar

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

internal interface ShikimoriCalendarApiService {

    @GET("calendar/")
    fun getCalendar(@Query("censored") isAdultContentEnabled: Boolean): Call<List<AnimeCalendarRemote>>
}
