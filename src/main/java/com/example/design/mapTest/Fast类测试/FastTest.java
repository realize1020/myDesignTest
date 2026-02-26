package com.example.design.mapTest.Fast类测试;

import cn.hutool.core.lang.hash.Hash;
import javolution.util.FastMap;
import org.openjdk.jol.info.ClassLayout;
import org.openjdk.jol.info.GraphLayout;

import java.util.HashMap;
import java.util.Map;

public class FastTest {
    public static void main(String[] args) {
        testFastMap();
    }

    private static void testFastMap() {
        /**
         * 与玩家相关的战斗时间映射（发生战斗的玩家userID：时间点）
         */
        FastMap<Integer,Long> pvpTargetTable =new FastMap<>();
        pvpTargetTable.put(1001, System.currentTimeMillis());
        pvpTargetTable.put(1002, System.currentTimeMillis());
        System.out.println("FastMap内容：");
        for (Integer key : pvpTargetTable.keySet()) {
            System.out.println("Key: " + key + ", Value: " + pvpTargetTable.get(key));
        }

        //*********首尾数据获取不生效******************
        System.out.println("尾部KEY："+pvpTargetTable.tail().getKey());
        System.out.println("首部KEY:"+pvpTargetTable.head().getKey());
        System.out.println("尾部Value："+pvpTargetTable.tail().getValue());
        System.out.println("首部Value:"+pvpTargetTable.head().getValue());

        System.out.println("FastMap大小："+pvpTargetTable.size());


        // 1. 分析HashMap.Node类的内存布局
        analyzeHashMapNodeLayout();

        // 2. 分析空HashMap的内存占用
        analyzeEmptyHashMap();

        // 3. 分析包含数据的HashMap
        analyzeHashMapWithData();

        // 4. 分析不同容量HashMap的内存差异
        analyzeHashMapCapacity();

    }

    /**
     * 分析HashMap.Node类的内存布局
     */
    private static void analyzeHashMapNodeLayout() {
        System.out.println("1. HashMap.Node类内存布局分析:");

        // 分析HashMap.Node类的内存布局
        System.out.println("hashMap: "+ClassLayout.parseClass(HashMap.class).toPrintable());
        System.out.println("fastMap: "+ClassLayout.parseClass(FastMap.class).toPrintable());
    }

    /**
     * 分析空HashMap的内存占用
     */
    private static void analyzeEmptyHashMap() {
        System.out.println("\n2. 空HashMap内存占用分析:");

        HashMap<Integer, Integer> emptyMap = new HashMap<>();
        FastMap<Integer,Integer> fastMap = new FastMap<>();

        // 使用GraphLayout分析整个对象图
        System.out.println("空HashMap总内存占用:");
        System.out.println(GraphLayout.parseInstance(emptyMap).toFootprint());
        System.out.println(GraphLayout.parseInstance(fastMap).toFootprint());

        // 详细布局分析
        System.out.println("\n空HashMap详细内存布局:");
        System.out.println(ClassLayout.parseInstance(emptyMap).toPrintable());
        System.out.println(ClassLayout.parseInstance(fastMap).toPrintable());
    }

    /**
     * 分析包含数据的HashMap
     */
    private static void analyzeHashMapWithData() {
        System.out.println("\n3. 包含数据的HashMap内存分析:");

        HashMap<Integer, Integer> map = new HashMap<>();

        // 添加一些数据
        for (int i = 0; i < 10; i++) {
            map.put(i, i * 10);
        }

        FastMap<Integer,Integer> fastMap = new FastMap<>();
        for(int i=0;i<10;i++){
            fastMap.put(i,i*10);
        }

        System.out.println("包含10个元素的HashMap内存占用:");
        System.out.println(GraphLayout.parseInstance(map).toFootprint());

        System.out.println("包含10个元素的fastMap内存占用:");
        System.out.println(GraphLayout.parseInstance(fastMap).toFootprint());

        // 分析单个Node对象
        System.out.println("\n单个HashMap.Node对象内存布局:");
        Map.Entry<Integer, Integer> entry = map.entrySet().iterator().next();
        System.out.println(ClassLayout.parseInstance(entry).toPrintable());

        System.out.println("\n单个fastMap对象内存布局:");
        Map.Entry<Integer, Integer> next = fastMap.entrySet().iterator().next();
        System.out.println(ClassLayout.parseInstance(next).toPrintable());

        // 分析Integer对象
        System.out.println("\nInteger对象内存布局:");
        Integer integer = 42;
        System.out.println(ClassLayout.parseInstance(integer).toPrintable());
    }

    /**
     * 分析不同容量HashMap的内存差异
     */
    private static void analyzeHashMapCapacity() {
        System.out.println("\n4. 不同容量HashMap内存对比:");

        // 默认容量16
        HashMap<Integer, Integer> map16 = new HashMap<>(16);
        FastMap<Integer,Integer> fastMap = new FastMap<>(16);
        for (int i = 0; i < 8; i++) {
            map16.put(i, i);
            fastMap.put(i,i);
        }

        // 较大容量
        HashMap<Integer, Integer> map64 = new HashMap<>(64);
        FastMap<Integer,Integer> fastMap2 = new FastMap<>(64);
        for (int i = 0; i < 8; i++) {
            map64.put(i, i);
            fastMap2.put(i,i);
        }

        System.out.println("容量16的HashMap内存占用:");
        System.out.println(GraphLayout.parseInstance(map16).totalSize() + " bytes");

        System.out.println("容量16的fastMap内存占用:");
        System.out.println(GraphLayout.parseInstance(fastMap).totalSize() + " bytes");

        System.out.println("容量64的HashMap内存占用:");
        System.out.println(GraphLayout.parseInstance(map64).totalSize() + " bytes");

        System.out.println("容量64的fastMap内存占用:");
        System.out.println(GraphLayout.parseInstance(fastMap2).totalSize() + " bytes");



        // 分析负载因子影响
        System.out.println("\n负载因子对内存的影响:");
        HashMap<Integer, Integer> mapLowLoad = new HashMap<>(16, 0.25f);
        HashMap<Integer, Integer> mapHighLoad = new HashMap<>(16, 0.75f);

        for (int i = 0; i < 8; i++) {
            mapLowLoad.put(i, i);
            mapHighLoad.put(i, i);
        }

        System.out.println("负载因子0.25: " + GraphLayout.parseInstance(mapLowLoad).totalSize() + " bytes");
        System.out.println("负载因子0.75: " + GraphLayout.parseInstance(mapHighLoad).totalSize() + " bytes");
    }

}
