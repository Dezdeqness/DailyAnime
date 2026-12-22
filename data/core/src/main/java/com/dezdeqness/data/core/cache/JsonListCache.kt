package com.dezdeqness.data.core.cache

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onSubscription
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

class JsonListCache<T>(
    private val name: String,
    private val store: JsonCacheStore,
    itemSerializer: KSerializer<T>,
) {

    private val serializer = Entry.serializer(itemSerializer)
    private val changedKeys = MutableSharedFlow<String>()
    private val mutex = Mutex()

    fun observe(key: String): Flow<List<T>?> = changedKeys
        .onSubscription { emit(key) }
        .filter { it == key }
        .map { get(key) }

    suspend fun get(key: String): List<T>? = read(key)?.items

    suspend fun put(key: String, items: List<T>) {
        mutex.withLock { store.write(fileKey(key), Entry(System.currentTimeMillis(), items), serializer) }
        changedKeys.emit(key)
    }

    suspend fun remove(key: String) {
        mutex.withLock { store.remove(fileKey(key)) }
        changedKeys.emit(key)
    }

    suspend fun isFresh(key: String, ttlMillis: Long): Boolean {
        val savedAt = read(key)?.savedAt ?: return false
        return System.currentTimeMillis() - savedAt in 0 until ttlMillis
    }

    private suspend fun read(key: String) = mutex.withLock { store.read(fileKey(key), serializer) }

    private fun fileKey(key: String) = "${name}_$key"

    @Serializable
    private data class Entry<T>(val savedAt: Long, val items: List<T>)
}
