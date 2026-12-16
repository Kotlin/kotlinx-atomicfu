package kotlinx.atomicfu.benchmarks

import kotlinx.atomicfu.locks.ReentrantLock
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.SynchronousMutex
import kotlinx.atomicfu.locks.synchronized
import kotlinx.atomicfu.locks.withLock
import kotlinx.benchmark.*

@Threads(2)
@State(Scope.Benchmark)
@Warmup(time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
@Measurement(time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
open class SynchronizedObjectBenchmark {
    private var counter = 0
    private val mutex = SynchronousMutex()
    private val syncObject = SynchronizedObject()
    private val rLock = ReentrantLock()

    @Benchmark
    fun withSynchronousMutex() {
        mutex.withLock { counter++ }
    }

    @Benchmark
    fun withSynchronizedObject() {
        synchronized(syncObject) { counter++ }
    }

    @Benchmark
    fun withReentrantLock() {
        rLock.withLock { counter++ }
    }
}