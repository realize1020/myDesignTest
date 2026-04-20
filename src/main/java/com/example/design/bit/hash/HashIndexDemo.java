package com.example.design.bit.hash;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * 一种hash索引的示例，使用MD5哈希算法将字符串转换为一个固定长度的字节数组，然后转换为BigInteger进行索引计算。
 * 而不是使用QueueSelector中的位操作方法，这里直接使用MD5哈希值的整数表示来计算索引，演示了哈希算法和索引计算的基本原理。
 * 也不是直接使用Java的hashCode方法，因为hashCode可能会有冲突，而MD5哈希算法提供了更好的分布和更低的冲突概率，适合用于索引计算。
 */
public class HashIndexDemo {
    public static void main(String[] args) throws Exception {
        String userId = "user123";
        
        // MD5哈希
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] hashBytes = md.digest(userId.getBytes(StandardCharsets.UTF_8));
        
        System.out.println("哈希字节长度: " + hashBytes.length); // 16
        System.out.println("哈希字节数组: " + bytesToHex(hashBytes));
        
        // 转换为BigInteger
        BigInteger bigInt = new BigInteger(1, hashBytes);
        System.out.println("BigInteger值: " + bigInt);
        System.out.println("位数: " + bigInt.bitLength()); // 最多128位
        
        // 取模得到索引
        int index = bigInt.mod(BigInteger.valueOf(Integer.MAX_VALUE)).intValue();
        System.out.println("最终索引: " + index);
        
        // 验证稳定性：同样的userId永远得到相同的index
        BigInteger bigInt2 = new BigInteger(1, md.digest(userId.getBytes(StandardCharsets.UTF_8)));
        int index2 = bigInt2.mod(BigInteger.valueOf(Integer.MAX_VALUE)).intValue();
        System.out.println("再次计算索引: " + index2); // 与index相同
    }
    
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
