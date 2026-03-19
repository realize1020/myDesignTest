package com.example.design.剑指offer.判断一个栈是否是另一个栈的弹出序列;

import org.hamcrest.core.Is;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/**
 * 题目描述：输入两个整数序列，第一个序列表示栈的压入顺序，请判断第二个序
 * 列是否为该栈的弹出顺序。假设压入栈的所有数字均不相等。例如序列 1,2,3,4,5
 * 是某栈的压入顺序，序列 4，5,3,2,1 是该压栈序列对应的一个弹出序列，但
 * 4,3,5,1,2 就不可能是该压栈序列的弹出序列。（注意：这两个序列的长度是相等
 * 的）
 * 思路：用栈来压入弹出元素，相等则出栈。
 */
public class Solution {
    public static void main(String[] args) {
        int [] pushA = {1,2,3,4,5};
        int [] popA = {4,5,3,2,1};
        //int [] popA = {4,3,5,1,2};

        System.out.println(IsPopOrder(pushA, popA));
    }

    public static boolean IsPopOrder(int [] pushA,int [] popA) {
        if (pushA == null || popA == null) {
            return false;
        }
        Stack<Integer> stack = new Stack<>();
        int index = 0;//这个很关键，用来确定弹出序列数组的指针
        for (int i = 0; i < pushA.length; i++) {
            stack.push(pushA[i]);
            while (!stack.isEmpty() && stack.peek() == popA[index]) {//是popA[index]而不是popA[i]
                stack.pop();
                index++;
            }
        }
        return stack.isEmpty();
    }


    /**
     * 这个栈序列匹配算法确实是一个经典算法，在很多实际场景中都有应用：
     * 主要应用场景：
     * 1. 浏览器历史记录管理
     * 前进/后退功能的实现
     * 用户操作序列的验证
     * 2. 函数调用栈验证
     * 程序执行流程的合法性检查
     * 递归调用序列的正确性验证
     * 3. 表达式求值
     * 中缀表达式转后缀表达式的过程验证
     * 括号匹配检查的扩展应用
     * 4. ** undo/redo 机制**
     * 操作序列的合法性验证
     * 历史操作回放的正确性检查
     * 5. 编译器设计
     * 语法分析中的符号匹配
     * 作用域嵌套关系验证
     * 6. 工作流引擎
     * 业务流程节点的执行顺序验证
     * 状态转换序列的合法性检查
     */

    /**
     * 应用业务代码：这个算法的核心价值在于它能够在线性时间内验证复杂的序列关系，这在需要高性能验证的系统中非常有用。
     * @param performedOps
     * @param expectedOps
     * @return
     */
    // 验证用户操作序列是否合法
    public boolean validateUserOperations(List<String> performedOps, List<String> expectedOps) {
        return IsPopOrder(
                performedOps.stream().mapToInt(String::hashCode).toArray(),
                expectedOps.stream().mapToInt(String::hashCode).toArray()
        );
    }

    // 验证函数调用栈
    public boolean validateCallStack(List<String> calledFunctions, List<String> returnedFunctions) {
        // 将函数名映射为唯一标识
        Map<String, Integer> funcMap = new HashMap<>();
        int id = 0;
        for (String func : calledFunctions) {
            if (!funcMap.containsKey(func)) {
                funcMap.put(func, id++);
            }
        }

        int[] pushSeq = calledFunctions.stream().mapToInt(funcMap::get).toArray();
        int[] popSeq = returnedFunctions.stream().mapToInt(funcMap::get).toArray();

        return IsPopOrder(pushSeq, popSeq);
    }



}
