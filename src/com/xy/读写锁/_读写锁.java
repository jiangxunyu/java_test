package com.xy.读写锁;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @Author: jxy
 * @DATE: 2021/1/28
 * @Description:  读、写是互斥的，即允许多读，但是不允许读写和写读同时发生。
 **/
class MyCache{
    private volatile Map<String,Object> map = new HashMap<>();
    private ReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    //写操作
    public void put(String key,Object value){
        //写锁
        readWriteLock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+"写入中…………");
            //模拟写入时间300毫秒
            TimeUnit.MICROSECONDS.sleep(300);
            map.put(key,value);
            System.out.println(Thread.currentThread().getName()+"写入成功！！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }finally {
            //打开写锁
            readWriteLock.writeLock().unlock();
        }
    }

    public void get(String key){
        //读锁
        //加了读锁就是共享锁，所有人都可以读，但是写会阻塞，因为在读时可能正在写，此时会报并发修改异常的
        //读锁是共享锁，写锁是排它锁
        readWriteLock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+"读取中…………");
            //模拟读取时间300毫秒
            TimeUnit.MICROSECONDS.sleep(300);
            map.get(key);
            System.out.println(Thread.currentThread().getName()+"读取成功！！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }finally {
            //打开读锁
            readWriteLock.readLock().unlock();
        }
    }

}
public class _读写锁 {
    public static void main(String[] args) {
        MyCache myCache = new MyCache();
        //写入5个线程
        for (int i = 1; i <= 5; i++) {
            int finalI = i;
            new Thread(()->{
                myCache.put(finalI+"",finalI+"");
            },String.valueOf(i)).start();
        }

        //读取5个线程
        for (int i = 1; i <= 5; i++) {
            int finalI = i;
            new Thread(()->{
                myCache.get(finalI+"");
            },String.valueOf(i)).start();
        }

        new ConcurrentHashMap<>();
    }
}
