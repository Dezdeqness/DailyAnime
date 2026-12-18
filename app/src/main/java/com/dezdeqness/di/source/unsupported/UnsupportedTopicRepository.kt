package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.core.Page
import com.dezdeqness.contract.topic.model.TopicCommentEntity
import com.dezdeqness.contract.topic.model.TopicEntity
import com.dezdeqness.contract.topic.repository.TopicRepository
import javax.inject.Inject

class UnsupportedTopicRepository @Inject constructor() : TopicRepository {

    override fun getTopicsByType(forumType: String, page: Int, limit: Int): Result<List<TopicEntity>> = unsupported()

    override fun getHotTopics(limit: Int): Result<List<TopicEntity>> = unsupported()

    override fun getTopicsById(id: Int): Result<TopicEntity> = unsupported()

    override fun getTopicComments(topicId: Long, page: Int, limit: Int): Result<Page<TopicCommentEntity>> =
        unsupported()
}
