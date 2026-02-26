package com.example.design.leetcode.动态规划.四边形不等式.分割问题;

import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * 题目二
 * 给定一个非负数组arr，长度为N，
 * 那么有N-1种方案可以把arr切成左右两部分
 * 每一种方案都有，min{左部分累加和，有部分累加和}
 * 求这么到每一个划分点时候都求出，min{左部分累加和，有部分累加和}的最大值是多少？
 * 整个过程要求时间复杂度O(N)，每个划分的的结果最终组成一个数组返回
 *
 * 一般想到的解法是，枚举每一个子数组结束位置，然后用题目一的方法
 * 但是这种解法的时间复杂度是O(N^2)
 * 这种解法存在重复计算的过程，而实际上枚举的切分位置是不需要回退的，假设我上一轮得出的最优切分位置是9，现在进入下一轮了，为什么切分位置不用回退，只要继续往右呢？
 * 有三种情况：
 * 1、上一轮左部分的累加和比右部分小，进入下一轮，如果切分位置回退了，那左部分不就更小了？所以不用回退
 * 2、上一轮左部分的累加和比右部分大，进入下一轮，右部分却比左部分大了，左部分比右部分小，那也不用回退，因为回退了，左部分不也是更小吗？
 * 3、上一轮左部分的累加和比右部分大，进入下一轮，还是左部分的累加和比右部分大，也不用回退。因为回退能得更大的答案的话，
 * 上一轮就不会再得出这个位置是最优切分位置。如果回退了，右部分还是更小，但是得到的答案更大，那么上一轮就应该在前一个位置；如果回退了，左部分更小，但是得到的答案更大，那么上一轮也应该在在前一个位置，因为上一轮的前一个切分位置的左部分累加和也是这个，而右部分的累加和反而增加了，那么不管minSum是左侧还是右侧，都比切分位置往后移一位要大，而这个结论是和当前这种情况的前提是相违背的。
 * */
public class BestSplitEveryPosition {
    /**
     * 暴力解法
     */
    public static int[] bestSplit1(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int N = arr.length;
        int[] ans = new int[N];
        ans[0] = 0;
        for (int range = 1; range < N; range++) {
            for (int s = 0; s < range; s++) {
                int sumL = 0;
                for (int L = 0; L <= s; L++) {
                    sumL += arr[L];
                }
                int sumR = 0;
                for (int R = s + 1; R <= range; R++) {
                    sumR += arr[R];
                }
                ans[range] = Math.max(ans[range], Math.min(sumL, sumR));
            }
        }
        return ans;
    }

    // 求原来的数组arr中，arr[L...R]的累加和
    public static int sum(int[] sum, int L, int R) {
        return sum[R + 1] - sum[L];
    }

    /**
     * 前缀和优化
     * @param arr
     * @return
     */
    public static int[] bestSplit2(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int N = arr.length;
        int[] ans = new int[N];
        ans[0] = 0;
        int[] sum = new int[N + 1];
        for (int i = 0; i < N; i++) {
            sum[i + 1] = sum[i] + arr[i];
        }
        for (int range = 1; range < N; range++) {
            for (int s = 0; s < range; s++) {
                int sumL = sum(sum, 0, s);
                int sumR = sum(sum, s + 1, range);
                ans[range] = Math.max(ans[range], Math.min(sumL, sumR));
            }
        }
        return ans;
    }


    /**
     * 单调性优化
     * @param arr
     * @return
     */
    public static int[] bestSplit3(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int N = arr.length;
        int[] ans = new int[N];
        ans[0] = 0;
        // arr =   {5, 3, 1, 3}
        //          0  1  2  3
        // sum ={0, 5, 8, 9, 12}
        //       0  1  2  3   4
        // 0~2 ->  sum[3] - sum[0]
        // 1~3 ->  sum[4] - sum[1]
        int[] sum = new int[N + 1];
        for (int i = 0; i < N; i++) {
            sum[i + 1] = sum[i] + arr[i];
        }
        // 最优划分
        // 0~range-1上，最优划分是左部分[0~best]  右部分[best+1~range-1]
        int best = 0;//当前最优切分位置
        for (int range = 1; range < N; range++) {//range：当前处理的数组范围 [0...range-1]
            while (best + 1 < range) {
                int before = Math.min(sum(sum, 0, best), sum(sum, best + 1, range));
                int after = Math.min(sum(sum, 0, best + 1), sum(sum, best + 2, range));
                // 注意，一定要是>=，只是>会出错
                // 课上会讲解
                /**
                 * 3. 边界情况考虑
                 * 当存在多个连续的最优分割点时（即多个分割点产生相同的最大值）
                 * 使用 >= 确保能够找到最右边的最优分割点
                 * 这样可以保证单调性，防止后续 range 计算时错过最优解
                 * 4. 反例说明
                 * 如果使用 >，当 after == before 时会提前终止搜索
                 * 可能错过了后续更好的分割点，导致最终结果不正确
                 * 例如在某些数组中，最优分割点可能不是唯一的，>= 确保找到最合适的那个
                 */
                if (after >= before) {
                    best++;
                } else {
                    break;
                }
            }
            ans[range] = Math.min(sum(sum, 0, best), sum(sum, best + 1, range));
        }
        return ans;
    }

    /**
     * 等价于上面的
     * @param arr
     * @return
     */
    public static int[] splitArray(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int N = arr.length;
        int[] res = new int[N];
        res[0] = 0;
        int leftSum = 0; // 左部分累加和
        int rightSum = arr[0]; // 右部分累加和
        int bestSplit = -1; // 最优划分位置，一开始是0~0范围，肯定是左边一个数也没有，右边有一个数，所以切在-1位置
        for (int range = 1; range < N; range++) {
            rightSum += arr[range]; // 范围扩大了
            while (bestSplit + 1 < range) {
                int before = Math.min(leftSum, rightSum); // 切分位置不动，min{左部分累加和，右部分累加和}
                int after = Math.min(leftSum + arr[bestSplit + 1], rightSum - arr[bestSplit + 1]); // 切分位置往后挪一位, min{左部分累加和，右部分累加和}
                if (after >= before) { // 切分位置往后挪一位，结果更好
                    leftSum = leftSum + arr[bestSplit + 1];
                    rightSum = rightSum - arr[bestSplit + 1];
                    bestSplit++; // 切分位置往后挪一位，结果更好，就往右挪了
                } else {
                    break;
                }
            }
            res[range] = Math.min(leftSum, rightSum);
        }
        return res;
    }

    public static void main(String[] args) {
        int arr [] = {3, 1, 2, 4, 3};
        int[] res1 = bestSplit1(arr);
        int[] res2 = bestSplit2(arr);
        int[] res3 = bestSplit3(arr);
        int[] res4 = splitArray(arr);
        System.out.println("暴力解法结果："+ Arrays.toString(res1));
        System.out.println("前缀和法结果："+ Arrays.toString(res2));
        System.out.println("单调性法结果："+ Arrays.toString(res3));
        System.out.println("单调性解法结果："+ Arrays.toString(res4));
    }
}
