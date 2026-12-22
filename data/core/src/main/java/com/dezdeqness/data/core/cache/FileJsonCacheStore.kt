package com.dezdeqness.data.core.cache

import com.dezdeqness.foundation.coroutines.CoroutineDispatcherProvider
import java.io.File
import kotlinx.coroutines.withContext
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class FileJsonCacheStore(
    private val directory: File,
    private val dispatcherProvider: CoroutineDispatcherProvider,
) : JsonCacheStore {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun <T> read(key: String, serializer: KSerializer<T>): T? = withContext(dispatcherProvider.io()) {
        runCatching { json.decodeFromString(serializer, fileFor(key).readText()) }.getOrNull()
    }

    override suspend fun <T> write(key: String, value: T, serializer: KSerializer<T>) {
        withContext(dispatcherProvider.io()) {
            runCatching {
                directory.mkdirs()
                fileFor(key).writeText(json.encodeToString(serializer, value))
            }
        }
    }

    override suspend fun remove(key: String) {
        withContext(dispatcherProvider.io()) { fileFor(key).delete() }
    }

    private fun fileFor(key: String) = directory.resolve("$key.json")
}
