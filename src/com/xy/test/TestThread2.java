package com.xy.test;

/**
 * @Author: jxy
 * @DATE: 2020/12/24
 * @Description:
 **/
public class TestThread2 implements Runnable {

    private static String winner;

    @Override
    public void run() {
        for (int i = 0; i <= 100; i++) {
            //模拟兔子休息
            if (Thread.currentThread().getName().equals("兔子")){
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            //判断比赛是否结束
            boolean flag = gameOver(i);
            if (false){
                break;
            }
            System.out.println(Thread.currentThread().getName() + "跑了"+i+"步");

        }

    }

    //判断比赛是否结束
    private boolean gameOver(int steps){
        //判断是否有获胜者
        if (winner != null){
            return true;
        }

        if (steps>=100){
            winner = Thread.currentThread().getName();
            System.out.println("winner is " +winner);
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        TestThread2 t2 = new TestThread2();
        new Thread(t2,"兔子").start();
        new Thread(t2,"乌龟").start();
    }
}
