package com.example.design.bit;

/**
 * 高级位操作技巧演示
 * 包含QueueSelector哈希算法的详细解析和实际应用
 */
public class BitOperationAdvancedDemo {
    
    public static void main(String[] args) {
        System.out.println("=== 高级位操作技巧演示 ===\n");
        
        // 重点解析QueueSelector中的哈希算法
        analyzeQueueSelectorHashAlgorithm();
        
        // 位操作在分布式系统中的应用
        demonstrateBitOpsInDistributedSystems();
        
        // 位操作性能优化技巧
        demonstrateBitOptimization();
        
        // 实际应用场景
        demonstrateRealWorldApplications();
    }
    
    /**
     * 重点解析QueueSelector中的哈希算法
     */
    private static void analyzeQueueSelectorHashAlgorithm() {
        System.out.println("=== QueueSelector哈希算法详细解析 ===\n");
        
        // 模拟MD5哈希结果（16字节）
        byte[] md5Digest = {
            (byte)0x12, (byte)0x34, (byte)0x56, (byte)0x78,
            (byte)0x9A, (byte)0xBC, (byte)0xDE, (byte)0xF0,
            (byte)0x11, (byte)0x22, (byte)0x33, (byte)0x44,
            (byte)0x55, (byte)0x66, (byte)0x77, (byte)0x88
        };
        
        System.out.println("MD5哈希结果（16字节）:");
        printByteArrayWithIndex(md5Digest);
        
        // 详细解析QueueSelector的位操作
        System.out.println("\n--- QueueSelector位操作步骤解析 ---");
        
        int hash = 0;
        System.out.println("初始状态: hash = 0x" + Integer.toHexString(hash));
        
        for (int i = 0; i < 4; i++) {
            System.out.println("\n第" + (i+1) + "次循环:");
            
            // 步骤1: 左移8位
            int beforeShift = hash;
            hash = hash << 8;
            System.out.printf("  左移前: 0x%08X (%s)\n", beforeShift, 
                BitUtils.formatBinary(beforeShift, 32));
            System.out.printf("  左移后: 0x%08X (%s)\n", hash, 
                BitUtils.formatBinary(hash, 32));
            
            // 步骤2: 获取当前字节并处理符号位
            byte currentByte = md5Digest[i];
            int unsignedByte = currentByte & 0xFF; // 关键：去除符号位影响
            System.out.printf("  当前字节: 0x%02X, 无符号值: 0x%02X (%d)\n", 
                currentByte, unsignedByte, unsignedByte);
            
            // 步骤3: 位或操作
            int beforeOr = hash;
            hash = hash | unsignedByte;
            System.out.printf("  位或前: 0x%08X\n", beforeOr);
            System.out.printf("  位或后: 0x%08X (%s)\n", hash, 
                BitUtils.formatBinary(hash, 32));
        }
        
        System.out.println("\n最终哈希值: 0x" + Integer.toHexString(hash).toUpperCase());
        System.out.println("十进制: " + hash);
        
        // 为什么使用 & 0xFF？
        demonstrateByteSignHandling();
    }
    
    /**
     * 演示字节符号位处理的重要性
     */
    private static void demonstrateByteSignHandling() {
        System.out.println("\n--- 为什么需要 & 0xFF？ ---");
        
        byte negativeByte = (byte)0x9A; // 这是一个负数
        
        System.out.println("原始字节: " + negativeByte);
        System.out.println("二进制: " + BitUtils.formatBinary(negativeByte, 8));
        
        // 错误做法：直接使用（会保留符号位）
        int wrongValue = negativeByte;
        System.out.println("错误做法（直接使用）: " + wrongValue);
        System.out.println("二进制: " + BitUtils.formatBinary(wrongValue, 32));
        
        // 正确做法：使用 & 0xFF
        int correctValue = negativeByte & 0xFF;
        System.out.println("正确做法（& 0xFF）: " + correctValue);
        System.out.println("二进制: " + BitUtils.formatBinary(correctValue, 32));
        
        System.out.println("\n结论: & 0xFF 可以去除符号位影响，确保字节值在0-255范围内");
    }
    
    /**
     * 演示位操作在分布式系统中的应用
     */
    private static void demonstrateBitOpsInDistributedSystems() {
        System.out.println("\n=== 位操作在分布式系统中的应用 ===\n");
        
        // 1. 一致性哈希中的位操作
        System.out.println("--- 一致性哈希中的位操作 ---");
        
        String[] keys = {"order-123", "order-123", "order-456", "user-789"};
        int virtualNodes = 160; // 虚拟节点数
        
        for (String key : keys) {
            int hash = key.hashCode();
            int virtualNodeId = Math.abs(hash) % virtualNodes;
            
            System.out.printf("Key: %-10s → 哈希: %11d → 虚拟节点: %3d\n", 
                key, hash, virtualNodeId);
        }
        
        // 2. 位操作优化取模运算
        System.out.println("\n--- 位操作优化取模运算 ---");
        
        int n = 1000000;
        int divisor = 16; // 2的幂次
        
        long startTime = System.nanoTime();
        int modResult = n % divisor;
        long modTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        int bitResult = n & (divisor - 1);
        long bitTime = System.nanoTime() - startTime;
        
        System.out.println("取模运算: " + n + " % " + divisor + " = " + modResult);
        System.out.println("位操作: " + n + " & " + (divisor-1) + " = " + bitResult);
        System.out.println("结果相同: " + (modResult == bitResult));
        System.out.println("性能对比 - 取模: " + modTime + "ns, 位操作: " + bitTime + "ns");
    }
    
    /**
     * 演示位操作性能优化技巧
     */
    private static void demonstrateBitOptimization() {
        System.out.println("\n=== 位操作性能优化技巧 ===\n");
        
        // 1. 判断奇偶
        System.out.println("--- 判断奇偶 ---");
        int[] numbers = {1, 2, 3, 4, 5, 10, 15, 20};
        
        for (int num : numbers) {
            boolean isEvenMod = (num % 2 == 0);
            boolean isEvenBit = ((num & 1) == 0);
            
            System.out.printf("数字 %2d: 取模判断 %5s, 位操作判断 %5s\n", 
                num, isEvenMod, isEvenBit);
        }
        
        // 2. 乘以2的幂次
        System.out.println("\n--- 乘以2的幂次 ---");
        int base = 7;
        for (int i = 0; i <= 4; i++) {
            int multiply = base * (1 << i);
            int shift = base << i;
            
            System.out.printf("%d × 2^%d = %2d (乘法), %2d (左移) → 结果相同: %s\n", 
                base, i, multiply, shift, multiply == shift);
        }
        
        // 3. 除以2的幂次
        System.out.println("\n--- 除以2的幂次 ---");
        base = 32;
        for (int i = 0; i <= 4; i++) {
            int divide = base / (1 << i);
            int shift = base >> i;
            
            System.out.printf("%d ÷ 2^%d = %2d (除法), %2d (右移) → 结果相同: %s\n", 
                base, i, divide, shift, divide == shift);
        }
    }
    
    /**
     * 演示实际应用场景
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("\n=== 实际应用场景 ===\n");
        
        // 1. 权限控制系统
        System.out.println("--- 权限控制系统 ---");
        
        // 使用位掩码表示权限
        final int READ = 1 << 0;   // 0001
        final int WRITE = 1 << 1;  // 0010
        final int DELETE = 1 << 2; // 0100
        final int ADMIN = 1 << 3;  // 1000
        
        int userPermissions = READ | WRITE; // 0011
        
        System.out.println("用户权限: " + BitUtils.formatBinary(userPermissions, 4));
        System.out.println("有读权限: " + BitUtils.hasPermission(userPermissions, READ));
        System.out.println("有删权限: " + BitUtils.hasPermission(userPermissions, DELETE));
        
        // 2. 标志位管理
        System.out.println("\n--- 标志位管理 ---");
        
        int flags = 0;
        flags = BitUtils.setFlag(flags, 0); // 设置第0位
        flags = BitUtils.setFlag(flags, 2); // 设置第2位
        
        System.out.println("标志位: " + BitUtils.formatBinary(flags, 8));
        System.out.println("第0位已设置: " + BitUtils.isFlagSet(flags, 0));
        System.out.println("第1位已设置: " + BitUtils.isFlagSet(flags, 1));
    }
    
    /**
     * 打印字节数组（带索引）
     */
    private static void printByteArrayWithIndex(byte[] bytes) {
        for (int i = 0; i < bytes.length; i++) {
            System.out.printf("[%2d] 0x%02X ", i, bytes[i] & 0xFF);
            if ((i + 1) % 4 == 0) System.out.println();
        }
    }
    
    /**
     * 位操作工具类
     */
    public static class BitUtils {
        
        /**
         * 格式化二进制字符串
         */
        public static String formatBinary(int value, int bits) {
            String binary = Integer.toBinaryString(value);
            if (binary.length() > bits) {
                binary = binary.substring(binary.length() - bits);
            } else {
                // 补齐32位
                int paddingLength = 32 - binary.length();
                if (paddingLength > 0) {
                    binary = String.format("%" + paddingLength + "s", "").replace(' ', '0') + binary;
                }
            }
            return binary;
        }
        
        /**
         * 检查权限
         */
        public static boolean hasPermission(int permissions, int permission) {
            return (permissions & permission) != 0;
        }
        
        /**
         * 设置标志位
         */
        public static int setFlag(int flags, int position) {
            return flags | (1 << position);
        }
        
        /**
         * 检查标志位
         */
        public static boolean isFlagSet(int flags, int position) {
            return (flags & (1 << position)) != 0;
        }
        
        /**
         * 清除标志位
         */
        public static int clearFlag(int flags, int position) {
            return flags & ~(1 << position);
        }
        
        /**
         * 提取指定位范围
         */
        public static int extractBits(int value, int start, int length) {
            int mask = (1 << length) - 1;
            return (value >> start) & mask;
        }
    }
}