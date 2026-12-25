package com.dezdeqness.feature.auth.data

import com.dezdeqness.contract.auth.SessionExpiredException
import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.contract.auth.model.AccountType
import com.dezdeqness.contract.auth.model.SessionState
import com.dezdeqness.contract.auth.repository.AuthRepository
import com.dezdeqness.contract.auth.usecases.LoginUseCase
import com.dezdeqness.contract.auth.usecases.LogoutUseCase
import com.dezdeqness.contract.auth.usecases.RefreshTokenUseCase
import com.dezdeqness.contract.favourite.repository.FavouriteRepository
import com.dezdeqness.contract.history.repository.LatestHistoryRepository
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.SourceType
import com.dezdeqness.contract.user.repository.UserRepository
import com.dezdeqness.foundation.di.SourceScope
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@SourceScope
internal class SessionManagerImpl @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val refreshTokenUseCase: RefreshTokenUseCase,
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val accountSessionDao: AccountSessionDao,
    private val favouriteRepository: FavouriteRepository,
    private val latestHistoryRepository: LatestHistoryRepository,
    sourceConfig: SourceConfig,
) : SessionManager {

    private val _sessionState = MutableStateFlow<SessionState>(SessionState.Loading)
    override val sessionState: StateFlow<SessionState> = _sessionState.asStateFlow()

    private val refreshMutex = Mutex()

    private val accountType = sourceConfig.type.toAccountType()

    override val isAuthorized: Boolean
        get() = _sessionState.value is SessionState.Authenticated

    override suspend fun login(code: String): Result<Unit> {
        val result = loginUseCase(code)

        if (result.isSuccess) {
            clearUserCaches()
            val state = resolveFromLocal()
            if (state != null) {
                val authenticated = state as SessionState.Authenticated
                accountSessionDao.deactivateAll(accountType.name)
                accountSessionDao.insertAccount(
                    AccountSessionLocal(
                        id = authenticated.userId.toString(),
                        accountType = accountType.name,
                        isActive = true,
                    ),
                )
                _sessionState.value = state
            }
        }

        return result.map { }
    }

    override suspend fun logout(): Result<Unit> {
        val activeAccount = accountSessionDao.getActiveAccount(accountType.name)
        val result = logoutUseCase()

        if (result.isSuccess) {
            if (activeAccount != null) {
                accountSessionDao.deleteAccount(activeAccount.id)
            }
            clearUserCaches()
            _sessionState.value = SessionState.Unauthenticated
        }

        return result.map { }
    }

    override suspend fun restoreSession() {
        val activeAccount = accountSessionDao.getActiveAccount(accountType.name)

        if (activeAccount == null || !authRepository.isAuthorized()) {
            _sessionState.value = SessionState.Unauthenticated
            return
        }

        if (authRepository.isSessionExpired()) {
            val refreshResult = getValidToken()
            if (refreshResult.exceptionOrNull() is SessionExpiredException) {
                return
            }
        }

        _sessionState.value = resolveAuthenticatedState()
    }

    override suspend fun getValidToken(): Result<String> {
        return refreshMutex.withLock {
            refreshTokenUseCase()
                .onSuccess {
                    val state = resolveFromLocal()
                    if (state != null) {
                        _sessionState.value = state
                    }
                }
                .onFailure { error ->
                    if (error is SessionExpiredException) {
                        clearExpiredSession()
                    }
                }
        }
    }

    private suspend fun clearExpiredSession() {
        authRepository.clearToken()
        userRepository.deleteAccountLocal()
        userRepository.clearUserCookie()
        clearUserCaches()
        accountSessionDao.deactivateAll(accountType.name)
        _sessionState.value = SessionState.Unauthenticated
    }

    private suspend fun clearUserCaches() {
        favouriteRepository.clearCache()
        latestHistoryRepository.clear()
    }

    private fun resolveAuthenticatedState(): SessionState {
        var profile = userRepository.getProfileLocal()
        if (profile == null) {
            profile = userRepository.getProfileRemote().getOrNull()
            if (profile != null) {
                userRepository.saveProfileLocal(profile)
            }
        }

        return if (profile != null) {
            SessionState.Authenticated(
                userId = profile.id,
                nickname = profile.nickname,
                avatar = profile.avatar,
                accountType = accountType,
            )
        } else {
            SessionState.Unauthenticated
        }
    }

    private fun resolveFromLocal(): SessionState? {
        val profile = userRepository.getProfileLocal() ?: return null
        return SessionState.Authenticated(
            userId = profile.id,
            nickname = profile.nickname,
            avatar = profile.avatar,
            accountType = accountType,
        )
    }

    private fun SourceType.toAccountType() = when (this) {
        SourceType.SHIKIMORI -> AccountType.SHIKIMORI
        SourceType.ANILIST -> AccountType.ANILIST
    }
}
