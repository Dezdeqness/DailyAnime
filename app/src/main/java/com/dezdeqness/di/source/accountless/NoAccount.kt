package com.dezdeqness.di.source.accountless

internal fun <T> noAccount(): Result<T> =
    Result.failure(UnsupportedOperationException("The active source has no accounts"))
