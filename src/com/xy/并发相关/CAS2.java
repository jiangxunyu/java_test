package com.luban;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicStampedReference;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/**
 * @author jxy
 * @date 2021/7/23
 * @Description
 */
public class CAS2 {
    private static volatile Integer m = 0;
    private static AtomicInteger atomicI = new AtomicInteger(100);
    private static AtomicStampedReference as1 = new AtomicStampedReference(100,1);
    //这里有个坑，对于上面的as1来说，默认是int类型，使用compareAndSet方法时如果数值超过127，每次返回的结果都为false，所以最好使用下面的Integer泛型
    private static AtomicStampedReference<Integer> as2 = new AtomicStampedReference(100,1);

    public static void main(String[] args) throws InterruptedException {
//        Thread t1 = new Thread(()->{
//            System.out.println(atomicI.compareAndSet(100,110));
//        });
//        t1.start();
//        Thread t2 = new Thread(()->{
//            System.out.println(atomicI.compareAndSet(110,100));
//        });
//        t2.start();
//        Thread t3 = new Thread(()->{
//            System.out.println(atomicI.compareAndSet(100,120));
//        });
//        t3.start();
//
//        System.out.println("================================");

        Thread tf1 = new Thread(()->{
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println(as1.compareAndSet(100,110,as1.getStamp(),as1.getStamp()+1));
        });
        tf1.start();

        Thread tf2 = new Thread(()->{
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println(as1.compareAndSet(110,100,as1.getStamp(),as1.getStamp()+1));
        });
        tf2.start();

        Thread tf3 = new Thread(()->{
            int stamp = as1.getStamp();
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(as1.compareAndSet(100,120,stamp,stamp+1));
        });
        tf3.start();
    }
}
