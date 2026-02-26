package com.example.design.leetcode.动态规划.四边形不等式.合并石子;

import java.util.concurrent.TimeUnit;

public class StoneMergeVisualizer {
    
    public static int min2WithAnimation(int[] arr) throws InterruptedException {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        
        int N = arr.length;
        int[] s = sum(arr);
        int[][] dp = new int[N][N];
        
        System.out.println("\n========== 石子合并DP过程可视化 ==========");
        System.out.println("石子数组: " + arrayToString(arr));
        System.out.println("前缀和数组: " + arrayToString(s));
        System.out.println("\nDP数组初始化 (dp[i][i] = 0):");
        printDPTable(dp, arr);
        
        TimeUnit.MILLISECONDS.sleep(1000);
        
        for (int L = N - 2; L >= 0; L--) {
            for (int R = L + 1; R < N; R++) {
                System.out.printf("\n计算 dp[%d][%d] (合并区间 [%d, %d]):\n", L, R, L, R);
                System.out.printf("区间 [%d, %d] 的累加和 = %d\n", L, R, w(s, L, R));
                
                int next = Integer.MAX_VALUE;
                int bestSplit = -1;
                
                // 寻找最优分割点
                for (int leftEnd = L; leftEnd < R; leftEnd++) {
                    int current = dp[L][leftEnd] + dp[leftEnd + 1][R];
                    System.out.printf("  尝试分割点 %d: dp[%d][%d]=%d + dp[%d][%d]=%d = %d\n", 
                            leftEnd, L, leftEnd, dp[L][leftEnd], 
                            leftEnd + 1, R, dp[leftEnd + 1][R], current);
                    
                    if (current < next) {
                        next = current;
                        bestSplit = leftEnd;
                    }
                }
                
                dp[L][R] = next + w(s, L, R);
                System.out.printf("√ 最优分割点: %d, 最小代价: %d + 累加和%d = %d\n", 
                        bestSplit, next, w(s, L, R), dp[L][R]);
                
                printDPTable(dp, arr);
                TimeUnit.MILLISECONDS.sleep(500);
            }
        }
        
        System.out.println("\n========== 最终结果 ==========");
        System.out.printf("合并全部石子的最小代价: dp[0][%d] = %d\n", N-1, dp[0][N-1]);
        
        return dp[0][N - 1];
    }
    
    private static int[] sum(int[] arr) {
        int[] s = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            s[i + 1] = s[i] + arr[i];
        }
        return s;
    }
    
    private static int w(int[] s, int L, int R) {
        return s[R + 1] - s[L];
    }
    
    private static void printDPTable(int[][] dp, int[] arr) {
        System.out.println("DP数组当前状态:");
        System.out.print("      ");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("石%d    ", i);
        }
        System.out.println();
        
        for (int i = 0; i < dp.length; i++) {
            System.out.printf("石%d: ", i);
            for (int j = 0; j < dp[i].length; j++) {
                if (j < i) {
                    System.out.print("      ");
                } else {
                    if (dp[i][j] == 0 && i != j) {
                        System.out.print("  .   ");
                    } else {
                        System.out.printf("%5d  ", dp[i][j]);
                    }
                }
            }
            System.out.println();
        }
        System.out.println("==================================");
    }
    
    private static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
    
    public static void main(String[] args) throws InterruptedException {
        int[] stones = {3, 4, 2, 1};
        min2WithAnimation(stones);
    }
}