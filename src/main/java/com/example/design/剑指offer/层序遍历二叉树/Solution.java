package com.example.design.剑指offer.层序遍历二叉树;

import com.example.design.leetcode.二叉树.TreeNode;
import com.example.design.multiThread.juc.designpattern.threadlocal.Player;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 题目描述：从上往下打印出二叉树的每个节点，同层节点从左至右打印。
 * 思路：利用队列（链表）辅助实现。
 * 递归都可以通过栈或者队列来迭代实现！
 */
public class Solution {
    public static void main(String[] args) {

    }

    /**
     * 解法一：迭代，间复杂度：O(n)，空间复杂度：O(n)
     * @param root
     * @return
     */
    public ArrayList<Integer> PrintFromTopToBottom(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            //层次遍历是先父节点，再左子树，最后右子树
            list.add(node.val);
            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
        }
        return list;
    }


    /**
     * 解法二：递归，间复杂度：O(n)，空间复杂度：O(n)
     * @param root
     * @return
     */
    public ArrayList<Integer> PrintFromTopToBottom2(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        if (root == null) {
            return list;
        }
        list.add(root.val);
        levelOrder(root, list);
        return list;
    }
    public void levelOrder(TreeNode root, ArrayList<Integer> list) {
        if (root == null) {
            return;
        }
        if (root.left != null) {
            list.add(root.left.val);
        }
        if (root.right != null) {
            list.add(root.right.val);
        }
        levelOrder(root.left, list);
        levelOrder(root.right, list);
    }
}



//**********************************************************二叉树或者多叉树和层次遍历的应用*******************************************************
/**
 * 文件夹树形结构管理
 *
  */
//public class FileSystemManager {
    // 层次遍历用于显示目录结构
//    public void displayDirectoryTree(TreeNode directory) {
//        // 使用层次遍历展示文件夹层级
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(directory);
//        int level = 0;
//
//        while (!queue.isEmpty()) {
//            int size = queue.size();
//            System.out.println("Level " + level + ":");
//            for (int i = 0; i < size; i++) {
//                TreeNode node = queue.poll();
//                System.out.print(node.getName() + " ");
//                // 添加子目录
//                for (TreeNode child : node.getChildren()) {
//                    queue.offer(child);
//                }
//            }
//            level++;
//            System.out.println();
//        }
//    }
//}



// 公司组织架构树
//public class OrganizationStructure {
//    // 层次遍历用于生成组织架构图
//    public List<List<Employee>> getOrgChartByLevels(Department rootDept) {
//        List<List<Employee>> result = new ArrayList<>();
//        if (rootDept == null) return result;
//
//        Queue<Department> queue = new LinkedList<>();
//        queue.offer(rootDept);
//
//        while (!queue.isEmpty()) {
//            int levelSize = queue.size();
//            List<Employee> currentLevel = new ArrayList<>();
//
//            for (int i = 0; i < levelSize; i++) {
//                Department dept = queue.poll();
//                currentLevel.addAll(dept.getEmployees());
//
//                // 添加子部门
//                for (Department subDept : dept.getSubDepartments()) {
//                    queue.offer(subDept);
//                }
//            }
//            result.add(currentLevel);
//        }
//        return result;
//    }
//}



// 风控决策树
//public class RiskDecisionEngine {
//    // 层次遍历用于风险评估流程
//    public RiskAssessmentResult evaluateRisk(Customer customer) {
//        Queue<DecisionNode> queue = new LinkedList<>();
//        queue.offer(rootDecisionNode);
//
//        while (!queue.isEmpty()) {
//            DecisionNode node = queue.poll();
//            DecisionOutcome outcome = node.evaluate(customer);
//
//            if (outcome.isTerminal()) {
//                return outcome.getResult();
//            }
//
//            // 添加下一層決策節點
//            queue.addAll(node.getNextDecisions());
//        }
//        return DEFAULT_RESULT;
//    }
//}



// 技能解锁系统
//public class SkillTreeManager {
//    // 层次遍历用于技能学习路径
//    public List<Skill> getAvailableSkills(Player player) {
//        List<Skill> availableSkills = new ArrayList<>();
//        Queue<SkillNode> queue = new LinkedList<>();
//        queue.offer(rootSkill);
//
//        while (!queue.isEmpty()) {
//            SkillNode node = queue.poll();
//            if (player.canLearn(node.getSkill())) {
//                availableSkills.add(node.getSkill());
//            }
//            // 添加前置技能已满足的下级技能
//            for (SkillNode child : node.getDependencies()) {
//                if (player.hasMastered(child.getRequiredSkill())) {
//                    queue.offer(child);
//                }
//            }
//        }
//        return availableSkills;
//    }
//}



// 技能解锁系统
//public class SkillTreeManager {
//    // 层次遍历用于技能学习路径
//    public List<Skill> getAvailableSkills(Player player) {
//        List<Skill> availableSkills = new ArrayList<>();
//        Queue<SkillNode> queue = new LinkedList<>();
//        queue.offer(rootSkill);
//
//        while (!queue.isEmpty()) {
//            SkillNode node = queue.poll();
//            if (player.canLearn(node.getSkill())) {
//                availableSkills.add(node.getSkill());
//            }
//            // 添加前置技能已满足的下级技能
//            for (SkillNode child : node.getDependencies()) {
//                if (player.hasMastered(child.getRequiredSkill())) {
//                    queue.offer(child);
//                }
//            }
//        }
//        return availableSkills;
//    }
//}


// RBAC权限树
//public class PermissionManager {
//    // 层次遍历用于权限继承检查
//    public Set<Permission> getUserPermissions(User user) {
//        Set<Permission> permissions = new HashSet<>();
//        Queue<Role> queue = new LinkedList<>();
//        queue.addAll(user.getDirectRoles());
//
//        while (!queue.isEmpty()) {
//            Role role = queue.poll();
//            permissions.addAll(role.getPermissions());
//
//            // 添加继承的角色
//            queue.addAll(role.getInheritedRoles());
//        }
//        return permissions;
//    }
//}


/**
 * **************************************************上面很多是多叉树的应用，下面是真正二叉树结构的应用**********************************
 */

/**
 * 1. 表达式解析和计算
 */
// 数学表达式二叉树
class ExpressionTree {
    // 二叉树结构：操作符为内部节点，操作数为叶子节点
    public static class ExprNode {
        String value;  // 操作符或数字
        ExprNode left;
        ExprNode right;

        public ExprNode(String val) {
            this.value = val;
        }
    }

    // 层次遍历用于表达式可视化
    public void printExpressionTree(ExprNode root) {
        if (root == null) return;

        Queue<ExprNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                ExprNode node = queue.poll();
                System.out.print(node.value + " ");

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            System.out.println();
        }
    }

    // ((3 + 5) * 2) 的二叉树表示
    //      *
    //     / \
    //    +   2
    //   / \
    //  3   5
}


/**
 * 2. 霍夫曼编码树
 */
// 数据压缩中的霍夫曼树
class HuffmanTree {
    public static class HuffmanNode {
        char character;
        int frequency;
        HuffmanNode left;
        HuffmanNode right;

        public HuffmanNode(char ch, int freq) {
            this.character = ch;
            this.frequency = freq;
        }
    }

    // 层次遍历用于显示编码树结构
    public void displayHuffmanTree(HuffmanNode root) {
        Queue<HuffmanNode> queue = new LinkedList<>();
        queue.offer(root);
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            System.out.println("Level " + level + ":");
            for (int i = 0; i < size; i++) {
                HuffmanNode node = queue.poll();
                if (node.character != '\0') {
                    System.out.print("'" + node.character + "':" + node.frequency + " ");
                } else {
                    System.out.print("Internal:" + node.frequency + " ");
                }

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            level++;
            System.out.println();
        }
    }
}

/**
 * 3. 二叉搜索树在数据库索引中的应用
 */
// 简化的数据库索引BST
class DatabaseIndex {
    public static class IndexNode {
        int key;           // 索引键值
        Object recordId;   // 记录位置
        IndexNode left;
        IndexNode right;

        public IndexNode(int key, Object recordId) {
            this.key = key;
            this.recordId = recordId;
        }
    }

    // 层次遍历用于索引统计和监控
//    public IndexStats analyzeIndex(IndexNode root) {
//        IndexStats stats = new IndexStats();
//        Queue<IndexNode> queue = new LinkedList<>();
//        queue.offer(root);
//
//        while (!queue.isEmpty()) {
//            IndexNode node = queue.poll();
//            stats.totalNodes++;
//
//            if (node.left == null && node.right == null) {
//                stats.leafNodes++;
//            }
//
//            if (node.left != null) queue.offer(node.left);
//            if (node.right != null) queue.offer(node.right);
//        }
//        return stats;
//    }
}


/**
 * 4. 决策二叉树（Yes/No决策）
 */
// 信贷审批二叉决策树
class CreditApprovalSystem {
    public static class DecisionNode {
        String question;      // 决策问题
        DecisionNode yesBranch;   // 左子树：Yes分支
        DecisionNode noBranch;    // 右子树：No分支
        Boolean finalDecision;    // 叶子节点的最终决定

        public DecisionNode(String question) {
            this.question = question;
        }
    }

    // 层次遍历用于决策流程可视化
    public void visualizeApprovalProcess(DecisionNode root) {
        Queue<DecisionNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            DecisionNode node = queue.poll();
            if (node.finalDecision != null) {
                System.out.println("Final Decision: " + node.finalDecision);
            } else {
                System.out.println("Question: " + node.question);
                if (node.yesBranch != null) queue.offer(node.yesBranch);
                if (node.noBranch != null) queue.offer(node.noBranch);
            }
        }
    }
}
