package com.example.design.leetcode.堆.HeavyKeeper算法;

import java.util.*;
import java.util.concurrent.*;

/**
 * HeavyKeeperV2 算法调试 Demo
 *
 * 模拟场景：100 个不同的 blogId 被不同频率访问
 *   - 3 个超级热点（blog:1, blog:2, blog:3）被高频访问
 *   - 其余 97 个冷门博客少量访问
 *
 * 运行方式：直接 main，按步骤观察控制台输出
 */
public class HeavyKeeperV2Test {

    private static final int TOP_K = 5;        // 追踪 Top-5
    private static final int WIDTH = 64;       // 每层桶数（调小方便观察冲突）
    private static final int DEPTH = 4;        // 4 层哈希
    private static final double DECAY = 1.08;  // 衰减底数
    private static final int MIN_COUNT = 5;    // 低于 5 次不进候选

    public static void main(String[] args) {
        HeavyKeeperV2 hk = new HeavyKeeperV2(TOP_K, WIDTH, DEPTH, DECAY, MIN_COUNT);

        // ==================== 阶段 1：模拟流量 ====================
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   阶段 1：模拟访问流量                     ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // 模拟 100 个博客，访问分布不均衡
        Random rand = new Random(42);

        for (int round = 0; round < 3; round++) {
            System.out.println(">>> 第 " + (round + 1) + " 轮访问 <<<");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 50; i++) sb.append("─");
            System.out.println(sb.toString());

            // 超级热点：blog:1 ~ blog:3，每轮各 500 次
            for (int hot = 1; hot <= 3; hot++) {
                for (int i = 0; i < 500; i++) {
                    AddResult result = hk.add("blog:" + hot, 1);
                    // 只打印前几次，观察何时进入 Top-K
                    if (i < 3) {
                        System.out.printf("  add(blog:%d) → expelled=%s, isHot=%b%n",
                                hot, result.getExpelledKey(), result.isHotKey());
                    }
                }
            }
            System.out.printf("  ... blog:1~3 各访问 500 次 ...%n");

            // 温热点：blog:10 ~ blog:15，每轮各 100 次
            for (int warm = 10; warm <= 15; warm++) {
                for (int i = 0; i < 100; i++) {
                    hk.add("blog:" + warm, 1);
                }
            }
            System.out.printf("  ... blog:10~15 各访问 100 次 ...%n");

            // 冷数据：剩余 blog:20~99，每轮各 1 次
            for (int cold = 20; cold < 100; cold++) {
                hk.add("blog:" + cold, 1);
            }
            System.out.printf("  ... blog:20~99 各访问 1 次 ...%n");

            // 每轮结束打印 Top-K
            printTopK(hk);
            System.out.println();
        }

        // ==================== 阶段 2：观察被驱逐的 key ====================
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   阶段 2：查看被驱逐队列 (expelledQueue)    ║");
        System.out.println("╚══════════════════════════════════════════╝");
        BlockingQueue<Item> expelled = hk.expelled();
        List<Item> expelledList = new ArrayList<>();
        expelled.drainTo(expelledList);
        System.out.println("被驱逐的 key（共 " + expelledList.size() + " 个）：");
        for (Item item : expelledList) {
            System.out.printf("  %s → count=%d%n", item.key(), item.count());
        }
        System.out.println();

        // ==================== 阶段 3：测试 fading（时间衰减） ====================
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   阶段 3：时间衰减 (fading)                ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("衰减前 Top-K：");
        printTopK(hk);

        // 执行一次衰减（所有计数减半）
        hk.fading();
        System.out.println("执行 fading()（所有计数右移 1 位 = 除以 2）");
        System.out.println("衰减后 Top-K：");
        printTopK(hk);
        System.out.println();

        // ==================== 阶段 4：新热点出现 ====================
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   阶段 4：新热点 blog:999 冲击 Top-K        ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("当前 Top-K 堆顶（门槛）：");
        hk.list().stream()
                .min(Comparator.comparingInt(Item::count))
                .ifPresent(item -> System.out.printf("  最弱热点: %s → count=%d%n", item.key(), item.count()));

        System.out.println("blog:999 高速访问 1000 次...");
        for (int i = 0; i < 1000; i++) {
            AddResult r = hk.add("blog:999", 1);
            if (r.isHotKey() && i < 3) {
                System.out.printf("  blog:999 第 %d 次 → 进入 Top-K！ expelled=%s%n",
                        i + 1, r.getExpelledKey());
            }
        }
        System.out.println("最终 Top-K：");
        printTopK(hk);

        // ==================== 阶段 5：持续观察 isHot 变化 ====================
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   阶段 5：冷 key blog:777 尝试进入 Top-K    ║");
        System.out.println("╚══════════════════════════════════════════╝");
        for (int i = 0; i < 15; i++) {
            AddResult r = hk.add("blog:777", 1);
            System.out.printf("  第 %2d 次: isHot=%b, maxCount估值会逐步增长%n",
                    i + 1, r.isHotKey());
        }
        System.out.println();

        // ==================== 阶段 6：总览 ====================
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   最终总览                                ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.printf("累计处理总流量: %d%n", hk.total());
        printTopK(hk);
    }

    /**
     * 打印当前 Top-K（按 count 降序）
     */
    private static void printTopK(TopK hk) {
        List<Item> list = hk.list();
        System.out.println("  ┌─ 当前 Top-" + Math.min(list.size(), TOP_K) + " ─────────────────────────────┐");
        int rank = 1;
        for (Item item : list) {
            int count = Math.min(item.count() / 20, 30);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < count; i++) sb.append("█");
            String bar = sb.toString();
            System.out.printf("  │ #%d %-20s count=%-6d %s%n",
                    rank++, item.key(), item.count(), bar);
        }
        System.out.println("  └────────────────────────────────────────┘");
    }
}