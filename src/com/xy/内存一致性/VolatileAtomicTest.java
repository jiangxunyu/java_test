package com.xy.内存一致性;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Author: jxy
 * @DATE: 2021/1/12
 * @Description:
 **/
public class VolatileAtomicTest {
    private volatile static int count = 0;

    //AtomicInteger可以保证一致性和原子性
    private static AtomicInteger count1 = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Task task = new Task();
        Task1 task1 = new Task1();
        Thread threadA = new Thread(task);
        Thread threadB = new Thread(task);
        Thread threadC = new Thread(task1);
        Thread threadD = new Thread(task1);
        threadA.start();
        threadB.start();
        threadC.start();
        threadD.start();
        //主线程等待AB执行完毕！
        threadA.join();
        threadB.join();
        threadC.join();
        threadD.join();
        System.out.println("累加count=" + count);
        System.out.println("累加count1=" + count1);
    }

    private static class Task implements Runnable {
        @Override
        public void run() {
            synchronized (this) {
                for (int i = 0; i < 10000; i++) {
                    count++;
                }
            }
        }
    }

    private static class Task1 implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 10000; i++) {
                count1.getAndAdd(1);
            }
        }
    }
}
