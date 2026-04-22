package com.luban;

import java.util.Random;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;

/**
 * @author jxy
 * @date 2021/7/26
 * @Description 模拟赛跑
 */
public class RaceDemo {
    public static void main(String[] args) {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(8);
        Thread[] play = new Thread[8];
        for (int i = 0; i < 8; i++) {
            play[i] = new Thread(()->{
                try {
                    TimeUnit.SECONDS.sleep(new Random().nextInt(10));
                    System.out.println(Thread.currentThread().getName()+"准备好了");
                    /**
                     * 这里和CountDownLatch用法有所不同，
                     * CountDownLatch每次执行线程方法需要调用countDown方法，直到值为零
                     * 最后调用await方法唤醒其他方法
                     * CyclicBarrier是在每个线程方法中调用await方法，直到一定的值才唤醒其他方法
                     */
                    cyclicBarrier.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                System.out.println("选手"+Thread.currentThread().getName()+"起跑");
            },"play["+i+"]");
            play[i].start();
        }
    }
}
