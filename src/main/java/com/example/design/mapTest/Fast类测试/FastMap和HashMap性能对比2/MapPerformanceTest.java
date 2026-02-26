package com.example.design.mapTest.Fast类测试.FastMap和HashMap性能对比2;

import javolution.util.FastMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * FastMap vs HashMap 性能对比测试
 */
public class MapPerformanceTest {
    
    private static final int TEST_SIZE = 100000; // 测试数据量
    private static final int ITERATIONS = 10;    // 重复测试次数
    
    public static void main(String[] args) {
        System.out.println("========== FastMap vs HashMap 性能对比测试 ==========");
        System.out.println("测试数据量: " + TEST_SIZE);
        System.out.println("重复次数: " + ITERATIONS);
        System.out.println();
        
        // 预热JVM
        System.out.println("预热JVM...");
        warmUp();
        System.out.println("预热完成\n");
        
        // 测试1: 插入性能
        System.out.println("【测试1：插入性能】");
        testInsertPerformance();
        System.out.println();
        
        // 测试2: 查询性能
        System.out.println("【测试2：查询性能】");
        testGetPerformance();
        System.out.println();
        
        // 测试3: 遍历性能
        System.out.println("【测试3：遍历性能】");
        testIterationPerformance();
        System.out.println();
        
        // 测试4: 删除性能
        System.out.println("【测试4：删除性能】");
        testRemovePerformance();
        System.out.println();
        
        // 测试5: 混合操作性能
        System.out.println("【测试5：混合操作性能】");
        testMixedOperations();
        System.out.println();
        
        // 内存占用对比
        System.out.println("【测试6：内存占用对比】");
        testMemoryUsage();
    }
    
    /**
     * 预热JVM
     */
    private static void warmUp() {
        Map<Integer, String> warmMap1 = new HashMap<>();
        Map<Integer, String> warmMap2 = new FastMap<>();
        for (int i = 0; i < 10000; i++) {
            warmMap1.put(i, "value" + i);
            warmMap2.put(i, "value" + i);
        }
    }
    
    /**
     * 测试插入性能
     */
    private static void testInsertPerformance() {
        long hashMapTotal = 0;
        long fastMapTotal = 0;
        
        for (int i = 0; i < ITERATIONS; i++) {
            // 测试HashMap
            Map<Integer, String> hashMap = new HashMap<>();
            long start = System.nanoTime();
            for (int j = 0; j < TEST_SIZE; j++) {
                hashMap.put(j, "value" + j);
            }
            long hashMapTime = System.nanoTime() - start;
            hashMapTotal += hashMapTime;
            
            // 测试FastMap
            Map<Integer, String> fastMap = new FastMap<>();
            start = System.nanoTime();
            for (int j = 0; j < TEST_SIZE; j++) {
                fastMap.put(j, "value" + j);
            }
            long fastMapTime = System.nanoTime() - start;
            fastMapTotal += fastMapTime;
        }
        
        double hashMapAvg = hashMapTotal / (double) ITERATIONS / 1_000_000; // 转换为毫秒
        double fastMapAvg = fastMapTotal / (double) ITERATIONS / 1_000_000;
        
        System.out.printf("HashMap  平均耗时: %.2f ms\n", hashMapAvg);
        System.out.printf("FastMap  平均耗时: %.2f ms\n", fastMapAvg);
        System.out.printf("性能提升: %.2f%%\n", (hashMapAvg - fastMapAvg) / hashMapAvg * 100);
    }
    
    /**
     * 测试查询性能
     */
    private static void testGetPerformance() {
        // 准备数据
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> fastMap = new FastMap<>();
        for (int i = 0; i < TEST_SIZE; i++) {
            hashMap.put(i, "value" + i);
            fastMap.put(i, "value" + i);
        }
        
        Random random = new Random(42); // 固定种子保证测试一致性
        int[] keys = new int[TEST_SIZE / 10]; // 随机查询10%的数据
        for (int i = 0; i < keys.length; i++) {
            keys[i] = random.nextInt(TEST_SIZE);
        }
        
        long hashMapTotal = 0;
        long fastMapTotal = 0;
        
        for (int i = 0; i < ITERATIONS; i++) {
            // 测试HashMap查询
            long start = System.nanoTime();
            for (int key : keys) {
                String value = hashMap.get(key);
            }
            long hashMapTime = System.nanoTime() - start;
            hashMapTotal += hashMapTime;
            
            // 测试FastMap查询
            start = System.nanoTime();
            for (int key : keys) {
                String value = fastMap.get(key);
            }
            long fastMapTime = System.nanoTime() - start;
            fastMapTotal += fastMapTime;
        }
        
        double hashMapAvg = hashMapTotal / (double) ITERATIONS / 1_000_000;
        double fastMapAvg = fastMapTotal / (double) ITERATIONS / 1_000_000;
        
        System.out.printf("HashMap  平均耗时: %.2f ms\n", hashMapAvg);
        System.out.printf("FastMap  平均耗时: %.2f ms\n", fastMapAvg);
        System.out.printf("性能提升: %.2f%%\n", (hashMapAvg - fastMapAvg) / hashMapAvg * 100);
    }
    
    /**
     * 测试遍历性能
     */
    private static void testIterationPerformance() {
        // 准备数据
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> fastMap = new FastMap<>();
        for (int i = 0; i < TEST_SIZE; i++) {
            hashMap.put(i, "value" + i);
            fastMap.put(i, "value" + i);
        }
        
        long hashMapTotal = 0;
        long fastMapTotal = 0;
        
        for (int i = 0; i < ITERATIONS; i++) {
            // 测试HashMap遍历
            long start = System.nanoTime();
            for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
                int key = entry.getKey();
                String value = entry.getValue();
            }
            long hashMapTime = System.nanoTime() - start;
            hashMapTotal += hashMapTime;
            
            // 测试FastMap遍历
            start = System.nanoTime();
            for (Map.Entry<Integer, String> entry : fastMap.entrySet()) {
                int key = entry.getKey();
                String value = entry.getValue();
            }
            long fastMapTime = System.nanoTime() - start;
            fastMapTotal += fastMapTime;
        }
        
        double hashMapAvg = hashMapTotal / (double) ITERATIONS / 1_000_000;
        double fastMapAvg = fastMapTotal / (double) ITERATIONS / 1_000_000;
        
        System.out.printf("HashMap  平均耗时: %.2f ms\n", hashMapAvg);
        System.out.printf("FastMap  平均耗时: %.2f ms\n", fastMapAvg);
        System.out.printf("性能提升: %.2f%%\n", (hashMapAvg - fastMapAvg) / hashMapAvg * 100);
    }
    
    /**
     * 测试删除性能
     */
    private static void testRemovePerformance() {
        long hashMapTotal = 0;
        long fastMapTotal = 0;
        
        for (int i = 0; i < ITERATIONS; i++) {
            // 准备HashMap数据
            Map<Integer, String> hashMap = new HashMap<>();
            for (int j = 0; j < TEST_SIZE; j++) {
                hashMap.put(j, "value" + j);
            }
            
            // 测试HashMap删除
            long start = System.nanoTime();
            for (int j = 0; j < TEST_SIZE / 2; j++) {
                hashMap.remove(j);
            }
            long hashMapTime = System.nanoTime() - start;
            hashMapTotal += hashMapTime;
            
            // 准备FastMap数据
            Map<Integer, String> fastMap = new FastMap<>();
            for (int j = 0; j < TEST_SIZE; j++) {
                fastMap.put(j, "value" + j);
            }
            
            // 测试FastMap删除
            start = System.nanoTime();
            for (int j = 0; j < TEST_SIZE / 2; j++) {
                fastMap.remove(j);
            }
            long fastMapTime = System.nanoTime() - start;
            fastMapTotal += fastMapTime;
        }
        
        double hashMapAvg = hashMapTotal / (double) ITERATIONS / 1_000_000;
        double fastMapAvg = fastMapTotal / (double) ITERATIONS / 1_000_000;
        
        System.out.printf("HashMap  平均耗时: %.2f ms\n", hashMapAvg);
        System.out.printf("FastMap  平均耗时: %.2f ms\n", fastMapAvg);
        System.out.printf("性能提升: %.2f%%\n", (hashMapAvg - fastMapAvg) / hashMapAvg * 100);
    }
    
    /**
     * 测试混合操作性能（插入、查询、删除）
     */
    private static void testMixedOperations() {
        Random random = new Random(42);
        long hashMapTotal = 0;
        long fastMapTotal = 0;
        
        for (int i = 0; i < ITERATIONS; i++) {
            // 测试HashMap混合操作
            Map<Integer, String> hashMap = new HashMap<>();
            long start = System.nanoTime();
            for (int j = 0; j < TEST_SIZE; j++) {
                int op = random.nextInt(3);
                int key = random.nextInt(TEST_SIZE);
                if (op == 0) {
                    hashMap.put(key, "value" + key);
                } else if (op == 1) {
                    hashMap.get(key);
                } else {
                    hashMap.remove(key);
                }
            }
            long hashMapTime = System.nanoTime() - start;
            hashMapTotal += hashMapTime;
            
            // 测试FastMap混合操作
            random.setSeed(42); // 重置随机种子保证相同操作
            Map<Integer, String> fastMap = new FastMap<>();
            start = System.nanoTime();
            for (int j = 0; j < TEST_SIZE; j++) {
                int op = random.nextInt(3);
                int key = random.nextInt(TEST_SIZE);
                if (op == 0) {
                    fastMap.put(key, "value" + key);
                } else if (op == 1) {
                    fastMap.get(key);
                } else {
                    fastMap.remove(key);
                }
            }
            long fastMapTime = System.nanoTime() - start;
            fastMapTotal += fastMapTime;
        }
        
        double hashMapAvg = hashMapTotal / (double) ITERATIONS / 1_000_000;
        double fastMapAvg = fastMapTotal / (double) ITERATIONS / 1_000_000;
        
        System.out.printf("HashMap  平均耗时: %.2f ms\n", hashMapAvg);
        System.out.printf("FastMap  平均耗时: %.2f ms\n", fastMapAvg);
        System.out.printf("性能提升: %.2f%%\n", (hashMapAvg - fastMapAvg) / hashMapAvg * 100);
    }
    
    /**
     * 测试内存占用
     */
    private static void testMemoryUsage() {
        Runtime runtime = Runtime.getRuntime();
        
        // 强制GC
        System.gc();
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        
        long memBefore1 = runtime.totalMemory() - runtime.freeMemory();
        
        // 测试HashMap内存占用
        Map<Integer, String> hashMap = new HashMap<>();
        for (int i = 0; i < TEST_SIZE; i++) {
            hashMap.put(i, "value" + i);
        }
        
        long memAfter1 = runtime.totalMemory() - runtime.freeMemory();
        long hashMapMemory = memAfter1 - memBefore1;
        
        // 清理
        hashMap = null;
        System.gc();
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        
        long memBefore2 = runtime.totalMemory() - runtime.freeMemory();
        
        // 测试FastMap内存占用
        Map<Integer, String> fastMap = new FastMap<>();
        for (int i = 0; i < TEST_SIZE; i++) {
            fastMap.put(i, "value" + i);
        }
        
        long memAfter2 = runtime.totalMemory() - runtime.freeMemory();
        long fastMapMemory = memAfter2 - memBefore2;
        
        System.out.printf("HashMap  内存占用: %.2f MB\n", hashMapMemory / 1024.0 / 1024.0);
        System.out.printf("FastMap  内存占用: %.2f MB\n", fastMapMemory / 1024.0 / 1024.0);
        System.out.printf("内存节省: %.2f%%\n", (hashMapMemory - fastMapMemory) / (double) hashMapMemory * 100);
    }
}