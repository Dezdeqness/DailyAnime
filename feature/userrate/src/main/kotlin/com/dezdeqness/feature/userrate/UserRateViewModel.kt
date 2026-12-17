package com.dezdeqness.feature.userrate

import androidx.lifecycle.viewModelScope
import com.dezdeqness.contract.anime.model.UserRateEntity
import com.dezdeqness.contract.userrate.repository.UserRatesRepository
import com.dezdeqness.foundation.BaseViewModel
import com.dezdeqness.foundation.Logger
import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UserRateViewModel @Inject constructor(
    private val userRatesRepository: UserRatesRepository,
    coroutineDispatcherProvider: CoroutineDispatcherProvider,
    logger: Logger,
) : BaseViewModel(coroutineDispatcherProvider, logger) {

    override val viewModelTag = "UserRateViewModel"

    private var rateId: Long = 0
    private var title: String = ""

    private val _userRateStateFlow: MutableStateFlow<UserRateState> =
        MutableStateFlow(UserRateState())

    val userRateStateFlow: StateFlow<UserRateState> get() = _userRateStateFlow

    private var localUserRate: UserRateEntity? = null

    private val _events = MutableSharedFlow<UserRateEvent>()
    val events: SharedFlow<UserRateEvent> = _events

    fun onUserRateUpdated(rateId: Long, title: String) {
        this.rateId = rateId
        this.title = title

        fetchUserRate()
    }

    fun onScoreChanged(score: Long) {
        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            score = score,
        )

        checkIsContentChanged()
    }

    fun onEpisodesMinusClicked() {
        val episode = _userRateStateFlow.value.episode - 1
        if (episode < 0) {
            return
        }

        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            episode = episode,
        )

        checkIsContentChanged()
    }

    fun onEpisodesPlusClicked() {
        val episode = _userRateStateFlow.value.episode + 1

        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            episode = episode,
        )

        checkIsContentChanged()
    }

    fun onRewatchesMinusClicked() {
        if (_userRateStateFlow.value.rewatches == 0L) {
            return
        }

        _userRateStateFlow.update { it.copy(rewatches = it.rewatches - 1) }

        checkIsContentChanged()
    }

    fun onRewatchesPlusClicked() {
        _userRateStateFlow.update { it.copy(rewatches = it.rewatches + 1) }

        checkIsContentChanged()
    }

    fun onDeleteClicked() {
        _userRateStateFlow.update { it.copy(isDeleteDialogShowed = true) }
    }

    fun onDeleteDismissed() {
        _userRateStateFlow.update { it.copy(isDeleteDialogShowed = false) }
    }

    fun onDeleteConfirmed() {
        _userRateStateFlow.update { it.copy(isDeleteDialogShowed = false) }

        viewModelScope.launch {
            _events.emit(UserRateEvent.Delete(rateId = _userRateStateFlow.value.rateId))
        }
    }

    fun onResetButtonClicked() {
        localUserRate?.let { userRate ->
            emitEditRateState(
                userRate = userRate,
                isUserRateChanged = false,
            )
        }
    }

    fun onStatusChanged(status: String) {
        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            selectedStatus = status,
        )

        checkIsContentChanged()
    }

    fun onApplyButtonClicked() {
        if (_userRateStateFlow.value.isContentChanged) {
            val model = _userRateStateFlow.value
            val uiModel = EditRateUiModel(
                rateId = model.rateId,
                status = model.selectedStatus,
                episodes = model.episode,
                score = model.score.toFloat(),
                comment = model.comment,
                rewatches = model.rewatches,
            )
            viewModelScope.launch {
                _events.emit(UserRateEvent.Save(uiModel))
            }
        }
    }

    fun onSelectStatusClicked() {
        if (_userRateStateFlow.value.isSelectStatusDialogShowed) {
            return
        }

        _userRateStateFlow.update {
            it.copy(isSelectStatusDialogShowed = true)
        }
    }

    fun onCloseSelectStatusClicked() {
        _userRateStateFlow.update {
            it.copy(isSelectStatusDialogShowed = false)
        }
    }

    fun onCommentChanged(comment: String) {
        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            comment = comment,
        )

        checkIsContentChanged()
    }

    private fun checkIsContentChanged() {
        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            isContentChanged = isUserRateChanged(),
        )
    }

    private fun fetchUserRate() {
        emitDefaultState()

        viewModelScope.launch(coroutineDispatcherProvider.io()) {
            val userRate = userRatesRepository.getLocalUserRate(rateId = rateId)
            localUserRate = userRate ?: UserRateEntity.EMPTY_USER_RATE

            userRate?.let {
                emitEditRateState(userRate)
            }
        }
    }

    private fun emitDefaultState() {
        _userRateStateFlow.value = UserRateState(title = title)
    }

    private fun emitEditRateState(userRate: UserRateEntity, isUserRateChanged: Boolean = false) {
        val score = userRate.score
        val episode = userRate.episodes

        _userRateStateFlow.value = _userRateStateFlow.value.copy(
            isEditMode = userRate.isEmptyUserRate().not(),
            rateId = userRate.id,
            title = title,
            selectedStatus = userRate.status,
            score = score,
            episode = episode,
            rewatches = userRate.rewatches,
            isContentChanged = isUserRateChanged,
            comment = userRate.text,
        )
    }

    private fun isUserRateChanged(): Boolean {
        val uiEditRate = _userRateStateFlow.value
        return uiEditRate.selectedStatus != localUserRate?.status ||
            uiEditRate.episode != localUserRate?.episodes ||
            uiEditRate.rewatches != localUserRate?.rewatches ||
            uiEditRate.score != localUserRate?.score ||
            uiEditRate.comment != localUserRate?.text
    }
}
