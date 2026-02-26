package com.example.design.leetcode.动态规划.四边形不等式.合并石子;

/**
 * 设有 N 堆石子排成一排，其编号为 1，2，3，…，N。每堆石子有一定的质量，可以用一个整数来描述，现在要将这 N 堆石子合并成为一堆。
 * 每次只能合并相邻的两堆，合并的代价为这两堆石子的质量之和，合并后与这两堆石子相邻的石子将和新堆相邻，合并时由于选择的顺序不同，合并的总代价也不相同。
 * 例如：
 * 有 4 堆石子分别为 1 3 5 2， 我们可以先合并 1、2 堆，代价为 4，得到 4 5 2， 又合并 1，2 堆，代价为 9，得到 9 2 ，再合并得到 11，总代价为 4+9+11=24；
 * 如果第二步是先合并 2，3 堆，则代价为 7，得到 4 7，最后一次合并代价为 11，总代价为 4+7+11=22。
 * 问题是：找出一种合理的方法，使总的代价最小，输出最小代价。
 */
public class MergeStone {
    public static int[] sum(int[] arr) {
        int N = arr.length;
        int[] s = new int[N + 1];
        s[0] = 0;
        for (int i = 0; i < N; i++) {
            s[i + 1] = s[i] + arr[i];
        }
        return s;
    }

    public static int w(int[] s, int l, int r) {
        return s[r + 1] - s[l];
    }

    public static int min1(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int N = arr.length;
        int[] s = sum(arr);
        return process1(0, N - 1, s);
    }

    public static int process1(int L, int R, int[] s) {
        if (L == R) {//当区间只有一个石子堆时，无需合并，返回 0
            return 0;
        }
        int next = Integer.MAX_VALUE;
        for (int leftEnd = L; leftEnd < R; leftEnd++) {//枚举所有可能的划分点
            /**
             * process1(L, leftEnd, s)：计算左半部分的最小合并代价
             * process1(leftEnd + 1, R, s)：计算右半部分的最小合并代价
             * process1(L, leftEnd, s) + process1(leftEnd + 1, R, s)：两部分合并代价之和
             *  寻找最优分割点
             * next = Math.min(next, ...)：在所有分割方案中寻找最小代价
             */
            next = Math.min(next, process1(L, leftEnd, s) + process1(leftEnd + 1, R, s));//计算左区间和右区间的最小合并代价之和
        }
        /**
         * return next + w(s, L, R)：返回子问题最优解加上当前区间合并的代价
         * w(s, L, R)：区间 [L, R] 内所有石子堆的总重量（合并代价）
         */
        return next + w(s, L, R);
    }

    /**
     * 定义 dp[L][R] 表示合并区间 [L, R] 的最小总代价。
     * 初始化 dp[i][i] = 0（单个石子无需合并）。
     * 枚举区间长度，从小到大填表。
     * 对每个区间 [L, R]，枚举所有分割点 leftEnd，计算：
     * dp[L][R] = min(dp[L][leftEnd] + dp[leftEnd+1][R]) + 区间和 w(s, L, R)
     * 最终 dp[0][N-1] 即为合并所有石子的最小总代价。
     *
     * 外层循环 L 从 N-2 到 0，R 从 L+1 到 N-1，保证区间长度递增。
     * 内层循环枚举所有可能的分割点 leftEnd。
     * 对每个分割点，计算左区间和右区间的最优合并代价之和。
     * 加上当前区间的合并代价（区间和）。
     * 取所有分割方案中的最小值，填入 dp[L][R]。
     * @param arr
     * @return
     */
    public static int min2(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int N = arr.length;
        int[] s = sum(arr);
        int[][] dp = new int[N][N];//定义 dp[L][R] 表示合并区间 [L, R] 的最小总代价
        // dp[i][i] = 0
        for (int L = N - 2; L >= 0; L--) {//todo 这个dp的过程是从右下角开始，从下往上，从左往右填数。自己格子左边和下边的最小值加上这个格子位置的前缀和填入这个格子。
            for (int R = L + 1; R < N; R++) {
                int next = Integer.MAX_VALUE;
                // dp(L..leftEnd)  + dp[leftEnd+1...R]  + 累加和[L...R]
                for (int leftEnd = L; leftEnd < R; leftEnd++) {
                    next = Math.min(next, dp[L][leftEnd] + dp[leftEnd + 1][R]);
                }
                dp[L][R] = next + w(s, L, R);
            }
        }
        return dp[0][N - 1];//todo 最终返回右上角的格子就是最后的答案
    }

    public static void main(String[] args) {
        int[] arr = {4, 1, 3, 2};
        System.out.println(min2(arr)); // 输出最小合并代价
    }
}
