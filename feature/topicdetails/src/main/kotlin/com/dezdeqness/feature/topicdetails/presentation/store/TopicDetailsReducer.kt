package com.dezdeqness.feature.topicdetails.presentation.store

import com.dezdeqness.feature.topicdetails.presentation.models.LinkedEntityState
import com.dezdeqness.shared.presentation.feature.topic.TopicPresentationComposer.Companion.LINKED_TYPE_ANIME
import com.dezdeqness.shared.presentation.feature.topic.TopicPresentationComposer.Companion.LINKED_TYPE_CHARACTER
import money.vivid.elmslie.core.store.StateReducer

private val SUPPORTED_LINKED_TYPES = setOf(LINKED_TYPE_ANIME, LINKED_TYPE_CHARACTER)

val topicDetailsReducer = object :
    StateReducer<
        TopicDetailsNamespace.Event,
        TopicDetailsNamespace.State,
        TopicDetailsNamespace.Effect,
        TopicDetailsNamespace.Command,
        >() {
    override fun Result.reduce(event: TopicDetailsNamespace.Event) {
        when (event) {
            is TopicDetailsNamespace.Event.InitialLoad -> {
                state {
                    state.copy(
                        topicId = event.topicId,
                        topic = null,
                        linkedEntity = LinkedEntityState.Initial,
                        status = TopicDetailsStatus.Loading,
                        isPullDownRefreshing = false,
                        comments = emptyList(),
                        commentsNextPage = null,
                        commentsLoadingPage = FIRST_COMMENTS_PAGE,
                        isCommentsError = false,
                    )
                }
                commands {
                    +TopicDetailsNamespace.Command.LoadTopic(event.topicId)
                    +TopicDetailsNamespace.Command.LoadComments(event.topicId, FIRST_COMMENTS_PAGE)
                }
            }

            is TopicDetailsNamespace.Event.Refresh -> {
                state {
                    state.copy(
                        topicId = event.topicId,
                        linkedEntity = LinkedEntityState.Initial,
                        isPullDownRefreshing = true,
                        commentsLoadingPage = FIRST_COMMENTS_PAGE,
                        isCommentsError = false,
                    )
                }
                commands {
                    +TopicDetailsNamespace.Command.LoadTopic(event.topicId)
                    +TopicDetailsNamespace.Command.LoadComments(event.topicId, FIRST_COMMENTS_PAGE)
                }
            }

            is TopicDetailsNamespace.Event.OnTopicLoaded -> {
                val linkedId = event.topic.linkedId
                val linkedType = event.topic.linkedType
                val shouldLoadLinked = linkedId != null && linkedType in SUPPORTED_LINKED_TYPES

                state {
                    state.copy(
                        topic = event.topic,
                        topicId = event.topic.topicId,
                        linkedEntity = if (shouldLoadLinked) LinkedEntityState.Loading else LinkedEntityState.Empty,
                        status = TopicDetailsStatus.Loaded,
                        isPullDownRefreshing = false,
                    )
                }
                if (shouldLoadLinked && linkedType != null) {
                    commands {
                        +TopicDetailsNamespace.Command.LoadLinkedEntity(
                            id = linkedId,
                            type = linkedType,
                        )
                    }
                }
            }

            is TopicDetailsNamespace.Event.OnTopicLoadError -> {
                state {
                    state.copy(
                        status = TopicDetailsStatus.Error,
                        isPullDownRefreshing = false,
                    )
                }
                effects { +TopicDetailsNamespace.Effect.Error }
            }

            is TopicDetailsNamespace.Event.OnLinkedEntityLoaded -> {
                state {
                    state.copy(
                        linkedEntity = LinkedEntityState.Loaded(event.entity),
                    )
                }
            }

            TopicDetailsNamespace.Event.LoadMoreComments -> {
                val page = state.commentsNextPage ?: return
                if (state.commentsLoadingPage != null) return

                state {
                    state.copy(
                        commentsLoadingPage = page,
                        isCommentsError = false,
                    )
                }
                commands { +TopicDetailsNamespace.Command.LoadComments(state.topicId, page) }
            }

            is TopicDetailsNamespace.Event.OnCommentsLoaded -> {
                if (event.page != state.commentsLoadingPage) return

                state {
                    state.copy(
                        comments = if (event.page == FIRST_COMMENTS_PAGE) {
                            event.comments
                        } else {
                            state.comments + event.comments
                        },
                        commentsNextPage = if (event.hasNextPage) event.page + 1 else null,
                        commentsLoadingPage = null,
                    )
                }
            }

            is TopicDetailsNamespace.Event.OnCommentsLoadError -> {
                if (event.page != state.commentsLoadingPage) return

                state {
                    state.copy(
                        commentsNextPage = event.page,
                        commentsLoadingPage = null,
                        isCommentsError = true,
                    )
                }
            }

            is TopicDetailsNamespace.Event.OnLinkedEntityLoadError -> {
                state {
                    state.copy(
                        linkedEntity = LinkedEntityState.Empty,
                    )
                }
            }
        }
    }
}
