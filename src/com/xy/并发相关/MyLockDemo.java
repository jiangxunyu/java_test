package com.xy.并发相关;

/**
 * @author jxy
 * @date 2021/7/26
 * @Description
 */
public class MyLockDemo {
    private com.luban.MyLock lock=new com.luban.MyLock();
    private int m=0;
    public int next() throws InterruptedException {
        lock.lock();
        try {
            Thread.sleep(500);
            return m++;
        } finally {
            lock.unlock();
        }
//        Thread.sleep(500);
//        return m++;
    }

    public static void main(String[] args) {
        MyLockDemo demo=new MyLockDemo();
        Thread[] th=new Thread[20];
        for (int i = 0; i < 20; i++) {
            th[i]=new Thread(()->{
                try {
                    System.out.println(demo.next());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
            th[i].start();
        }
    }
}
