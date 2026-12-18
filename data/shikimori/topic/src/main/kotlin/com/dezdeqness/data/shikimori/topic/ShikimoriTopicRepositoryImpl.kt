package com.dezdeqness.data.shikimori.topic

import com.dezdeqness.contract.topic.repository.TopicRepository
import javax.inject.Inject

internal class ShikimoriTopicRepositoryImpl @Inject constructor(
    private val topicRemoteDataSource: ShikimoriTopicRemoteDataSource,
) : TopicRepository {

    override fun getTopicsByType(forumType: String, page: Int, limit: Int) =
        topicRemoteDataSource.getTopics(forumType = forumType, page = page, limit = limit)

    override fun getHotTopics(limit: Int) = topicRemoteDataSource.getHotTopics(limit = limit)

    override fun getTopicsById(id: Int) = topicRemoteDataSource.getTopicsById(id = id)

    override fun getTopicComments(topicId: Long, page: Int, limit: Int) =
        topicRemoteDataSource.getTopicComments(topicId = topicId, page = page, limit = limit)
}
