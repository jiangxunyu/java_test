package com.xy.test;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @Author: jxy
 * @DATE: 2020/11/30
 * @Description:
 **/
public class ReentrantReadWriteLockTest {
    private static ReentrantReadWriteLock readAndWriteLock = new ReentrantReadWriteLock(true);
    private final static Lock readLock = readAndWriteLock.readLock();
    private final static Lock writeLock = readAndWriteLock.writeLock();
    private final static ArrayList list = new ArrayList<String>();

    public static void main(String[] args) {
        new Thread(()-> {
            try {
                write();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
        new Thread(()-> {
            try {
                read();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private static void read() throws InterruptedException {
        readLock.lock();
        for (Object string : list){
            System.out.println(Thread.currentThread().getName()+"读数据");
        }

        try {
            TimeUnit.SECONDS.sleep(3);
        } finally {
            readLock.unlock();
        }
    }

    private static void write() throws Exception{
        writeLock.lock();
        list.add("写数据");
        System.out.println(Thread.currentThread().getName()+"写数据");
        try {
            TimeUnit.SECONDS.sleep(3);
        } finally {
           writeLock.unlock();
        }
    }
}
