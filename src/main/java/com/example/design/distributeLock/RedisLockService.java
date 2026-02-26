package com.example.design.distributeLock;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.locks.Lock;

@Slf4j
@Data
@Service
public class RedisLockService {

    private static final ThreadLocal<String> REQUEST_ID = ThreadLocal.withInitial(UUIDUtil::uuid);


    //分段锁的 默认分段
    public static final int SEGMENT_DEFAULT = 10;

    @Autowired
    private StringRedisTemplate redisTemplate;

    public RedisLockService() {
    }


    //获取锁
    public Lock getLock(String lockKey, String requestId) {
        JedisLock lock = new JedisLock(redisTemplate,lockKey, requestId);
        return lock;
    }

    //获取分段锁
    public JedisMultiSegmentLock getSegmentLock(String lockKey, String requestId, int segAmount) {
        JedisMultiSegmentLock lock = new JedisMultiSegmentLock(redisTemplate,lockKey, requestId, segAmount);
        return lock;
    }

    public static String getDefaultRequestId() {
        return REQUEST_ID.get();
    }

}
