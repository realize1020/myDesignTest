package com.example.design.multiThread.等待和唤醒机制.two;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

/**
 * 等待唤醒机制Demo
 * 模拟游戏中的线程控制：通过键盘空格键控制暂停/继续，Esc键结束程序
 *
 * ## 主要改进
 * ### 1. 键盘控制机制
 * - 空格键 ：暂停/继续游戏
 * - Esc键 ：结束程序
 * - 不再需要控制台输入，避免输出干扰
 * ### 2. 图形化界面
 * - 创建一个简单的Swing窗口用于接收键盘事件
 * - 窗口显示操作提示
 * - 自动获得焦点，确保键盘事件能被正确捕获
 * ### 3. 运行流程
 * 1. 程序启动后自动创建所有线程
 * 2. 显示键盘监听窗口
 * 3. 用户点击窗口后即可使用键盘控制
 * 4. 线程输出在控制台显示，不影响键盘操作
 */
public class WaitNotifyDemo {

    // 共享的游戏状态对象（相当于battleState）
    private static final GameState gameState = new GameState();

    public static void main(String[] args) {
        System.out.println("=== 等待唤醒机制Demo ===");
        System.out.println("控制说明：");
        System.out.println("空格键 - 暂停/继续游戏");
        System.out.println("Esc键 - 结束程序");
        System.out.println("========================\n");

        // 创建键盘监听窗口
        createKeyboardListener();

        // 启动所有线程
        gameState.setGameStarted(true);
        Thread creatureThread = new Thread(new CreatureListener(), "生物线程");
        Thread bulletThread = new Thread(new BulletListener(), "子弹线程");
        Thread battleListener = new Thread(new BattleListener(), "战场监听线程");

        creatureThread.start();
        bulletThread.start();
        battleListener.start();

        System.out.println("✓ 所有线程已启动，程序开始运行...");
        System.out.println("请点击窗口并按下空格键或Esc键进行控制\n");

        // 等待所有线程结束
        try {
            creatureThread.join();  // main线程等待生物线程结束
            bulletThread.join();    // main线程等待子弹线程结束
            battleListener.join();  // main线程等待战场线程结束
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("程序正常结束");
        System.exit(0);
    }

    /**
     * 创建键盘监听窗口
     */
    private static void createKeyboardListener() {
        JFrame frame = new JFrame("键盘监听窗口 - 请点击此窗口后按空格键或Esc键");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);

        JLabel label = new JLabel("<html><center>请点击此窗口<br>空格键: 暂停/继续<br>Esc键: 退出程序</center></html>", JLabel.CENTER);
        frame.add(label);

        // 添加键盘监听器
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE:
                        // 空格键：暂停/继续
                        synchronized (gameState) {
                            if (gameState.isGamePaused()) {
                                // 如果已暂停，则恢复
                                gameState.setGamePaused(false);
                                gameState.notifyAll();
                                System.out.println("\n[键盘] 空格键按下 - 游戏继续，所有线程被唤醒");
                            } else {
                                // 如果正在运行，则暂停
                                gameState.setGamePaused(true);
                                System.out.println("\n[键盘] 空格键按下 - 游戏暂停，所有线程进入等待");
                            }
                        }
                        break;

                    case KeyEvent.VK_ESCAPE:
                        // Esc键：结束程序
                        synchronized (gameState) {
                            gameState.setGameStarted(false);
                            gameState.setGamePaused(false); // 确保能唤醒所有线程
                            gameState.notifyAll();
                        }
                        System.out.println("\n[键盘] Esc键按下 - 程序结束中...");
                        break;
                }
            }
        });

        frame.setVisible(true);
        frame.requestFocus(); // 确保窗口获得焦点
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
                        while (gameState.isGamePaused()) {
                            System.out.println("[子弹线程] 游戏暂停，进入等待状态...");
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