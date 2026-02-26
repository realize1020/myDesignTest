package com.example.design.multiThread.等待和唤醒机制.three;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 等待唤醒机制Demo
 * 模拟游戏中的线程控制：通过定时自动控制演示等待唤醒机制
 *
 * 创建了一个更简单的等待唤醒机制Demo。这个版本完全避免了复杂的键盘监听和图形界面，使用 自动定时控制 来演示等待唤醒机制。
 *
 * ## 新Demo的特点
 * ### 🎯 完全简化
 * - 无需键盘输入
 * - 无需图形界面
 * - 无需用户交互
 * - 自动运行演示
 * ### ⏱️ 自动控制逻辑
 * - 控制线程 ：每5秒自动切换暂停/继续状态
 * - 运行时间 ：总共运行30秒（6个周期）
 * - 自动结束 ：演示完成后自动停止所有线程
 * ### 🧵 线程模拟
 * - 生物线程 ：每秒执行一次动作
 * - 子弹线程 ：每0.8秒发射一颗子弹
 * - 战场监听线程 ：每1.5秒检查战场状态
 */
public class WaitNotifyDemo {
    
    // 共享的游戏状态对象（相当于battleState）
    private static final GameState gameState = new GameState();
    
    // 控制标志
    private static final AtomicBoolean running = new AtomicBoolean(true);
    
    public static void main(String[] args) {
        System.out.println("=== 等待唤醒机制Demo ===");
        System.out.println("演示说明：");
        System.out.println("程序将自动演示等待唤醒机制");
        System.out.println("每5秒自动切换暂停/继续状态");
        System.out.println("运行30秒后自动结束");
        System.out.println("========================\n");
        
        // 启动控制线程（模拟用户输入）
        Thread controlThread = new Thread(new ControlThread(), "控制线程");
        
        // 启动所有工作线程
        gameState.setGameStarted(true);
        Thread creatureThread = new Thread(new CreatureListener(), "生物线程");
        Thread bulletThread = new Thread(new BulletListener(), "子弹线程");
        Thread battleListener = new Thread(new BattleListener(), "战场监听线程");
        
        controlThread.start();
        creatureThread.start();
        bulletThread.start();
        battleListener.start();
        
        System.out.println("✓ 所有线程已启动，开始自动演示...\n");
        
        // 等待所有线程结束
        try {
            controlThread.join();
            creatureThread.join();
            bulletThread.join();
            battleListener.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n程序演示结束");
    }
    
    /**
     * 控制线程：自动切换暂停/继续状态
     */
    static class ControlThread implements Runnable {
        @Override
        public void run() {
            int cycleCount = 0;
            
            while (running.get() && cycleCount < 6) { // 运行6个周期（30秒）
                try {
                    Thread.sleep(5000); // 每5秒切换一次状态
                    
                    synchronized (gameState) {
                        if (gameState.isGamePaused()) {
                            // 如果已暂停，则恢复
                            gameState.setGamePaused(false);
                            gameState.notifyAll();
                            System.out.println("\n[控制] 状态切换 - 游戏继续，所有线程被唤醒");
                        } else {
                            // 如果正在运行，则暂停
                            gameState.setGamePaused(true);
                            System.err.println("\n[控制] 状态切换 - 游戏暂停，所有线程进入等待");
                        }
                    }
                    
                    cycleCount++;
                    
                } catch (InterruptedException e) {
                    System.out.println("[控制线程] 被中断");
                    break;
                }
            }
            
            // 演示结束，停止所有线程
            synchronized (gameState) {
                gameState.setGameStarted(false);
                gameState.setGamePaused(false); // 确保能唤醒所有线程
                gameState.notifyAll();
            }
            running.set(false);
            System.out.println("\n[控制] 演示结束 - 停止所有线程");
        }
    }
    
    /**
     * 游戏状态类（相当于battleState）
     */
    static class GameState {
        private boolean gameStarted = false;
        private boolean gamePaused = false;
        
        public synchronized boolean isGameStarted() {
            return gameStarted;
        }
        
        public synchronized void setGameStarted(boolean gameStarted) {
            this.gameStarted = gameStarted;
        }
        
        public synchronized boolean isGamePaused() {
            return gamePaused;
        }
        
        public synchronized void setGamePaused(boolean gamePaused) {
            this.gamePaused = gamePaused;
        }
    }
    
    /**
     * 生物监听线程（模拟Creature线程）
     */
    static class CreatureListener implements Runnable {
        @Override
        public void run() {
            System.out.println("[生物线程] 线程启动");
            int actionCount = 0;
            
            while (gameState.isGameStarted()) {
                try {
                    // 检查游戏是否暂停
                    synchronized (gameState) {
                        while (gameState.isGamePaused()) {
                            System.err.println("[生物线程] 游戏暂停，进入等待状态...");
                            gameState.wait(); // 等待唤醒
                            System.err.println("[生物线程] 被唤醒，继续执行");
                        }
                    }
                    
                    // 模拟生物行为
                    Thread.sleep(1000); // 每秒执行一次
                    actionCount++;
                    System.out.println("[生物线程] 执行第" + actionCount + "次动作");
                    
                } catch (InterruptedException e) {
                    System.out.println("[生物线程] 被中断");
                    break;
                }
            }
            System.out.println("[生物线程] 线程结束");
        }
    }
    
    /**
     * 子弹监听线程（模拟BulletController线程）
     */
    static class BulletListener implements Runnable {
        @Override
        public void run() {
            System.out.println("[子弹线程] 线程启动");
            int bulletCount = 0;
            
            while (gameState.isGameStarted()) {
                try {
                    // 检查游戏是否暂停
                    synchronized (gameState) {
                        while (gameState.isGamePaused()) {
                            System.err.println("[子弹线程] 游戏暂停，进入等待状态...");
                            gameState.wait(); // 等待唤醒
                            System.out.println("[子弹线程] 被唤醒，继续执行");
                        }
                    }
                    
                    // 模拟子弹行为
                    Thread.sleep(800); // 每0.8秒执行一次
                    bulletCount++;
                    System.out.println("[子弹线程] 发射第" + bulletCount + "颗子弹");
                    
                } catch (InterruptedException e) {
                    System.out.println("[子弹线程] 被中断");
                    break;
                }
            }
            System.out.println("[子弹线程] 线程结束");
        }
    }
    
    /**
     * 战场监听线程（模拟BattleController线程）
     */
    static class BattleListener implements Runnable {
        @Override
        public void run() {
            System.out.println("[战场监听线程] 线程启动");
            
            while (gameState.isGameStarted()) {
                try {
                    // 检查游戏是否暂停
                    synchronized (gameState) {
                        while (gameState.isGamePaused()) {
                            System.err.println("[战场监听线程] 游戏暂停，进入等待状态...");
                            gameState.wait(); // 等待唤醒
                            System.out.println("[战场监听线程] 被唤醒，继续监听");
                        }
                    }
                    
                    // 模拟战场监听
                    Thread.sleep(1500); // 每1.5秒检查一次
                    System.out.println("[战场监听线程] 检查战场状态...");
                    
                } catch (InterruptedException e) {
                    System.out.println("[战场监听线程] 被中断");
                    break;
                }
            }
            System.out.println("[战场监听线程] 线程结束");
        }
    }
}