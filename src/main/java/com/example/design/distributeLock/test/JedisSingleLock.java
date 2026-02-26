package com.example.design.distributeLock.test;

import com.example.design.distributeLock.InnerLock;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

@Slf4j
@Data
public class JedisSingleLock implements Lock {

    private Thread thread;
    private volatile boolean isLocked = false;
    private InnerLock innerLock;
    
    public static final int DEFAULT_TIMEOUT = 2000;
    
    public JedisSingleLock(StringRedisTemplate redisTemplate, String lockKey, String requestId) {
        this.innerLock = new InnerLock(redisTemplate,lockKey, requestId);
    }

    @Override
    public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
        // 本地可重入
        if (isLocked && thread == Thread.currentThread()) {
            return true;
        }
        
        long expire = unit != null ? unit.toMillis(time) : DEFAULT_TIMEOUT;
        boolean locked = innerLock.lock(expire);
        
        if (locked) {
            isLocked = true;
            thread = Thread.currentThread();
        }
        
        return locked;
    }

    @Override
    public void lock() {
        throw new IllegalStateException("方法 'lock' 尚未实现!");
    }

    @Override
    public void unlock() {
        if (isLocked && thread == Thread.currentThread()) {
            innerLock.unlock();
            isLocked = false;
            thread = null;
        }
    }

    @Override
    public Condition newCondition() {
        throw new IllegalStateException("方法 'newCondition' 尚未实现!");
    }

    @Override
    public void lockInterruptibly() throws InterruptedException {
        throw new IllegalStateException("方法 'lockInterruptibly' 尚未实现!");
    }

    @Override
    public boolean tryLock() {
        throw new IllegalStateException("方法 'tryLock' 尚未实现!");
    }
}