package com.dezdeqness.data.core

import com.dezdeqness.contract.auth.SessionExpiredException
import com.dezdeqness.contract.auth.SessionManager
import dagger.Lazy
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class RefreshTokenInterceptor @Inject constructor(
    private val sessionManager: Lazy<SessionManager>,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        if (request.header(AUTHORIZATION_HEADER) == null) {
            return chain.proceed(request)
        }

        val tokenResult = runBlocking(Dispatchers.IO) {
            sessionManager.get().getValidToken()
        }

        return chain.proceed(
            tokenResult.fold(
                onSuccess = { token -> request.withValidToken(token) },
                onFailure = { error -> request.withoutExpiredToken(error) },
            ),
        )
    }

    private fun Request.withValidToken(token: String) =
        if (token.isNotEmpty()) withAccessToken("$AUTHORIZATION_BEARER$token") else this

    private fun Request.withoutExpiredToken(error: Throwable): Request {
        if (error !is SessionExpiredException || isNeedAuthorization()) {
            throw error
        }

        return newBuilder().removeHeader(AUTHORIZATION_HEADER).build()
    }
}
