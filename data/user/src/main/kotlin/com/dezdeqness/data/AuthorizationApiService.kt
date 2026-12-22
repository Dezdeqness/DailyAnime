package com.dezdeqness.data

import com.dezdeqness.data.model.TokenRemote
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface AuthorizationApiService {

    @FormUrlEncoded
    @POST("oauth/token")
    fun login(
        @Field(value = "grant_type") type: String = "authorization_code",
        @Field(value = "redirect_uri") uri: String,
        @Field(value = "code") code: String,
        @Field(value = "client_secret") secret: String,
        @Field(value = "client_id") id: String,
    ): Call<TokenRemote>

    @FormUrlEncoded
    @POST("oauth/token")
    fun refresh(
        @Field(value = "grant_type") type: String = "refresh_token",
        @Field(value = "redirect_uri") uri: String,
        @Field(value = "refresh_token") token: String,
        @Field(value = "client_secret") secret: String,
        @Field(value = "client_id") id: String,
    ): Call<TokenRemote>

    @FormUrlEncoded
    @POST("oauth/revoke")
    fun revoke(
        @Field(value = "token") token: String,
        @Field(value = "token_type_hint") tokenType: String = "refresh_token",
        @Field(value = "client_secret") secret: String,
        @Field(value = "client_id") id: String,
    ): Call<ResponseBody>
}
