package com.xy.test;

public class ThreadTest {

    public static void main(String[] args) {
        CountThread countThread = new CountThread();
        countThread.start();

        System.out.println("等到countThread线程计算结束...");
        synchronized (countThread){
            try {
                countThread.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("计算的结果是："+countThread.total);
        }
        System.out.println("计算的结果1是："+countThread.total);
    }

}

class CountThread extends Thread{
    int total = 0;
    @Override
    public void run() {
        synchronized (this){
            for (int i = 0; i < 100; i++) {
                total = total + 1;
            }
            this.notify();
        }
    }
}
