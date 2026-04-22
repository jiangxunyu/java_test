package com.xy.test.线程中断;

public class InterruptedThread1 extends Thread {
    @Override
    public void run() {
        try {
            System.out.println("run-----------start");
            Thread.sleep(5000);
            System.out.println("run-----------end");
        } catch (InterruptedException e) {
            System.out.println("在沉睡中被停止！进入catch，线程的是否处于停止状态：" + this.isInterrupted());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        InterruptedThread1 interruptedThread = new InterruptedThread1();
        interruptedThread.start();
        try {
//            Thread.sleep(2000);
            System.out.println("状态："+InterruptedThread1.interrupted());
            interruptedThread.interrupt();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
