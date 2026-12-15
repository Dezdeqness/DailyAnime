package com.dezdeqness.feature.achievements.presentation

import androidx.lifecycle.viewModelScope
import com.dezdeqness.contract.achievements.repository.AchievementConfigRepository
import com.dezdeqness.contract.achievements.repository.AchievementRepository
import com.dezdeqness.foundation.BaseViewModel
import com.dezdeqness.foundation.Logger
import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import javax.inject.Inject
import javax.inject.Named
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class AchievementsViewModel @Inject constructor(
    @Named("userId") private val userId: Long,
    coroutineDispatcherProvider: CoroutineDispatcherProvider,
    logger: Logger,
    private val achievementRepository: AchievementRepository,
    private val achievementConfigRepository: AchievementConfigRepository,
    private val achievementsComposer: AchievementsComposer,
) : BaseViewModel(coroutineDispatcherProvider, logger) {

    override val viewModelTag = "AchievementsViewModel"

    private val retryRequests = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    @OptIn(ExperimentalCoroutinesApi::class)
    val achievementsState: StateFlow<AchievementsUiState> =
        retryRequests
            .onStart { emit(Unit) }
            .flatMapLatest { loadAchievements() }
            .flowOn(coroutineDispatcherProvider.io())
            .distinctUntilChanged()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Lazily,
                initialValue = AchievementsUiState(status = Status.Initial),
            )

    fun onRetryClicked() {
        retryRequests.tryEmit(Unit)
    }

    private fun loadAchievements() = flow {
        emit(AchievementsUiState(status = Status.Loading))

        val config = achievementConfigRepository.getConfig()
        val result = achievementRepository.fetchAchievementsByUserId(id = userId)

        result
            .onSuccess { userAchievements ->
                val common = config.common.let { cfg ->
                    achievementsComposer.compose(cfg, userAchievements)
                }

                val genres = config.genres.let { cfg ->
                    achievementsComposer.compose(cfg, userAchievements)
                }

                emit(
                    AchievementsUiState(
                        status = if (common.isEmpty() && genres.isEmpty()) {
                            Status.Empty
                        } else {
                            Status.Loaded
                        },
                        common = common,
                        genres = genres,
                    ),
                )
            }
            .onFailure {
                logInfo("Error fetching achievements", it)
                emit(AchievementsUiState(status = Status.Error))
            }
    }
        .catch {
            logInfo("Error in achievements flow", it)
            emit(AchievementsUiState(status = Status.Error))
        }
}
