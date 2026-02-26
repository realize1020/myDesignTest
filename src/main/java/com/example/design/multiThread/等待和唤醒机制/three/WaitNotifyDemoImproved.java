package com.example.design.multiThread.等待和唤醒机制.three;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 改进版等待唤醒机制Demo
 * 使用更高效的锁机制提高线程响应及时性
 *
 * 你说到了一个非常重要的问题！Java的等待唤醒机制确实存在 即时性不足 的问题，这主要是由以下几个原因造成的：
 *
 * ## 等待唤醒机制的即时性问题
 * ### 1. 线程调度延迟
 * - 线程被唤醒后，需要等待CPU调度才能继续执行
 * - 操作系统线程调度有一定的时间片轮转延迟
 * ### 2. 锁竞争
 * - 多个线程同时被唤醒时，需要竞争锁资源
 * - 只有一个线程能获得锁，其他线程需要等待
 * ### 3. 检查时机问题
 * 从你的Demo中可以看到：
 *
 * ```
 * 线程在sleep期间无法响应暂停
 * Thread.sleep(800)；在这800ms内，即使状态改变也无法立即响应
 * ```
 * ## 改进方案：提高响应及时性
 * 让我为你提供一个改进版的Demo，解决即时性问题
 *
 * ## 主要改进点
 * ### 1. 使用更高效的锁机制
 * ```
 * ```
 * 优势 ：
 *
 * - Condition 提供更精确的线程控制
 * - ReentrantLock 支持公平锁，减少线程饥饿
 * - 可以中断等待，提高响应性
 * ### 2. 使用 volatile 确保状态可见性
 * ```
 * 优势 ：
 *
 * - 确保所有线程立即看到状态变化
 * - 避免CPU缓存导致的延迟
 * ### 3. 减少sleep时间，增加状态检查频率
 * ```
 * 优势 ：
 *
 * - 最大延迟从1秒降低到100ms
 * - 线程能更快检测到状态变化
 * ### 4. 更细粒度的锁控制
 * - 只在必要时获取锁
 * - 尽快释放锁资源
 * - 减少锁竞争时间
 * ## 预期改进效果
 * 原始版本的问题 ：
 *
 * - 线程在sleep期间完全无法响应状态变化
 * - 最大延迟可达1秒（生物线程）或0.8秒（子弹线程）
 * 改进版本的效果 ：
 *
 * - 最大延迟降低到100ms
 * - 线程能立即检测到暂停状态
 * - 唤醒后能更快获得CPU调度
 * ## 实际游戏中的优化建议
 * 对于葫芦娃游戏这样的实时应用，还可以考虑：
 *
 * ### 1. 使用中断机制
 * ```
 * //在需要立即停止时中断线程
 * thread.interrupt();
 * ```
 * ### 2. 使用CountDownLatch或CyclicBarrier
 * - 更适合需要同步多个线程的场景
 * ### 3. 避免长时间sleep
 * - 使用 Object.wait(timeout) 替代 Thread.sleep()
 * - 设置合理的超时时间
 * ### 4. 考虑使用消息队列
 * - 线程间通过消息通信
 * - 更解耦，响应更及时
 * ## 总结
 * 等待唤醒机制的即时性确实有限 ，但通过合理的优化可以显著改善：
 *
 * 1. 技术选型 ：选择更高效的锁机制
 * 2. 架构设计 ：减少阻塞时间，增加检查频率
 * 3. 状态管理 ：使用volatile确保可见性
 * 4. 资源管理 ：细粒度控制锁的使用
 *
 * 这个改进方案同样适用于你的葫芦娃游戏项目，可以显著提高游戏控制的响应性。
 */
public class WaitNotifyDemoImproved {
    
    // 使用ReentrantLock和Condition替代synchronized
    private static final ReentrantLock lock = new ReentrantLock();
    private static final Condition condition = lock.newCondition();
    
    // 共享的游戏状态
    private static volatile boolean gameStarted = true;
    private static volatile boolean gamePaused = false;
    
    // 控制标志
    private static final AtomicBoolean running = new AtomicBoolean(true);
    
    public static void main(String[] args) {
        System.out.println("=== 改进版等待唤醒机制Demo ===");
        System.out.println("改进点：");
        System.out.println("1. 使用ReentrantLock和Condition替代synchronized");
        System.out.println("2. 使用volatile变量确保状态可见性");
        System.out.println("3. 减少sleep时间，增加状态检查频率");
        System.out.println("4. 使用更细粒度的锁控制");
        System.out.println("============================\n");
        
        // 启动控制线程
        Thread controlThread = new Thread(new ImprovedControlThread(), "控制线程");
        
        // 启动所有工作线程
        Thread creatureThread = new Thread(new ImprovedCreatureListener(), "生物线程");
        Thread bulletThread = new Thread(new ImprovedBulletListener(), "子弹线程");
        Thread battleListener = new Thread(new ImprovedBattleListener(), "战场监听线程");
        
        controlThread.start();
        creatureThread.start();
        bulletThread.start();
        battleListener.start();
        
        System.out.println("✓ 所有线程已启动，开始改进版演示...\n");
        
        // 等待所有线程结束
        try {
            controlThread.join();
            creatureThread.join();
            bulletThread.join();
            battleListener.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n改进版演示结束");
    }
    
    /**
     * 改进的控制线程
     */
    static class ImprovedControlThread implements Runnable {
        @Override
        public void run() {
            int cycleCount = 0;
            
            while (running.get() && cycleCount < 6) {
                try {
                    Thread.sleep(5000); // 每5秒切换一次状态
                    
                    lock.lock();
                    try {
                        if (gamePaused) {//如果游戏正在暂停中
                            // 恢复游戏
                            gamePaused = false;
                            condition.signalAll(); // 唤醒所有等待线程
                            System.out.println("\n[控制] 状态切换 - 游戏继续，立即唤醒所有线程");
                        } else {
                            // 暂停游戏
                            gamePaused = true;
                            System.err.println("\n[控制] 状态切换 - 游戏暂停，等待线程进入等待状态");
                        }
                    } finally {
                        lock.unlock();
                    }
                    
                    cycleCount++;
                    
                } catch (InterruptedException e) {
                    System.out.println("[控制线程] 被中断");
                    break;
                }
            }
            
            // 演示结束
            lock.lock();
            try {
                gameStarted = false;
                gamePaused = false;
                condition.signalAll();
            } finally {
                lock.unlock();
            }
            running.set(false);
            System.out.println("\n[控制] 演示结束 - 立即停止所有线程");
        }
    }
    
    /**
     * 改进的生物线程：提高响应及时性
     */
    static class ImprovedCreatureListener implements Runnable {
        @Override
        public void run() {
            System.out.println("[生物线程] 线程启动（改进版）");
            int actionCount = 0;
            
            while (gameStarted) {
                try {
                    // 使用更短的sleep时间，增加状态检查频率
                    for (int i = 0; i < 10; i++) { // 将1秒拆分为10个100ms
                        Thread.sleep(100);
                        
                        // 高频检查暂停状态
                        if (gamePaused) {
                            lock.lock();
                            try {
                                System.err.println("[生物线程] 检测到暂停，立即进入等待...");
                                while (gamePaused && gameStarted) {
                                    condition.await(); // 等待唤醒
                                }
                                if (!gameStarted) break;
                                System.out.println("[生物线程] 被立即唤醒，继续执行");
                            } finally {
                                lock.unlock();
                            }
                        }
                    }
                    
                    actionCount++;
                    System.out.println("[生物线程] 执行第" + actionCount + "次动作（响应更快）");
                    
                } catch (InterruptedException e) {
                    System.out.println("[生物线程] 被中断");
                    break;
                }
            }
            System.out.println("[生物线程] 线程结束");
        }
    }
    
    /**
     * 改进的子弹线程：使用轮询+条件等待
     */
    static class ImprovedBulletListener implements Runnable {
        @Override
        public void run() {
            System.out.println("[子弹线程] 线程启动（改进版）");
            int bulletCount = 0;
            
            while (gameStarted) {
                try {
                    // 更细粒度的控制
                    for (int i = 0; i < 8; i++) { // 将0.8秒拆分为8个100ms
                        Thread.sleep(100);
                        
                        // 立即响应暂停状态
                        if (gamePaused) {
                            lock.lock();
                            try {
                                System.err.println("[子弹线程] 检测到暂停，立即进入等待...");
                                while (gamePaused && gameStarted) {
                                    condition.await();
                                }
                                if (!gameStarted) break;
                                System.out.println("[子弹线程] 被立即唤醒，继续执行");
                            } finally {
                                lock.unlock();
                            }
                        }
                    }
                    
                    bulletCount++;
                    System.out.println("[子弹线程] 发射第" + bulletCount + "颗子弹（响应更快）");
                    
                } catch (InterruptedException e) {
                    System.out.println("[子弹线程] 被中断");
                    break;
                }
            }
            System.out.println("[子弹线程] 线程结束");
        }
    }
    
    /**
     * 改进的战场监听线程
     */
    static class ImprovedBattleListener implements Runnable {
        @Override
        public void run() {
            System.out.println("[战场监听线程] 线程启动（改进版）");
            
            while (gameStarted) {
                try {
                    // 更频繁的状态检查
                    for (int i = 0; i < 15; i++) { // 将1.5秒拆分为15个100ms
                        Thread.sleep(100);
                        
                        if (gamePaused) {
                            lock.lock();
                            try {
                                System.err.println("[战场监听] 检测到暂停，立即进入等待...");
                                while (gamePaused && gameStarted) {
                                    condition.await();
                                }
                                if (!gameStarted) break;
                                System.out.println("[战场监听] 被立即唤醒，继续监听");
                            } finally {
                                lock.unlock();
                            }
                        }
                    }
                    
                    System.out.println("[战场监听线程] 检查战场状态（响应更快）");
                    
                } catch (InterruptedException e) {
                    System.out.println("[战场监听线程] 被中断");
                    break;
                }
            }
            System.out.println("[战场监听线程] 线程结束");
        }
    }
}