package com.dezdeqness.data.shikimori.forum

import com.dezdeqness.data.model.ForumRemote
import retrofit2.Call
import retrofit2.http.GET

internal interface ShikimoriForumApiService {

    @GET("forums")
    fun getForums(): Call<List<ForumRemote>>
}
