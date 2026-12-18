package com.dezdeqness.di.source.unsupported

import com.dezdeqness.contract.user.model.AccountEntity
import com.dezdeqness.contract.user.repository.UserRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class UnsupportedUserRepository @Inject constructor() : UserRepository {

    override fun getProfileRemote(): Result<AccountEntity> = unsupported()

    override fun getProfileDetails(): Flow<Result<AccountEntity>> = flowOf(unsupported())

    override fun getProfileLocal(): AccountEntity? = null

    override fun saveProfileLocal(accountEntity: AccountEntity) = Unit

    override fun deleteAccountLocal() = Unit

    override fun clearUserCookie() = Unit
}
