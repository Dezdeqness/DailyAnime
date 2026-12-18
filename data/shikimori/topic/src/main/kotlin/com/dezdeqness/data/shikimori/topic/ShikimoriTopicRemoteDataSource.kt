package com.dezdeqness.data.shikimori.topic

import com.dezdeqness.contract.core.Page
import com.dezdeqness.contract.topic.model.TopicCommentEntity
import com.dezdeqness.contract.topic.model.TopicEntity

internal interface ShikimoriTopicRemoteDataSource {

    fun getTopics(forumType: String, page: Int, limit: Int): Result<List<TopicEntity>>
    fun getHotTopics(limit: Int): Result<List<TopicEntity>>
    fun getTopicsById(id: Int): Result<TopicEntity>
    fun getTopicComments(topicId: Long, page: Int, limit: Int): Result<Page<TopicCommentEntity>>
}
