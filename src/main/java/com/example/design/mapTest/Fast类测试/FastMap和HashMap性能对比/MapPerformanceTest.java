package com.example.design.mapTest.Fast类测试.FastMap和HashMap性能对比;

import javolution.util.FastMap;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MapPerformanceTest {
    private static final int TEST_SIZE = 10000;
    private static final int WARMUP_COUNT = 1000;

    public static void main(String[] args) {
        testBasicOperations();
        testConcurrentPerformance();
        simulateGameScenario();
        testMemoryAllocation();
    }
    
    public static void testBasicOperations() {
        // HashMap 测试
        Map<Integer, Long> hashMap = new HashMap<>();
        long startTime = System.nanoTime();
        
        // 插入测试
        for (int i = 0; i < TEST_SIZE; i++) {
            hashMap.put(i, System.currentTimeMillis());
        }
        long hashMapInsertTime = System.nanoTime() - startTime;
        
        // 查询测试
        startTime = System.nanoTime();
        for (int i = 0; i < TEST_SIZE; i++) {
            hashMap.get(i);
        }
        long hashMapQueryTime = System.nanoTime() - startTime;
        
        // FastMap 测试
        FastMap<Integer, Long> fastMap = new FastMap<>();
        startTime = System.nanoTime();
        
        for (int i = 0; i < TEST_SIZE; i++) {
            fastMap.put(i, System.currentTimeMillis());
        }
        long fastMapInsertTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < TEST_SIZE; i++) {
            fastMap.get(i);
        }
        long fastMapQueryTime = System.nanoTime() - startTime;
        
        System.out.println("HashMap 插入时间: " + hashMapInsertTime + "ns");
        System.out.println("FastMap 插入时间: " + fastMapInsertTime + "ns");
        System.out.println("HashMap 查询时间: " + hashMapQueryTime + "ns");
        System.out.println("FastMap 查询时间: " + fastMapQueryTime + "ns");
    }


    /**
     * 模拟游戏场景的测试
     */
    public static void testConcurrentPerformance() {
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // 测试 HashMap + 同步
        Map<Long, Long> syncHashMap = Collections.synchronizedMap(new HashMap<>());
        long startTime = System.nanoTime();

        List<Future<?>> futures = new ArrayList<>();
        for (int t = 0; t < 4; t++) {
            futures.add(executor.submit(() -> {
                for (int i = 0; i < 2500; i++) {
                    syncHashMap.put(Thread.currentThread().getId() * 10000 + i, System.currentTimeMillis());
                }
            }));
        }

        futures.forEach(f -> {
            try { f.get(); } catch (Exception e) {}
        });

        System.out.println("同步 HashMap 并发插入时间: " + (System.nanoTime() - startTime));

        // 测试 FastMap 并发性能
        FastMap<Long, Long> fastMap = new FastMap<>();
        startTime = System.nanoTime();

        futures.clear();
        for (int t = 0; t < 4; t++) {
            futures.add(executor.submit(() -> {
                for (int i = 0; i < 2500; i++) {
                    fastMap.put(Thread.currentThread().getId() * 10000 + i, System.currentTimeMillis());
                }
            }));
        }

        futures.forEach(f -> {
            try { f.get(); } catch (Exception e) {}
        });

        System.out.println("FastMap 并发插入时间: " + (System.nanoTime() - startTime));
        executor.shutdown();
    }

    public static void simulateGameScenario() {

        FastMap<Integer, Long> fastMap = new FastMap<>();
        Map<Integer, Long> hashMap = new HashMap<>();

        long startTime = System.nanoTime();

        // 模拟心跳检测，频繁的增删查操作
        for (int i = 0; i < 1000; i++) {
            // 添加PVP目标
            fastMap.put(i % 10, System.currentTimeMillis());

            // 模拟心跳中检查过期目标
            Iterator<Integer> iterator = fastMap.keySet().iterator();
            while (iterator.hasNext()) {
                Integer key = iterator.next();
                if (System.currentTimeMillis() - fastMap.get(key) > 30000) { // 30秒超时
                    iterator.remove();
                }
            }
        }

        long fastMapTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            hashMap.put(i % 10, System.currentTimeMillis());

            Iterator<Integer> iterator = hashMap.keySet().iterator();
            while (iterator.hasNext()) {
                Integer key = iterator.next();
                if (System.currentTimeMillis() - hashMap.get(key) > 30000) {
                    iterator.remove();
                }
            }
        }

        long hashMapTime = System.nanoTime() - startTime;

        System.out.println("游戏场景 - FastMap 时间: " + fastMapTime + "ns");
        System.out.println("游戏场景 - HashMap 时间: " + hashMapTime + "ns");
    }


    public static void testMemoryAllocation() {
        Runtime runtime = Runtime.getRuntime();

        // 预热
        for (int i = 0; i < WARMUP_COUNT; i++) {
            new HashMap<Integer, Long>();
        }

        long beforeMemory = runtime.totalMemory() - runtime.freeMemory();
        List<Map<Integer, Long>> hashMaps = new ArrayList<>();
        for (int i = 0; i < TEST_SIZE; i++) {
            hashMaps.add(new HashMap<>());
        }
        long hashMapMemory = runtime.totalMemory() - runtime.freeMemory() - beforeMemory;

        // 预热
        for (int i = 0; i < WARMUP_COUNT; i++) {
            new FastMap<Integer, Long>();
        }

        beforeMemory = runtime.totalMemory() - runtime.freeMemory();
        List<FastMap<Integer, Long>> fastMaps = new ArrayList<>();
        for (int i = 0; i < TEST_SIZE; i++) {
            fastMaps.add(new FastMap<>());
        }
        long fastMapMemory = runtime.totalMemory() - runtime.freeMemory() - beforeMemory;

        System.out.println("HashMap 内存占用: " + hashMapMemory + " bytes");
        System.out.println("FastMap 内存占用: " + fastMapMemory + " bytes");
    }
}
