package com.example.design.leetcode.动态规划.四边形不等式.分割问题;

/**
 * 题目一
 * 给定一个非负数组arr，长度为N，
 * 那么有N-1种方案可以把arr切成左右两部分
 * 每一种方案都有，min{左部分累加和，有部分累加和}
 * 求这么多方案中，min{左部分累加和，有部分累加和}的最大值是多少？
 * 整个过程要求时间复杂度O(N)
 *
 * 解法：
 * 1、先求出数组累加和sum
 * 2、每一个位置的切分，都有左部分累加和leftSum，和有部分rightSum
 * 3、一开始leftSum=0，rightSum=sum，枚举每个切分位置，leftSum不断加入数，rightSum不断减去数
 * 4、每次抓一个答案min(leftSum,rightSum)去PK一下
 */
public class BestSplitForAll {
    /**
     * 方式一、暴力解
     * @param arr
     * @return
     */
    public static int bestSplit1(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int N = arr.length;
        int ans = 0;
        /**
         * 这个循环条件应该是 s < N - 1 而不是代码中的 s < N，原因如下
         * 数组切分的逻辑
         * 题目要求将数组切成左右两部分
         * 需要保证左右两部分都非空
         * 切分位置分析
         * 当 s = 0：左边 [0...0]，右边 [1...N-1] ✓
         * 当 s = 1：左边 [0...1]，右边 [2...N-1] ✓
         * 当 s = N-2：左边 [0...N-2]，右边 [N-1...N-1] ✓
         * 当 s = N-1：左边 [0...N-1]，右边 [] ❌（右边为空）
         *
         * 如果 s < N，当 s = N-1 时，整个数组都在左半部分，右半部分为空数组
         * 这不符合题目"切成左右两部分"的要求
         * 所以切分点最多只能到 N-2，确保右边至少有一个元素
         */
        for (int s = 0; s < N - 1; s++) {
            int sumL = 0;
            for (int L = 0; L <= s; L++) {
                sumL += arr[L];
            }
            int sumR = 0;
            for (int R = s + 1; R < N; R++) {//R < N 确保遍历到数组最后一个元素 arr[N-1]
                sumR += arr[R];
            }
            ans = Math.max(ans, Math.min(sumL, sumR));
        }
        return ans;
    }

    /**
     * 方式二、前缀和优化
     * @param arr
     * @return
     */
    public static int bestSplit2(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int N = arr.length;
        int sumAll = 0;
        for (int num : arr) {
            sumAll += num;
        }
        int ans = 0;
        int sumL = 0;
        // [0...s]  [s+1...N-1]
        for (int s = 0; s < N - 1; s++) {
            sumL += arr[s];
            int sumR = sumAll - sumL;
            ans = Math.max(ans, Math.min(sumL, sumR));
        }
        return ans;
    }

    /**
     * 方法二简化写法
     */
    public static int splitArray(int[] arr) {
        if (arr == null || arr.length < 2) return 0;
        // 求出整体累加和sum
        int sum = 0;
        for (int num : arr) sum += num;
        int max = 0;
        // 左部分累加和
        int leftSum = 0;
        // 枚举每个切分位置
        for (int i = 0; i < arr.length; i++) {
            // 左部分增加进入左侧的数
            leftSum += arr[i];
            // 抓一个min(left,right)样本，PK一下
            max = Math.max(max, Math.min(leftSum, sum - leftSum));
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 4, 3};
        System.out.println(bestSplit1(arr)); // 6
    }
}
