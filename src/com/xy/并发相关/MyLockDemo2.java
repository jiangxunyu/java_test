package com.luban;

/**
 * @author jxy
 * @date 2021/7/26
 * @Description
 */
public class MyLockDemo2 {
    private MyLock lock=new MyLock();
    private int m=0;
    public void a(){
        lock.lock();
        System.out.println("a");
        b();
        lock.unlock();
    }
    public void b(){
        lock.lock();
        System.out.println("b");
        lock.unlock();
    }

    public static void main(String[] args) {
        MyLockDemo2 demo=new MyLockDemo2();
        new Thread(()->{
            demo.a();
        }).start();
    }
}
