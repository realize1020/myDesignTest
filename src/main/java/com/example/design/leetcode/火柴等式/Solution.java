package com.example.design.leetcode.火柴等式;

/**
 * a+b=c
 */
public class Solution {

    public static final int[] arr ={6,2,5,5,4,5,6,3,7,6};

    public static void main(String[] args) {
        int m = 24;//m需要小于等于24
        System.out.println("火柴棍限制使用数量："+m);
        printFormulation(m);
    }

    private static void printFormulation(int m) {
        int sum = 0;
        for(int a=0;a<=1111;a++){//todo 1111的上限是m需要小于等于24。最关键的就是这个上限怎么找到。24-4=20，消耗最少的是1，一个1消耗两根，所以20/2=10，有a,b,c最多是4个1，10/3=3..(4)
            for(int b=0;b<=1111;b++){
                int c = a+b;
                if(needCount(a)+needCount(b)+needCount(c)==m-4){//排除“+”号和“=”号各消耗的两个，所以是m-4
                    System.out.println(a+"+"+b+"="+c);
                    sum++;
                }
            }
        }
        System.out.println("一共可以拼出"+sum+"个等式");
    }

    public static int needCount(int n){//计算数字
        int num = 0;
        while(n/10!=0){//这个数字至少有两位
            //获得末尾数字，并计算此数字需要的火柴数
            num += arr[n % 10];
            //排除末尾数字
            n=n/10;
        }
        //把剩下的这一位数字处理，算出所需火柴数
        num+=arr[n];
        return num;
    }

}
