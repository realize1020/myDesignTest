package com.example.design.multiThread.等待和唤醒机制.one;

import java.util.Scanner;

/**
 * 等待唤醒机制Demo
 * 模拟游戏中的线程控制：通过键盘输入唤醒等待的线程
 *
 * 问题：控制台一直在输出日志，无法输入暂停命令!!!!
 */
public class WaitNotifyDemo {
    
    // 共享的游戏状态对象（相当于battleState）
    private static final GameState gameState = new GameState();
    
    public static void main(String[] args) {
        System.out.println("=== 等待唤醒机制Demo ===");
        System.out.println("命令说明：");
        System.out.println("start - 启动所有线程");
        System.out.println("pause - 暂停游戏（所有线程等待）");
        System.out.println("resume - 恢复游戏（唤醒所有线程）");
        System.out.println("stop - 停止游戏（结束所有线程）");
        System.out.println("exit - 退出程序");
        System.out.println("========================\n");
        
        // 创建多个监听线程
        Thread creatureThread = new Thread(new CreatureListener(), "生物线程");
        Thread bulletThread = new Thread(new BulletListener(), "子弹线程");
        Thread battleListener = new Thread(new BattleListener(), "战场监听线程");
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print("请输入命令: ");
            String command = scanner.nextLine().trim().toLowerCase();
            
            switch (command) {
                case "start":
                    gameState.setGameStarted(true);
                    creatureThread.start();
                    bulletThread.start();
                    battleListener.start();
                    System.out.println("✓ 所有线程已启动");
                    break;
                    
                case "pause":
                    gameState.setGamePaused(true);
                    System.out.println("✓ 游戏已暂停，所有线程进入等待状态");
                    break;
                    
                case "resume":
                    /**
                     * 1. wait/notify 机制要求
                     * gameState.wait() 和 gameState.notifyAll() 方法必须在同步块中调用
                     * 这是 Java wait/notify 机制的基本要求，否则会抛出 IllegalMonitorStateException
                     * 2. 数据一致性保证
                     * gameState.setGamePaused(false) 修改共享状态
                     * 需要与等待线程中的读取操作保持原子性，防止竞态条件
                     * 3. 正确的唤醒模式
                     * 等待线程是在 synchronized(gameState) 块中调用 wait() 的
                     * 唤醒时也必须持有相同的锁才能调用 notifyAll()
                     */
                    synchronized (gameState) {
                        gameState.setGamePaused(false);
                        gameState.notifyAll(); // 唤醒所有等待的线程
                    }
                    System.out.println("✓ 游戏已恢复，所有线程被唤醒");
                    break;
                    
                case "stop":
                    synchronized (gameState) {
                        gameState.setGameStarted(false);
                        gameState.notifyAll(); // 唤醒所有等待的线程
                    }
                    System.out.println("✓ 游戏已停止，所有线程将结束");
                    break;
                    
                case "exit":
                    System.out.println("程序退出");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("❌ 未知命令，请重新输入");
            }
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
                            System.out.println("[生物线程] 游戏暂停，进入等待状态...");
                            gameState.wait(); // 等待唤醒
                            System.out.println("[生物线程] 被唤醒，继续执行");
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
                        /**
                         * 阻塞的具体表现
                         * 执行流程中断：线程在 gameState.wait() 处停止，不会执行后面的 println 和 actionCount++
                         * 资源释放：线程释放 synchronized(gameState) 块持有的锁，允许其他线程获取锁
                         * 状态保存：线程的状态和上下文被保存，等待唤醒后从 wait() 后面继续执行
                         */
                        while (gameState.isGamePaused()) {
                            System.out.println("[子弹线程] 游戏暂停，进入等待状态...");
                            gameState.wait(); // 等待唤醒,调用 gameState.wait() 会使当前线程进入等待状态，释放对 gameState 对象的锁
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
                            System.out.println("[战场监听线程] 游戏暂停，进入等待状态...");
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