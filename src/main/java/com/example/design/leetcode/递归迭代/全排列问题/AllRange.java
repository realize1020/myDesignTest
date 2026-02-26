package com.example.design.leetcode.递归迭代.全排列问题;

/**
 * 假如有编号为1、2、3的3张扑克牌和编号为1、2、3的3个盒子。
 * 现在需要将这3张扑克牌分别放到3个盒子里面，并且每个盒子有且只能放一张扑克牌。那么一共有多少种不同的放法呢?
 * 现在推广到 n张扑克牌和 n 个盒子呢
 *
 * 这种全排列问题用的就是深度优先遍历，也是递归操作
 */
public class AllRange {

    public final static int n = 3;
    public static int book []=new int[n];
    public static int a []=new int[n];

    public static void main(String[] args) {

    }


    public static void dfs(int step){
        if(step==n+1){
            for(int i=0;i<n;i++){
                System.out.println(a[i]);
            }
        }
        for(int i=0;i<n;i++){
            if(book[step]==0){
                a[i]=i;
                book[i]=1;
                dfs(step+1);
            }
        }

    }
}
