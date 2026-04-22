package com.xy.并发相关;
public class WaitAndNotifyDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread myThread = new MyThread();
        synchronized (myThread) {
            try {
                myThread.start();
                System.out.println("主线程睡眠3s");
                // 主线程睡眠3s
                Thread.sleep(3000);
                System.out.println("before wait");
                // 阻塞主线程，异常捕获，获取锁异常
                myThread.wait();
                System.out.println("after wait");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class MyThread extends Thread {

    public void run() {
        synchronized (this) {
            System.out.println("before notify");
            //必须等当前线程执行完才能让其他线程继续执行，释放锁
            notify();
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("after notify");
        }
    }
}

