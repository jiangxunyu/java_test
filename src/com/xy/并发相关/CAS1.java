package com.luban;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author jxy
 * @date 2021/7/23
 * @Description
 */
public class CAS1 {
    private static Integer m = 0;
    private static AtomicInteger atomicI = new AtomicInteger(0);
    public static void increase1(){
        m++;
    }
    public static void increase2(){
        atomicI.incrementAndGet();
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] t = new Thread[20];
        for (int i = 0; i < 20; i++) {
            t[i] = new Thread(()->{
                CAS1.increase1();
            });
            t[i].start();
//            t[i].join();
        }
        Thread.sleep(1000);
        System.out.println(m);

        Thread[] t1 = new Thread[20];
        for (int i = 0; i < 20; i++) {
            t1[i] = new Thread(()->{
                CAS1.increase2();
            });
            t1[i].start();
//            t1[i].join();
        }
        Thread.sleep(1000);
        System.out.println("atomicI:"+atomicI);
    }
}
