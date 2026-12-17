package com.dezdeqness.feature.topicdetails.presentation.store

import app.cash.turbine.test
import com.dezdeqness.feature.topicdetails.presentation.models.LinkedEntityState
import com.dezdeqness.feature.topicdetails.presentation.models.LinkedEntityUiModel
import com.dezdeqness.foundation.test.MainDispatcherExtension
import com.dezdeqness.shared.presentation.feature.topic.TopicPresentationComposer.Companion.LINKED_TYPE_ANIME
import com.dezdeqness.shared.presentation.feature.topic.TopicPresentationComposer.Companion.LINKED_TYPE_CHARACTER
import com.dezdeqness.shared.presentation.feature.topic.model.TopicCommentPresentationModel
import com.dezdeqness.shared.presentation.feature.topic.model.TopicPresentationModel
import io.mockk.MockKAnnotations
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import money.vivid.elmslie.core.store.ElmStore
import org.junit.Before
import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MainDispatcherExtension::class)
@OptIn(ExperimentalCoroutinesApi::class)
class TopicDetailsReducerTest {

    @MockK(relaxed = true)
    private lateinit var actor: TopicDetailsActor

    @Before
    fun setup() {
        MockKAnnotations.init(this)
    }

    @Test
    fun `WHEN InitialLoad SHOULD show loading and request topic with first comments`(): Unit = runTest {
        val store = ElmStore(
            initialState = TopicDetailsNamespace.State(),
            reducer = topicDetailsReducer,
            actor = actor,
        )

        every { actor.execute(TopicDetailsNamespace.Command.LoadTopic(topicId = 42L)) } returns flow { }
        every { actor.execute(TopicDetailsNamespace.Command.LoadComments(topicId = 42L, page = 1)) } returns flow { }

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.InitialLoad(42L))

            assertEquals(
                TopicDetailsNamespace.State(
                    topicId = 42L,
                    status = TopicDetailsStatus.Loading,
                    linkedEntity = LinkedEntityState.Initial,
                    commentsLoadingPage = 1,
                ),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN OnTopicLoaded with linked anime SHOULD set loaded and request linked entity`(): Unit = runTest {
        val topic = TopicPresentationModel(
            topicId = 42L,
            title = "Title",
            userNickname = "User",
            userAvatarUrl = "avatar",
            date = "date",
            commentsCount = 0,
            contentBlocks = emptyList(),
            footerBlocks = emptyList(),
            linkedId = 10L,
            linkedType = LINKED_TYPE_ANIME,
        )

        val store = ElmStore(
            initialState = TopicDetailsNamespace.State(status = TopicDetailsStatus.Loading),
            reducer = topicDetailsReducer,
            actor = actor,
        )

        every {
            actor.execute(TopicDetailsNamespace.Command.LoadLinkedEntity(id = 10L, type = LINKED_TYPE_ANIME))
        } returns flow { }

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnTopicLoaded(topic))

            assertEquals(
                TopicDetailsNamespace.State(
                    topicId = 42L,
                    topic = topic,
                    status = TopicDetailsStatus.Loaded,
                    linkedEntity = LinkedEntityState.Loading,
                ),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN OnTopicLoaded with linked character SHOULD set loaded and request linked entity`(): Unit = runTest {
        val topic = TopicPresentationModel(
            topicId = 42L,
            title = "Title",
            userNickname = "User",
            userAvatarUrl = "avatar",
            date = "date",
            commentsCount = 0,
            contentBlocks = emptyList(),
            footerBlocks = emptyList(),
            linkedId = 246959L,
            linkedType = LINKED_TYPE_CHARACTER,
        )

        val store = ElmStore(
            initialState = TopicDetailsNamespace.State(status = TopicDetailsStatus.Loading),
            reducer = topicDetailsReducer,
            actor = actor,
        )

        every {
            actor.execute(TopicDetailsNamespace.Command.LoadLinkedEntity(id = 246959L, type = LINKED_TYPE_CHARACTER))
        } returns flow { }

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnTopicLoaded(topic))

            assertEquals(
                TopicDetailsNamespace.State(
                    topicId = 42L,
                    topic = topic,
                    status = TopicDetailsStatus.Loaded,
                    linkedEntity = LinkedEntityState.Loading,
                ),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN OnTopicLoaded without linked id SHOULD set loaded and keep linked entity empty`(): Unit = runTest {
        val topic = TopicPresentationModel(
            topicId = 42L,
            title = "Title",
            userNickname = "User",
            userAvatarUrl = "avatar",
            date = "date",
            commentsCount = 0,
            contentBlocks = emptyList(),
            footerBlocks = emptyList(),
            linkedId = null,
        )

        val store = ElmStore(
            initialState = TopicDetailsNamespace.State(status = TopicDetailsStatus.Loading),
            reducer = topicDetailsReducer,
            actor = actor,
        )

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnTopicLoaded(topic))

            assertEquals(
                TopicDetailsNamespace.State(
                    topicId = 42L,
                    topic = topic,
                    status = TopicDetailsStatus.Loaded,
                    linkedEntity = LinkedEntityState.Empty,
                ),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN OnTopicLoaded with unsupported linkedType SHOULD keep linked entity empty`(): Unit = runTest {
        val topic = TopicPresentationModel(
            topicId = 42L,
            title = "Title",
            userNickname = "User",
            userAvatarUrl = "avatar",
            date = "date",
            commentsCount = 0,
            contentBlocks = emptyList(),
            footerBlocks = emptyList(),
            linkedId = 10L,
            linkedType = "Manga",
        )

        val store = ElmStore(
            initialState = TopicDetailsNamespace.State(status = TopicDetailsStatus.Loading),
            reducer = topicDetailsReducer,
            actor = actor,
        )

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnTopicLoaded(topic))

            assertEquals(
                TopicDetailsNamespace.State(
                    topicId = 42L,
                    topic = topic,
                    status = TopicDetailsStatus.Loaded,
                    linkedEntity = LinkedEntityState.Empty,
                ),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN OnLinkedEntityLoaded SHOULD update linked entity state`(): Unit = runTest {
        val topic = mockk<TopicPresentationModel>()
        val anime = LinkedEntityUiModel.Anime(
            id = 10L,
            imageUrl = "image",
            title = "Anime",
            status = "status",
            type = "type",
        )
        val initialState = TopicDetailsNamespace.State(
            topicId = 42L,
            topic = topic,
            status = TopicDetailsStatus.Loaded,
            linkedEntity = LinkedEntityState.Loading,
        )
        val store = ElmStore(
            initialState = initialState,
            reducer = topicDetailsReducer,
            actor = actor,
        )

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnLinkedEntityLoaded(anime))

            assertEquals(
                initialState.copy(linkedEntity = LinkedEntityState.Loaded(anime)),
                awaitItem(),
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN OnTopicLoadError SHOULD show error and emit effect`(): Unit = runTest {
        val store = ElmStore(
            initialState = TopicDetailsNamespace.State(status = TopicDetailsStatus.Loading),
            reducer = topicDetailsReducer,
            actor = actor,
        )

        store.effects.test {
            store.accept(TopicDetailsNamespace.Event.OnTopicLoadError("error", Throwable()))

            assertEquals(TopicDetailsNamespace.Effect.Error, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN Refresh SHOULD reload topic and first comments keeping shown ones`(): Unit = runTest {
        val comments = listOf(comment(1L))
        val store = newStore(TopicDetailsNamespace.State(topicId = 42L, comments = comments, commentsNextPage = 3))

        every { actor.execute(TopicDetailsNamespace.Command.LoadTopic(topicId = 42L)) } returns flow { }
        every { actor.execute(TopicDetailsNamespace.Command.LoadComments(topicId = 42L, page = 1)) } returns flow { }

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.Refresh(42L))

            val state = awaitItem()
            assertEquals(comments, state.comments)
            assertEquals(1, state.commentsLoadingPage)
            cancelAndIgnoreRemainingEvents()
        }
        verify { actor.execute(TopicDetailsNamespace.Command.LoadComments(topicId = 42L, page = 1)) }
    }

    @Test
    fun `WHEN LoadMoreComments with next page SHOULD request it`(): Unit = runTest {
        val store = newStore(TopicDetailsNamespace.State(topicId = 42L, comments = listOf(comment(1L)), commentsNextPage = 2))

        every { actor.execute(TopicDetailsNamespace.Command.LoadComments(topicId = 42L, page = 2)) } returns flow { }

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.LoadMoreComments)

            assertEquals(2, awaitItem().commentsLoadingPage)
            cancelAndIgnoreRemainingEvents()
        }
        verify { actor.execute(TopicDetailsNamespace.Command.LoadComments(topicId = 42L, page = 2)) }
    }

    @Test
    fun `WHEN LoadMoreComments while loading or at the end SHOULD do nothing`(): Unit = runTest {
        listOf(
            TopicDetailsNamespace.State(topicId = 42L, commentsNextPage = 2, commentsLoadingPage = 2),
            TopicDetailsNamespace.State(topicId = 42L, commentsNextPage = null),
        ).forEach { initial ->
            val store = newStore(initial)

            store.states.drop(1).test {
                store.accept(TopicDetailsNamespace.Event.LoadMoreComments)
                expectNoEvents()
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun `WHEN next page of comments loaded SHOULD append it`(): Unit = runTest {
        val store = newStore(TopicDetailsNamespace.State(comments = listOf(comment(1L)), commentsLoadingPage = 2))

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnCommentsLoaded(page = 2, comments = listOf(comment(2L)), hasNextPage = true))

            val state = awaitItem()
            assertEquals(listOf(comment(1L), comment(2L)), state.comments)
            assertEquals(3, state.commentsNextPage)
            assertEquals(null, state.commentsLoadingPage)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN first page of comments loaded SHOULD replace shown ones`(): Unit = runTest {
        val store = newStore(TopicDetailsNamespace.State(comments = listOf(comment(1L)), commentsLoadingPage = 1))

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnCommentsLoaded(page = 1, comments = listOf(comment(5L)), hasNextPage = false))

            val state = awaitItem()
            assertEquals(listOf(comment(5L)), state.comments)
            assertEquals(null, state.commentsNextPage)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN comments of a replaced load arrive SHOULD ignore them`(): Unit = runTest {
        val store = newStore(TopicDetailsNamespace.State(comments = listOf(comment(1L)), commentsLoadingPage = 1))

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnCommentsLoaded(page = 3, comments = listOf(comment(9L)), hasNextPage = true))
            store.accept(TopicDetailsNamespace.Event.OnCommentsLoadError(page = 3, message = "error", error = Throwable()))
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `WHEN comments fail SHOULD show error and keep the page for retry`(): Unit = runTest {
        val store = newStore(TopicDetailsNamespace.State(comments = listOf(comment(1L)), commentsLoadingPage = 2))

        store.states.drop(1).test {
            store.accept(TopicDetailsNamespace.Event.OnCommentsLoadError(page = 2, message = "error", error = Throwable()))

            val state = awaitItem()
            assertEquals(true, state.isCommentsError)
            assertEquals(2, state.commentsNextPage)
            assertEquals(null, state.commentsLoadingPage)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun newStore(initial: TopicDetailsNamespace.State) = ElmStore(
        initialState = initial,
        reducer = topicDetailsReducer,
        actor = actor,
    )

    private fun comment(id: Long) = TopicCommentPresentationModel(
        id = id,
        userNickname = "User",
        userAvatarUrl = "",
        date = "",
        contentBlocks = emptyList(),
    )
}
