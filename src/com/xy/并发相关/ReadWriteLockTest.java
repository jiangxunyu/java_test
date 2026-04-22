package com.xy.并发相关;

import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockTest {
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock rlock = lock.readLock();
    private final Lock wlock = lock.writeLock();
    private int[] counts = new int[10];

    private void inc(int index){
        wlock.lock();
        try {
            counts[index] += 1;
        }finally {
            wlock.unlock();
        }
    }

    private int[] get(){
        rlock.lock();
        try {
            return Arrays.copyOf(counts,counts.length);
        }finally {
            rlock.unlock();
        }
    }
}






























