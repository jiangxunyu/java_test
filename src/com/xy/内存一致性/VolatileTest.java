package com.xy.内存一致性;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @Author: jxy
 * @DATE: 2021/1/12
 * @Description:
 **/
public class VolatileTest {
    private volatile static boolean flag = true;

    //CAS操作，既可以保存内存一致性，又可以保证原子性
    private static AtomicBoolean flag1 = new AtomicBoolean(true);

    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(()->{
           while (flag){

           }
            System.out.println("threadA over");
        });
        Thread threadB = new Thread(()->{
            while (flag1.get()){
                System.out.println(flag1);
            }
            System.out.println("threadB over");
        });
        threadA.start();
        threadB.start();
        Thread.sleep(100);
        flag = false;
        flag1.getAndSet(false);
    }
}
