package com.example.design.bit;

/**
 * 位操作和哈希值截取演示
 * 演示QueueSelector中哈希值生成的位操作技巧
 */
public class BitOperationDemo {
    
    public static void main(String[] args) {
        System.out.println("=== 位操作和哈希值截取演示 ===\n");
        
        // 1. 模拟MD5哈希值（16字节的字节数组）
        byte[] md5Digest = {
            (byte)0x12, (byte)0x34, (byte)0x56, (byte)0x78,  // 前4个字节
            (byte)0x9A, (byte)0xBC, (byte)0xDE, (byte)0xF0,
            (byte)0x11, (byte)0x22, (byte)0x33, (byte)0x44,
            (byte)0x55, (byte)0x66, (byte)0x77, (byte)0x88
        };
        
        System.out.println("原始MD5哈希值（16字节）:");
        printByteArray(md5Digest);
        
        // 2. 演示QueueSelector中的位操作
        System.out.println("\n=== QueueSelector中的位操作实现 ===");
        int hash1 = extractHashFromMD5_QueueSelector(md5Digest);
        System.out.println("提取的哈希值: 0x" + Integer.toHexString(hash1).toUpperCase());
        System.out.println("十进制: " + hash1);
        
        // 3. 各种位操作技巧演示
        System.out.println("\n=== 各种位操作技巧演示 ===");
        
        // 3.1 基本位操作
        demonstrateBasicBitOperations();
        
        // 3.2 哈希值截取的不同方法
        demonstrateHashExtractionMethods(md5Digest);
        
        // 3.3 位操作在哈希算法中的应用
        demonstrateBitOperationsInHashing();
        
        // 3.4 队列映射演示
        demonstrateQueueMapping(hash1);
    }
    
    /**
     * QueueSelector中的哈希值提取方法
     * 取前4个字节构造int值
     */
    private static int extractHashFromMD5_QueueSelector(byte[] digest) {
        int hash = 0;
        for (int i = 0; i < 4; i++) {
            hash = (hash << 8) | (digest[i] & 0xFF);
            System.out.printf("第%d次循环: hash = 0x%08X, digest[%d] = 0x%02X\n", 
                i+1, hash, i, digest[i] & 0xFF);
        }
        return hash;
    }
    
    /**
     * 演示基本位操作
     */
    private static void demonstrateBasicBitOperations() {
        System.out.println("\n--- 基本位操作 ---");
        
        int a = 0b1010; // 10
        int b = 0b1100; // 12
        
        System.out.println("a = " + Integer.toBinaryString(a) + " (" + a + ")");
        System.out.println("b = " + Integer.toBinaryString(b) + " (" + b + ")");
        
        // 位与操作
        int andResult = a & b;
        System.out.println("a & b = " + Integer.toBinaryString(andResult) + " (" + andResult + ")");
        
        // 位或操作
        int orResult = a | b;
        System.out.println("a | b = " + Integer.toBinaryString(orResult) + " (" + orResult + ")");
        
        // 位异或操作
        int xorResult = a ^ b;
        System.out.println("a ^ b = " + Integer.toBinaryString(xorResult) + " (" + xorResult + ")");
        
        // 左移操作
        int leftShift = a << 2;
        System.out.println("a << 2 = " + Integer.toBinaryString(leftShift) + " (" + leftShift + ")");
        
        // 右移操作
        int rightShift = b >> 1;
        System.out.println("b >> 1 = " + Integer.toBinaryString(rightShift) + " (" + rightShift + ")");
    }
    
    /**
     * 演示哈希值截取的不同方法
     */
    private static void demonstrateHashExtractionMethods(byte[] digest) {
        System.out.println("\n--- 哈希值截取的不同方法 ---");
        
        // 方法1: QueueSelector的方法（左移+位或）
        int method1 = 0;
        for (int i = 0; i < 4; i++) {
            method1 = (method1 << 8) | (digest[i] & 0xFF);
        }
        System.out.println("方法1（左移+位或）: 0x" + Integer.toHexString(method1));
        
        // 方法2: 直接位或（从高位到低位）
        int method2 = ((digest[0] & 0xFF) << 24) | 
                     ((digest[1] & 0xFF) << 16) | 
                     ((digest[2] & 0xFF) << 8) | 
                     (digest[3] & 0xFF);
        System.out.println("方法2（直接位或）: 0x" + Integer.toHexString(method2));
        
        // 方法3: 使用ByteBuffer
        int method3 = java.nio.ByteBuffer.wrap(digest, 0, 4).getInt();
        System.out.println("方法3（ByteBuffer）: 0x" + Integer.toHexString(method3));
        
        // 验证结果是否相同
        System.out.println("方法1 == 方法2: " + (method1 == method2));
        System.out.println("方法1 == 方法3: " + (method1 == method3));
    }
    
    /**
     * 演示位操作在哈希算法中的应用
     */
    private static void demonstrateBitOperationsInHashing() {
        System.out.println("\n--- 位操作在哈希算法中的应用 ---");
        
        String key = "order-12345";
        System.out.println("原始Key: " + key);
        
        // 1. 简单哈希（取模）
        int simpleHash = key.hashCode();
        System.out.println("简单哈希值: " + simpleHash);
        System.out.println("二进制: " + Integer.toBinaryString(simpleHash));
        
        // 2. 取绝对值（避免负数）
        int absHash = Math.abs(simpleHash);
        System.out.println("绝对值哈希: " + absHash);
        
        // 3. 队列映射（取模）
        int queueCount = 8;
        int queueId = absHash % queueCount;
        System.out.println("映射到队列 " + queueId + " (总队列数: " + queueCount + ")");
        
        // 4. 位操作优化取模（当队列数是2的幂次时）
        if ((queueCount & (queueCount - 1)) == 0) { // 判断是否为2的幂次
            int optimizedQueueId = absHash & (queueCount - 1);
            System.out.println("位操作优化队列映射: " + optimizedQueueId);
            System.out.println("验证结果相同: " + (queueId == optimizedQueueId));
        }
    }
    
    /**
     * 演示队列映射
     */
    private static void demonstrateQueueMapping(int hash) {
        System.out.println("\n--- 队列映射演示 ---");
        
        int[] queueCounts = {4, 8, 16, 32, 64};
        
        for (int queueCount : queueCounts) {
            int queueId = Math.abs(hash) % queueCount;
            
            // 位操作优化（当队列数是2的幂次时）
            String optimization = "";
            if ((queueCount & (queueCount - 1)) == 0) {
                int optimizedId = Math.abs(hash) & (queueCount - 1);
                optimization = " (位操作优化: " + optimizedId + ")";
            }
            
            System.out.printf("队列数 %2d → 队列ID: %2d%s\n", queueCount, queueId, optimization);
        }
    }
    
    /**
     * 打印字节数组
     */
    private static void printByteArray(byte[] bytes) {
        for (int i = 0; i < bytes.length; i++) {
            System.out.printf("0x%02X ", bytes[i] & 0xFF);
            if ((i + 1) % 4 == 0) System.out.println();
        }
    }
    
    /**
     * 位操作实用工具方法
     */
    public static class BitUtils {
        
        /**
         * 设置指定位为1
         */
        public static int setBit(int value, int position) {
            return value | (1 << position);
        }
        
        /**
         * 清除指定位（设置为0）
         */
        public static int clearBit(int value, int position) {
            return value & ~(1 << position);
        }
        
        /**
         * 切换指定位（0变1，1变0）
         */
        public static int toggleBit(int value, int position) {
            return value ^ (1 << position);
        }
        
        /**
         * 检查指定位是否为1
         */
        public static boolean isBitSet(int value, int position) {
            return (value & (1 << position)) != 0;
        }
        
        /**
         * 提取指定位范围
         */
        public static int extractBits(int value, int start, int length) {
            int mask = (1 << length) - 1;
            return (value >> start) & mask;
        }
        
        /**
         * 打印整数的二进制表示
         */
        public static void printBinary(int value, String label) {
            String binary = Integer.toBinaryString(value);
            // 补齐32位
            int paddingLength = 32 - binary.length();
            if (paddingLength > 0) {
                binary = String.format("%" + paddingLength + "s", "").replace(' ', '0') + binary;
            }
            System.out.printf("%s: %s (0x%08X, %d)\n", 
                label, binary, value, value);
        }
    }
}