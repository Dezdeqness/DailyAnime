package com.dezdeqness.architecture.util

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class Switcher {

    private var currentJob: Job? = null
    private val lock = Mutex()

    fun <T : Any> switch(action: () -> Flow<T>): Flow<T> = channelFlow {
        val job = launch(start = CoroutineStart.LAZY) { action().collect { send(it) } }
        lock.withLock {
            currentJob?.cancelAndJoin()
            currentJob = job
        }
        job.start()
    }
}
