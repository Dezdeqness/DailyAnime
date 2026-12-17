package com.dezdeqness.feature.details.person.data.datasource

import com.dezdeqness.feature.details.person.data.model.PersonCreditsRemote
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

internal interface PersonApiService {

    @GET("people/{id}")
    fun getPersonCredits(@Path(value = "id") id: Long): Call<PersonCreditsRemote>
}
