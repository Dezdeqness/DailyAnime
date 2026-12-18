package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.forum.model.ForumEntity
import com.dezdeqness.contract.forum.repository.ForumRepository
import javax.inject.Inject

class UnsupportedForumRepository @Inject constructor() : ForumRepository {

    override fun getForums(): Result<List<ForumEntity>> = unsupported()
}
