package kotlinx.atomicfu.benchmarks

import kotlinx.atomicfu.locks.ReentrantLock
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.SynchronousMutex
import kotlinx.atomicfu.locks.synchronized
import kotlinx.atomicfu.locks.withLock
import kotlinx.benchmark.*

abstract class SynchronizationBenchmarkBase {
    protected var counter = 0
    protected val mutex = SynchronousMutex()
    protected val syncObject = SynchronizedObject()
    protected val rLock = ReentrantLock()
}

@Threads(2)
@State(Scope.Benchmark)
@Warmup(time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
@Measurement(time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
open class SynchronizedObjectBenchmark : SynchronizationBenchmarkBase() {
    @Benchmark
    fun withSynchronousMutex(bh: Blackhole) {
        mutex.withLock { bh.consume(counter++) }
    }

    @Benchmark
    fun withSynchronizedObject(bh: Blackhole) {
        synchronized(syncObject) { bh.consume(counter++) }
    }

    @Benchmark
    fun withReentrantLock(bh: Blackhole) {
        rLock.withLock { bh.consume(counter++) }
    }
}

@Threads(8)
@State(Scope.Benchmark)
@Warmup(time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
@Measurement(time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
open class ReentrantLockAcquisitionBenchmark : SynchronizationBenchmarkBase() {
    @Benchmark
    fun withSynchronousMutex(bh: Blackhole) {
        mutex.withLock {
            mutex.withLock {
                bh.consume(counter++)
            }
        }
    }

    @Benchmark
    fun withSynchronizedObject(bh: Blackhole) {
        synchronized(syncObject) {
            synchronized(syncObject) {
                bh.consume(counter++)
            }
        }
    }

    @Benchmark
    fun withReentrantLock(bh: Blackhole) {
        rLock.withLock {
            rLock.withLock {
                bh.consume(counter++)
            }
        }
    }
}