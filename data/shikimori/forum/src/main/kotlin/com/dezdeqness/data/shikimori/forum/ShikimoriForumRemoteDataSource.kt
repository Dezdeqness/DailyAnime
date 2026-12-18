package com.dezdeqness.data.shikimori.forum

import com.dezdeqness.contract.forum.model.ForumEntity

internal interface ShikimoriForumRemoteDataSource {

    fun getForums(): Result<List<ForumEntity>>
}
