package com.interview.practice.concurrency;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;


@DisplayName("Concurrency Problems Test Suite")
class ConcurrencyProblemsTest {

    @Test
    @DisplayName("Test 1: ThreadSafeCounter with concurrent increments")
    @Timeout(5)
    void testThreadSafeCounter() throws InterruptedException {
        ConcurrencyProblems.ThreadSafeCounter counter = new ConcurrencyProblems.ThreadSafeCounter();
        int threadCount = 10;
        int incrementsPerThread = 1000;
        
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    counter.increment();
                }
                latch.countDown();
            });
        }
        
        latch.await();
        executor.shutdown();
        
        assertThat(counter.getCount()).isEqualTo(threadCount * incrementsPerThread);
    }

    @Test
    @DisplayName("Test 2: BoundedBlockingQueue - basic operations")
    @Timeout(5)
    void testBoundedBlockingQueue() throws InterruptedException {
        ConcurrencyProblems.BoundedBlockingQueue<Integer> queue = 
                new ConcurrencyProblems.BoundedBlockingQueue<>(3);
        
        queue.put(1);
        queue.put(2);
        queue.put(3);
        
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.take()).isEqualTo(1);
        assertThat(queue.take()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(1);
    }

    @Test
    @DisplayName("Test 2: BoundedBlockingQueue - blocking behavior")
    @Timeout(5)
    void testBoundedBlockingQueue_Blocking() throws InterruptedException {
        ConcurrencyProblems.BoundedBlockingQueue<Integer> queue = 
                new ConcurrencyProblems.BoundedBlockingQueue<>(2);
        
        CompletableFuture.runAsync(() -> {
            try {
                queue.put(1);
                queue.put(2);
                Thread.sleep(100);
                queue.put(3); // Should block until space available
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        Thread.sleep(50);
        assertThat(queue.size()).isEqualTo(2);
        
        queue.take(); // Make space
        Thread.sleep(150);
        assertThat(queue.size()).isEqualTo(2); // Third item should be added
    }

    @Test
    @DisplayName("Test 3: ReadWriteCache - concurrent reads and writes")
    @Timeout(5)
    void testReadWriteCache() throws InterruptedException {
        ConcurrencyProblems.ReadWriteCache<String, Integer> cache = 
                new ConcurrencyProblems.ReadWriteCache<>();
        
        cache.put("key1", 100);
        cache.put("key2", 200);
        
        int threadCount = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        
        // Multiple concurrent reads
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                Integer value = cache.get("key1");
                assertThat(value).isEqualTo(100);
                latch.countDown();
            });
        }
        
        latch.await();
        executor.shutdown();
    }

    @Test
    @DisplayName("Test 4: SimpleThreadPool - task execution")
    @Timeout(5)
    void testSimpleThreadPool() throws Exception {
        ConcurrencyProblems.SimpleThreadPool pool = 
                new ConcurrencyProblems.SimpleThreadPool(3);
        
        CompletableFuture<Integer> future1 = pool.submit(() -> 10 + 20);
        CompletableFuture<Integer> future2 = pool.submit(() -> 30 + 40);
        CompletableFuture<String> future3 = pool.submit(() -> "Hello");
        
        assertThat(future1.get()).isEqualTo(30);
        assertThat(future2.get()).isEqualTo(70);
        assertThat(future3.get()).isEqualTo("Hello");
        
        pool.shutdown();
    }

    @Test
    @DisplayName("Test 5: RateLimiter - allows requests within limit")
    @Timeout(5)
    void testRateLimiter() throws InterruptedException {
        ConcurrencyProblems.RateLimiter limiter = 
                new ConcurrencyProblems.RateLimiter(5, 1000); // 5 requests per second
        
        // First 5 should succeed
        for (int i = 0; i < 5; i++) {
            assertThat(limiter.tryAcquire()).isTrue();
        }
        
        // 6th should fail (rate limit exceeded)
        assertThat(limiter.tryAcquire()).isFalse();
    }

    @Test
    @DisplayName("Test 5: RateLimiter - blocking acquire")
    @Timeout(5)
    void testRateLimiter_Acquire() throws InterruptedException {
        ConcurrencyProblems.RateLimiter limiter = 
                new ConcurrencyProblems.RateLimiter(2, 500);
        
        limiter.acquire(); // 1st request
        limiter.acquire(); // 2nd request
        
        long start = System.currentTimeMillis();
        limiter.acquire(); // Should block until window resets
        long duration = System.currentTimeMillis() - start;
        
        assertThat(duration).isGreaterThanOrEqualTo(400); // Should wait ~500ms
    }

    @Test
    @DisplayName("Test 6: CustomBarrier - synchronizes threads")
    @Timeout(5)
    void testCustomBarrier() throws InterruptedException {
        int parties = 5;
        ConcurrencyProblems.CustomBarrier barrier = 
                new ConcurrencyProblems.CustomBarrier(parties);
        
        AtomicInteger counter = new AtomicInteger(0);
        ExecutorService executor = Executors.newFixedThreadPool(parties);
        CountDownLatch latch = new CountDownLatch(parties);
        
        for (int i = 0; i < parties; i++) {
            final int threadNum = i;
            executor.submit(() -> {
                try {
                    Thread.sleep(threadNum * 50); // Stagger arrivals
                    counter.incrementAndGet();
                    barrier.await(); // All should wait here
                    // After barrier, all threads proceed together
                    latch.countDown();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        latch.await();
        assertThat(counter.get()).isEqualTo(parties);
        executor.shutdown();
    }

    @Test
    @DisplayName("Test 7: ParallelTaskExecutor - processes in parallel")
    @Timeout(5)
    void testParallelTaskExecutor() {
        ConcurrencyProblems.ParallelTaskExecutor executor = 
                new ConcurrencyProblems.ParallelTaskExecutor();
        
        List<Integer> inputs = IntStream.range(1, 11).boxed().toList();
        
        List<Integer> results = executor.executeInParallel(
                inputs,
                x -> x * 2,
                4 // Use 4 threads
        );
        
        assertThat(results)
                .hasSize(10)
                .containsExactlyInAnyOrder(2, 4, 6, 8, 10, 12, 14, 16, 18, 20);
    }

    @Test
    @DisplayName("Test 8: ProducerConsumerQueue - basic flow")
    @Timeout(5)
    void testProducerConsumerQueue() throws InterruptedException {
        ConcurrencyProblems.ProducerConsumerQueue<Integer> queue = 
                new ConcurrencyProblems.ProducerConsumerQueue<>(5);
        
        List<Integer> consumed = new CopyOnWriteArrayList<>();
        
        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    queue.produce(i);
                    Thread.sleep(10);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    consumed.add(queue.consume());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        producer.start();
        consumer.start();
        
        producer.join();
        consumer.join();
        
        assertThat(consumed).containsExactly(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    }

    @Test
    @DisplayName("Test 9: LRUCache - eviction policy")
    @Timeout(5)
    void testLRUCache() {
        ConcurrencyProblems.LRUCache<String, Integer> cache = 
                new ConcurrencyProblems.LRUCache<>(3);
        
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 3);
        
        assertThat(cache.get("a")).isEqualTo(1);
        assertThat(cache.get("b")).isEqualTo(2);
        
        cache.put("d", 4); // Should evict "c" (least recently used)
        
        assertThat(cache.get("c")).isNull();
        assertThat(cache.get("a")).isEqualTo(1);
        assertThat(cache.get("b")).isEqualTo(2);
        assertThat(cache.get("d")).isEqualTo(4);
    }

    @Test
    @DisplayName("Test 10: ConnectionPool - limits concurrent connections")
    @Timeout(5)
    void testConnectionPool() throws InterruptedException {
        ConcurrencyProblems.ConnectionPool pool = 
                new ConcurrencyProblems.ConnectionPool(3);
        
        ConcurrencyProblems.Connection conn1 = pool.acquire();
        ConcurrencyProblems.Connection conn2 = pool.acquire();
        ConcurrencyProblems.Connection conn3 = pool.acquire();
        
        assertThat(pool.getAvailableConnections()).isEqualTo(0);
        
        pool.release(conn1);
        assertThat(pool.getAvailableConnections()).isEqualTo(1);
        
        ConcurrencyProblems.Connection conn4 = pool.acquire();
        assertThat(pool.getAvailableConnections()).isEqualTo(0);
    }

    @Test
    @DisplayName("Test 10: ConnectionPool - blocking when pool exhausted")
    @Timeout(5)
    void testConnectionPool_Blocking() throws Exception {
        ConcurrencyProblems.ConnectionPool pool = 
                new ConcurrencyProblems.ConnectionPool(2);
        
        ConcurrencyProblems.Connection conn1 = pool.acquire();
        ConcurrencyProblems.Connection conn2 = pool.acquire();
        
        CompletableFuture<ConcurrencyProblems.Connection> futureConn = 
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return pool.acquire(); // Should block
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
        
        Thread.sleep(100);
        assertThat(futureConn.isDone()).isFalse();
        
        pool.release(conn1); // Release connection
        Thread.sleep(100);
        
        assertThat(futureConn.isDone()).isTrue();
        assertThat(futureConn.get()).isNotNull();
    }
}
