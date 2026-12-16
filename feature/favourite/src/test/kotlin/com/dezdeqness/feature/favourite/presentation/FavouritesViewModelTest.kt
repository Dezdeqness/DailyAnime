package com.dezdeqness.feature.favourite.presentation

import app.cash.turbine.test
import com.dezdeqness.contract.favourite.model.FavouriteEntity
import com.dezdeqness.contract.favourite.model.FavouriteType
import com.dezdeqness.contract.favourite.model.FavouritesCacheState
import com.dezdeqness.contract.favourite.repository.FavouriteRepository
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.models.FavouritesGroupUiModel
import com.dezdeqness.feature.favourite.presentation.models.FavouritesUiModel
import com.dezdeqness.foundation.Logger
import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FavouritesViewModelTest {

    @MockK
    private lateinit var favouriteRepository: FavouriteRepository

    @MockK
    private lateinit var favouriteMapper: FavouriteMapper

    @MockK
    private lateinit var logger: Logger

    private lateinit var favouritesFlow: MutableStateFlow<FavouritesCacheState>
    private lateinit var viewModel: FavouritesViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(StandardTestDispatcher())

        MockKAnnotations.init(this)

        favouritesFlow = MutableStateFlow(FavouritesCacheState.Empty)
        every { favouriteRepository.favourites } returns favouritesFlow
        coEvery { favouriteRepository.fetchFavourites(any(), any()) } returns Result.success(Unit)

        every { logger.logInfo(any(), any()) } returns Unit
        every { logger.logInfo(any(), any(), any()) } returns Unit

        viewModel = FavouritesViewModel(
            userId = USER_ID,
            coroutineDispatcherProvider = object : CoroutineDispatcherProvider {
                override fun main() = Dispatchers.Main
                override fun io() = Dispatchers.Main
                override fun computation() = Dispatchers.Main
            },
            logger = logger,
            favouriteRepository = favouriteRepository,
            favouriteMapper = favouriteMapper,
        )
    }

    @After
    fun dispose() {
        Dispatchers.resetMain()
    }

    @Test
    fun `WHEN favourites loaded with items SHOULD emit loaded state`() = runTest {
        val favourite = favourite(id = 1L, type = FavouriteType.ANIME)
        val uiItem = mockk<FavouritesUiModel>()
        every { favouriteMapper.map(favourite) } returns uiItem

        viewModel.favouritesState.test {
            advanceUntilIdle()

            assertEquals(FavouritesUiState(status = Status.Initial), awaitItem())

            favouritesFlow.value = FavouritesCacheState.Loading
            advanceUntilIdle()
            assertEquals(FavouritesUiState(status = Status.Loading), awaitItem())

            favouritesFlow.value = FavouritesCacheState.Loaded(
                items = listOf(favourite),
                loadedAtMillis = 0L,
            )
            advanceUntilIdle()
            assertEquals(
                FavouritesUiState(
                    status = Status.Loaded,
                    groups = listOf(FavouritesGroupUiModel(group = FavouriteGroup.ANIME, items = listOf(uiItem))),
                ),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN favourites are empty SHOULD emit empty state`() = runTest {
        viewModel.favouritesState.test {
            advanceUntilIdle()

            assertEquals(FavouritesUiState(status = Status.Initial), awaitItem())

            favouritesFlow.value = FavouritesCacheState.Loaded(items = emptyList(), loadedAtMillis = 0L)
            advanceUntilIdle()
            assertEquals(FavouritesUiState(status = Status.Empty), awaitItem())

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN favourites fetch fails SHOULD emit error state`() = runTest {
        val error = Exception("Network error")

        viewModel.favouritesState.test {
            advanceUntilIdle()

            assertEquals(FavouritesUiState(status = Status.Initial), awaitItem())

            favouritesFlow.value = FavouritesCacheState.Error(error)
            advanceUntilIdle()
            assertEquals(FavouritesUiState(status = Status.Error), awaitItem())

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN retry clicked SHOULD fetch favourites again`() = runTest {
        viewModel.favouritesState.test {
            advanceUntilIdle()

            viewModel.onRetryClicked()
            advanceUntilIdle()

            coVerify(exactly = 2) { favouriteRepository.fetchFavourites(USER_ID, any()) }

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN person is favourite in several roles SHOULD show it once in people group`() = runTest {
        every { favouriteMapper.map(any()) } returns mockk()

        viewModel.favouritesState.test {
            favouritesFlow.value = loaded(
                favourite(id = 1L, type = FavouriteType.SEYU),
                favourite(id = 1L, type = FavouriteType.PRODUCER),
                favourite(id = 1L, type = FavouriteType.ANIME),
            )
            advanceUntilIdle()

            val groups = expectMostRecentItem().groups
            assertEquals(listOf(FavouriteGroup.ANIME, FavouriteGroup.PEOPLE), groups.map { it.group })
            assertEquals(listOf(1, 1), groups.map { it.items.size })
        }
    }

    @Test
    fun `WHEN group selected SHOULD show only its items`() = runTest {
        every { favouriteMapper.map(any()) } returns mockk()

        viewModel.favouritesState.test {
            favouritesFlow.value = loaded(
                favourite(id = 1L, type = FavouriteType.ANIME),
                favourite(id = 2L, type = FavouriteType.CHARACTER),
            )
            viewModel.onGroupSelected(FavouriteGroup.CHARACTERS)
            advanceUntilIdle()

            val state = expectMostRecentItem()
            assertEquals(2, state.groups.size)
            assertEquals(listOf(FavouriteGroup.CHARACTERS), state.visibleGroups.map { it.group })
        }
    }

    @Test
    fun `WHEN selected group has no items SHOULD show all groups`() = runTest {
        every { favouriteMapper.map(any()) } returns mockk()

        viewModel.favouritesState.test {
            viewModel.onGroupSelected(FavouriteGroup.CHARACTERS)
            favouritesFlow.value = loaded(favourite(id = 1L, type = FavouriteType.ANIME))
            advanceUntilIdle()

            val state = expectMostRecentItem()
            assertEquals(null, state.selectedGroup)
            assertEquals(state.groups, state.visibleGroups)
        }
    }

    private fun loaded(vararg items: FavouriteEntity) = FavouritesCacheState.Loaded(
        items = items.toList(),
        loadedAtMillis = 0L,
    )

    private fun favourite(id: Long, type: FavouriteType) = FavouriteEntity(
        id = id,
        name = "",
        russian = null,
        image = null,
        url = null,
        type = type,
    )

    companion object {
        private const val USER_ID = 456L
    }
}
