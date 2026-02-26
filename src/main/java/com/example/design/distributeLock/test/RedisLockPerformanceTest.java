package com.example.design.distributeLock.test;

import cn.hutool.core.thread.ThreadUtil;
import com.example.design.distributeLock.JedisMultiSegmentLock;
import com.example.design.distributeLock.UUIDUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@SpringBootTest
@Slf4j
public class RedisLockPerformanceTest {
    
    private static final String BASE_LOCK_KEY = "performance_test_lock";
    private static final int WARMUP_ITERATIONS = 100;
    private static final int TEST_ITERATIONS = 100;
    private static final int[] CONCURRENCY_LEVELS = {10, 50, 100, 200, 500};
    private static final int[] SEGMENT_COUNTS = {1, 2, 4, 8, 16, 32};

    @Autowired
    private StringRedisTemplate redisTemplate;
    
//    public static void main(String[] args) throws InterruptedException {
//        log.info("开始Redis分布式锁性能测试...");
//
//        // 预热测试
//        //warmupTest();
//
//        // 单锁性能测试
//        testSingleLock();
//
//        // 分段锁性能测试
//        //testMultiSegmentLock();
//
//        log.info("性能测试完成！");
//    }
    
    void warmupTest() throws InterruptedException {
        log.info("开始预热测试...");
        
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            String lockKey = BASE_LOCK_KEY + "_warmup_" + i;
            String requestId = UUIDUtil.uuid();
            
            // 测试单锁
            JedisSingleLock singleLock = new JedisSingleLock(redisTemplate,lockKey, requestId);
            try {
                if (singleLock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                    ThreadUtil.sleep(1);
                }
            } finally {
                singleLock.unlock();
            }
            
            // 测试分段锁
            JedisMultiSegmentLock segmentLock = new JedisMultiSegmentLock(redisTemplate,lockKey, requestId, 4);
            try {
                if (segmentLock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                    ThreadUtil.sleep(1);
                }
            } finally {
                segmentLock.unlock();
            }
        }
        
        log.info("预热测试完成");
    }

    @Test
    void testSingleLock() throws InterruptedException {
        log.info("\n========== 单锁性能测试 ==========");
        
        for (int concurrency : CONCURRENCY_LEVELS) {
            log.info("\n--- 并发数: {} ---", concurrency);
            
            AtomicLong totalTime = new AtomicLong(0);
            AtomicInteger successCount = new AtomicInteger(0);
            AtomicInteger failCount = new AtomicInteger(0);
            
            ExecutorService executor = Executors.newFixedThreadPool(concurrency);
            CountDownLatch latch = new CountDownLatch(concurrency);
            
            long startTime = System.currentTimeMillis();
            
            for (int i = 0; i < concurrency; i++) {
                final int threadId = i;
                executor.submit(() -> {
                    String lockKey = BASE_LOCK_KEY + "_single_" + threadId;
                    String requestId = UUIDUtil.uuid();
                    
                    JedisSingleLock lock = new JedisSingleLock(redisTemplate,lockKey, requestId);
                    
                    for (int j = 0; j < TEST_ITERATIONS / concurrency; j++) {
                        long operationStart = System.currentTimeMillis();
                        
                        try {
                            if (lock.tryLock(100, TimeUnit.MILLISECONDS)) {
                                // 模拟业务操作
                                ThreadUtil.sleep(1);
                                successCount.incrementAndGet();
                                lock.unlock();
                            } else {
                                failCount.incrementAndGet();
                            }
                        } catch (Exception e) {
                            failCount.incrementAndGet();
                        }
                        
                        long operationEnd = System.currentTimeMillis();
                        totalTime.addAndGet(operationEnd - operationStart);
                    }
                    
                    latch.countDown();
                });
            }
            
            latch.await();
            executor.shutdown();
            
            long endTime = System.currentTimeMillis();
            long totalDuration = endTime - startTime;
            
            printTestResults("单锁", concurrency, 1, totalDuration, successCount.get(), failCount.get(), totalTime.get());
        }
    }

    @Test
    void testMultiSegmentLock() throws InterruptedException {
        log.info("\n========== 分段锁性能测试 ==========");
        
        for (int concurrency : CONCURRENCY_LEVELS) {
            for (int segments : SEGMENT_COUNTS) {
                log.info("\n--- 并发数: {}, 分段数: {} ---", concurrency, segments);
                
                AtomicLong totalTime = new AtomicLong(0);
                AtomicInteger successCount = new AtomicInteger(0);
                AtomicInteger failCount = new AtomicInteger(0);
                
                ExecutorService executor = Executors.newFixedThreadPool(concurrency);
                CountDownLatch latch = new CountDownLatch(concurrency);
                
                long startTime = System.currentTimeMillis();
                
                for (int i = 0; i < concurrency; i++) {
                    final int threadId = i;
                    executor.submit(() -> {
                        String lockKey = BASE_LOCK_KEY + "_segment_" + threadId;
                        String requestId = UUIDUtil.uuid();
                        
                        JedisMultiSegmentLock lock = new JedisMultiSegmentLock(redisTemplate,lockKey, requestId, segments);
                        
                        for (int j = 0; j < TEST_ITERATIONS / concurrency; j++) {
                            long operationStart = System.currentTimeMillis();
                            
                            try {
                                if (lock.tryLock(100, TimeUnit.MILLISECONDS)) {
                                    // 模拟业务操作
                                    ThreadUtil.sleep(1);
                                    successCount.incrementAndGet();
                                    lock.unlock();
                                } else {
                                    failCount.incrementAndGet();
                                }
                            } catch (Exception e) {
                                failCount.incrementAndGet();
                            }
                            
                            long operationEnd = System.currentTimeMillis();
                            totalTime.addAndGet(operationEnd - operationStart);
                        }
                        
                        latch.countDown();
                    });
                }
                
                latch.await();
                executor.shutdown();
                
                long endTime = System.currentTimeMillis();
                long totalDuration = endTime - startTime;
                
                printTestResults("分段锁", concurrency, segments, totalDuration, successCount.get(), failCount.get(), totalTime.get());
            }
        }
    }
    
    private static void printTestResults(String lockType, int concurrency, int segments, 
                                        long totalDuration, int successCount, int failCount, long totalTime) {
        double tps = (double) successCount / (totalDuration / 1000.0);
        double avgTime = (double) totalTime / successCount;
        double successRate = (double) successCount / (successCount + failCount) * 100;
        
        log.info("{}测试结果:", lockType);
        log.info("  并发数: {}", concurrency);
        if ("分段锁".equals(lockType)) {
            log.info("  分段数: {}", segments);
        }
        log.info("  总耗时: {} ms", totalDuration);
        log.info("  成功次数: {}", successCount);
        log.info("  失败次数: {}", failCount);
        log.info("  成功率: {}%", successRate);
        log.info("  平均耗时: {} ms", avgTime);
        log.info("  吞吐量(TPS): {}", tps);
        log.info("  总操作时间: {} ms", totalTime);
    }
}