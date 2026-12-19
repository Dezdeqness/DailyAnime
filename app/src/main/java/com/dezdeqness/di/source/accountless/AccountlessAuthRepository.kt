package com.dezdeqness.di.source.accountless

import com.dezdeqness.contract.auth.model.TokenEntity
import com.dezdeqness.contract.auth.repository.AuthRepository
import javax.inject.Inject

class AccountlessAuthRepository @Inject constructor() : AuthRepository {

    override fun getAuthorizationCodeUrl(): Result<String> = noAccount()

    override fun isAuthorized() = false

    override fun saveToken(tokenEntity: TokenEntity): Result<Boolean> = noAccount()

    override fun getToken() = TokenEntity(accessToken = "", refreshToken = "", createdIn = 0, expiresIn = 0)

    override fun isSessionExpired() = false

    override fun clearToken() = Unit

    override fun login(code: String): Result<TokenEntity> = noAccount()

    override fun refresh(): Result<TokenEntity> = noAccount()

    override fun logout(): Result<Boolean> = noAccount()
}
