package com.dezdeqness.data.shikimori.person.datasource

import com.dezdeqness.data.shikimori.person.model.PersonCreditsRemote
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

internal interface ShikimoriPersonApiService {

    @GET("people/{id}")
    fun getPersonCredits(@Path(value = "id") id: Long): Call<PersonCreditsRemote>
}
