package com.dezdeqness.feature.userrate

import app.cash.turbine.test
import com.dezdeqness.contract.anime.model.UserRateEntity
import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import com.dezdeqness.contract.userrate.repository.UserRatesRepository
import com.dezdeqness.foundation.Logger
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserRateViewModelTest {

    @MockK
    private lateinit var userRatesRepository: UserRatesRepository

    @MockK
    private lateinit var logger: Logger

    private lateinit var viewModel: UserRateViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(StandardTestDispatcher())

        MockKAnnotations.init(this)

        viewModel = UserRateViewModel(
            userRatesRepository = userRatesRepository,
            coroutineDispatcherProvider = object : CoroutineDispatcherProvider {
                override fun main() = Dispatchers.Main
                override fun io() = Dispatchers.Main
                override fun computation() = Dispatchers.Main
            },
            logger = logger,
        )
    }

    @After
    fun dispose() {
        Dispatchers.resetMain()
    }

    @Test
    fun `WHEN onUserRateUpdated invoked SHOULD get user rate and update state`() = runTest {
        val userRate = defaultUserRateEntity()

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN onScoreChanged invoked SHOULD update score and check content changed`() = runTest {
        val userRate = defaultUserRateEntity()
        val score = 9L

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            viewModel.onScoreChanged(score)

            val scoreChangedState = awaitItem()
            assertEquals(score, scoreChangedState.score)

            val contentChangedState = awaitItem()
            assertEquals(true, contentChangedState.isContentChanged)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN onEpisodesMinusClicked invoked SHOULD decrement episodes and check content changed`() =
        runTest {
            val userRate = defaultUserRateEntity()

            coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
            viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

            viewModel.userRateStateFlow.test {
                advanceUntilIdle()

                val initialState = awaitItem()
                assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

                val loadedState = awaitItem()
                assertEquals(RATE_ID, loadedState.rateId)
                assertEquals(RATE_NAME, loadedState.title)
                assertEquals(userRate.status, loadedState.selectedStatus)
                assertEquals(userRate.episodes, loadedState.episode)
                assertEquals(userRate.score, loadedState.score)
                assertEquals(userRate.text, loadedState.comment)
                assertEquals(true, loadedState.isEditMode)

                viewModel.onEpisodesMinusClicked()

                val episodeMinusState = awaitItem()
                assertEquals(userRate.episodes.dec(), episodeMinusState.episode)

                val contentChangedState = awaitItem()
                assertEquals(true, contentChangedState.isContentChanged)

                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `WHEN onEpisodesPlusClicked invoked SHOULD decrement episodes and check content changed`() =
        runTest {
            val userRate = defaultUserRateEntity()

            coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
            viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

            viewModel.userRateStateFlow.test {
                advanceUntilIdle()

                val initialState = awaitItem()
                assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

                val loadedState = awaitItem()
                assertEquals(RATE_ID, loadedState.rateId)
                assertEquals(RATE_NAME, loadedState.title)
                assertEquals(userRate.status, loadedState.selectedStatus)
                assertEquals(userRate.episodes, loadedState.episode)
                assertEquals(userRate.score, loadedState.score)
                assertEquals(userRate.text, loadedState.comment)
                assertEquals(true, loadedState.isEditMode)

                viewModel.onEpisodesPlusClicked()

                val episodePlusState = awaitItem()
                assertEquals(userRate.episodes.inc(), episodePlusState.episode)

                val contentChangedState = awaitItem()
                assertEquals(true, contentChangedState.isContentChanged)

                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `WHEN onEpisodesMinusClicked with zero episodes SHOULD not decrement below zero`() =
        runTest {
            val userRate = defaultUserRateEntity().copy(episodes = 0)

            coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
            viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

            viewModel.userRateStateFlow.test {
                advanceUntilIdle()

                val initialState = awaitItem()
                assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

                val loadedState = awaitItem()
                assertEquals(RATE_ID, loadedState.rateId)
                assertEquals(RATE_NAME, loadedState.title)
                assertEquals(userRate.status, loadedState.selectedStatus)
                assertEquals(userRate.episodes, loadedState.episode)
                assertEquals(userRate.score, loadedState.score)
                assertEquals(userRate.text, loadedState.comment)
                assertEquals(true, loadedState.isEditMode)

                viewModel.onEpisodesMinusClicked()

                ensureAllEventsConsumed()
            }
        }

    @Test
    fun `WHEN onStatusChanged invoked SHOULD update status and check content changed`() = runTest {
        val userRate = defaultUserRateEntity()

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            viewModel.onStatusChanged("completed")

            val statusChangedState = awaitItem()
            assertEquals("completed", statusChangedState.selectedStatus)

            val contentChangedState = awaitItem()
            assertEquals(true, contentChangedState.isContentChanged)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN onCommentChanged invoked SHOULD update comment and check content changed`() =
        runTest {
            val userRate = defaultUserRateEntity()

            coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
            viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

            viewModel.userRateStateFlow.test {
                advanceUntilIdle()

                val initialState = awaitItem()
                assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)


                val loadedState = awaitItem()
                assertEquals(RATE_ID, loadedState.rateId)
                assertEquals(RATE_NAME, loadedState.title)
                assertEquals(userRate.status, loadedState.selectedStatus)
                assertEquals(userRate.episodes, loadedState.episode)
                assertEquals(userRate.score, loadedState.score)
                assertEquals(userRate.text, loadedState.comment)
                assertEquals(true, loadedState.isEditMode)

                viewModel.onCommentChanged("Updated comment")

                val statusChangedState = awaitItem()
                assertEquals("Updated comment", statusChangedState.comment)

                val contentChangedState = awaitItem()
                assertEquals(true, contentChangedState.isContentChanged)

                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `WHEN onResetButtonClicked invoked SHOULD reset to original user rate`() = runTest {
        val userRate = defaultUserRateEntity()

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            viewModel.onStatusChanged("completed")

            val statusChangedState = awaitItem()
            assertEquals("completed", statusChangedState.selectedStatus)

            val contentChangedState = awaitItem()
            assertEquals(true, contentChangedState.isContentChanged)

            viewModel.onResetButtonClicked()

            val resetState = awaitItem()
            assertEquals(RATE_ID, resetState.rateId)
            assertEquals(RATE_NAME, resetState.title)
            assertEquals(userRate.status, resetState.selectedStatus)
            assertEquals(userRate.episodes, resetState.episode)
            assertEquals(userRate.score, resetState.score)
            assertEquals(userRate.text, resetState.comment)
            assertEquals(true, resetState.isEditMode)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN onApplyButtonClicked with changes SHOULD emit EditRateUiModel`() = runTest {
        val userRate = defaultUserRateEntity()

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)


        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            viewModel.onStatusChanged("completed")

            val statusChangedState = awaitItem()
            assertEquals("completed", statusChangedState.selectedStatus)

            val contentChangedState = awaitItem()
            assertEquals(true, contentChangedState.isContentChanged)
        }

        viewModel.events.test {
            viewModel.onApplyButtonClicked()

            advanceUntilIdle()

            val event = (awaitItem() as UserRateEvent.Save).userRate
            assertEquals(RATE_ID, event.rateId)
            assertEquals("completed", event.status)
            assertEquals(8f, event.score)
        }
    }

    @Test
    fun `WHEN onSelectStatusClicked invoked SHOULD show status dialog`() = runTest {
        val userRate = defaultUserRateEntity()

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            viewModel.onSelectStatusClicked()

            val selectStatusState = awaitItem()
            assertEquals(true, selectStatusState.isSelectStatusDialogShowed)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN onCloseSelectStatusClicked invoked SHOULD hide status dialog`() = runTest {
        val userRate = defaultUserRateEntity()

        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns userRate
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)

        viewModel.userRateStateFlow.test {
            advanceUntilIdle()

            val initialState = awaitItem()
            assertEquals(UserRateState(title = RATE_NAME, isEditMode = false), initialState)

            val loadedState = awaitItem()
            assertEquals(RATE_ID, loadedState.rateId)
            assertEquals(RATE_NAME, loadedState.title)
            assertEquals(userRate.status, loadedState.selectedStatus)
            assertEquals(userRate.episodes, loadedState.episode)
            assertEquals(userRate.score, loadedState.score)
            assertEquals(userRate.text, loadedState.comment)
            assertEquals(true, loadedState.isEditMode)

            viewModel.onSelectStatusClicked()

            val selectStatusState = awaitItem()
            assertEquals(true, selectStatusState.isSelectStatusDialogShowed)

            viewModel.onCloseSelectStatusClicked()

            val closeSelectStatusState = awaitItem()
            assertEquals(false, closeSelectStatusState.isSelectStatusDialogShowed)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN rewatches changed SHOULD update counter and never go below zero`() = runTest {
        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns defaultUserRateEntity()
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)
        advanceUntilIdle()

        viewModel.onRewatchesMinusClicked()
        assertEquals(0L, viewModel.userRateStateFlow.value.rewatches)
        assertEquals(false, viewModel.userRateStateFlow.value.isContentChanged)

        viewModel.onRewatchesPlusClicked()
        assertEquals(1L, viewModel.userRateStateFlow.value.rewatches)
        assertEquals(true, viewModel.userRateStateFlow.value.isContentChanged)
    }

    @Test
    fun `WHEN delete confirmed SHOULD hide dialog and emit Delete`() = runTest {
        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns defaultUserRateEntity()
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)
        advanceUntilIdle()

        viewModel.onDeleteClicked()
        assertEquals(true, viewModel.userRateStateFlow.value.isDeleteDialogShowed)

        viewModel.events.test {
            viewModel.onDeleteConfirmed()

            assertEquals(UserRateEvent.Delete(RATE_ID), awaitItem())
            assertEquals(false, viewModel.userRateStateFlow.value.isDeleteDialogShowed)
        }
    }

    @Test
    fun `WHEN opened for another title without user rate SHOULD drop previous values`() = runTest {
        coEvery { userRatesRepository.getLocalUserRate(RATE_ID) } returns defaultUserRateEntity()
        coEvery { userRatesRepository.getLocalUserRate(-1L) } returns null
        viewModel.onUserRateUpdated(RATE_ID, RATE_NAME)
        advanceUntilIdle()

        viewModel.onUserRateUpdated(-1L, RATE_NAME)
        advanceUntilIdle()

        assertEquals(UserRateState(title = RATE_NAME), viewModel.userRateStateFlow.value)
    }

    private fun defaultUserRateEntity() = UserRateEntity(
        id = RATE_ID,
        status = "watching",
        episodes = 5,
        score = 8,
        text = "Great anime",
        chapters = 0,
        volumes = 0,
        textHTML = "Great anime",
        rewatches = 0,
        createdAtTimestamp = 100_000_000,
        updatedAtTimestamp = 100_000_001,
        anime = null
    )

    companion object {
        private const val RATE_ID = 123L
        private const val RATE_NAME = "Test Anime"
    }
}
