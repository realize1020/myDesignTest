package com.example.design.distributeLock;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Slf4j
public class LockPressureTest {

    @Autowired
    private StringRedisTemplate redisTemplate;
    
    /**
     * 持续压力测试
     */
    void continuousPressureTest() {
        String baseLockKey = "pressure_test_lock";
        int segmentCount = 16;
        int totalRequests = 10000;
        int concurrentThreads = 100;
        
        ExecutorService executor = Executors.newFixedThreadPool(concurrentThreads);
        CountDownLatch latch = new CountDownLatch(totalRequests);
        
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < totalRequests; i++) {
            final int requestIndex = i;
            executor.submit(() -> {
                JedisMultiSegmentLock lock = new JedisMultiSegmentLock(redisTemplate,
                    baseLockKey + "_" + (requestIndex % 10), // 使用不同的锁key以避免完全竞争
                    "request_" + requestIndex, 
                    segmentCount
                );
                
                try {
                    if (lock.tryLock(3, TimeUnit.SECONDS)) {
                        // 模拟业务操作
                        Thread.sleep(5);
                    } else {
                        log.warn("获取锁失败: {}", requestIndex);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    try {
                        lock.unlock();
                    } catch (Exception e) {
                        log.error("释放锁异常", e);
                    }
                    latch.countDown();
                }
            });
        }
        
        try {
            latch.await();
            long endTime = System.currentTimeMillis();
            long totalTime = endTime - startTime;
            
            log.info("压力测试完成 - 总请求数: {}, 耗时: {}ms, 吞吐量: {} TPS",
                    totalRequests, totalTime, (totalRequests * 1000.0) / totalTime);
                    
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            executor.shutdown();
        }
    }
}
