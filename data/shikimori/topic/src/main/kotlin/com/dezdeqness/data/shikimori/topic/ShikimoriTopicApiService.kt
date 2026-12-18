package com.dezdeqness.data.shikimori.topic

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface ShikimoriTopicApiService {

    @GET("topics")
    fun getTopics(
        @Query("forum") forumType: String,
        @Query("page") page: Int,
        @Query("limit") limit: Int,
    ): Call<List<TopicRemote>>

    @GET("topics/hot")
    fun getHotTopics(@Query("limit") limit: Int): Call<List<TopicRemote>>

    @GET("topics/{topicId}")
    fun getTopic(@Path("topicId") id: Int): Call<TopicRemote>

    @GET("comments?commentable_type=Topic&desc=1")
    fun getTopicComments(
        @Query("commentable_id") topicId: Long,
        @Query("page") page: Int,
        @Query("limit") limit: Int,
    ): Call<List<CommentRemote>>
}
