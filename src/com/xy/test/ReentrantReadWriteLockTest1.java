package com.xy.test;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @Author: jxy
 * @DATE: 2020/12/1
 * @Description:
 **/
public class ReentrantReadWriteLockTest1 {
    private static ReentrantReadWriteLock readAndWriteLock = new ReentrantReadWriteLock(true);
    private final static Lock readLock = readAndWriteLock.readLock();
    private final static Lock writeLock = readAndWriteLock.writeLock();
    private final static Map<String,String> map = new HashMap<>();

    public static void main(String[] args) {
        ReentrantReadWriteLockTest1 test1 = new ReentrantReadWriteLockTest1();
        for (int i = 0; i < 4; i++) {
            new Thread(()->{
                System.out.println(Thread.currentThread().getName()+"启动");
                test1.writeAndRead();
            }).start();
        }
    }
    public void writeAndRead(){
        //读数据
        readLock.lock();
        String readResult = map.get("a");
        if (readResult == null){
            System.out.println("空数据，需要先写");
            readLock.unlock();
            writeLock.lock();
            map.put("a","a的数据");
            writeLock.unlock();
            System.out.println("写锁释放");
            //继续：读锁
            readLock.lock();
        }
        System.out.println("读取的数据是："+readResult);
        readLock.unlock();
    }
}
