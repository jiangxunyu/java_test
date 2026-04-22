package com.luban;

import java.util.concurrent.TimeUnit;

/**
 * @author jxy
 * @date 2021/7/8
 * @Description
 */
public class SynchronizedDemo01 {

    public synchronized void test(){
        try {
            synchronized (this){
                int i = 10;
            }
            TimeUnit.SECONDS.sleep(2);
            System.out.println(Thread.currentThread().getName()+"is running");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void test1(){
        synchronized (this) {
            try {
                synchronized (this) {
                    TimeUnit.SECONDS.sleep(2);
                    System.out.println(Thread.currentThread().getName() + "is running");
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
