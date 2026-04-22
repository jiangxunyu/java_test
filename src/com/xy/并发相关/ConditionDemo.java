package com.xy.并发相关;

import java.math.BigDecimal;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionDemo {
    private ReentrantLock lock = new ReentrantLock();
    private Condition condition = lock.newCondition();
    private int count = 0;

    public void increment(){
        lock.lock();
        try {
            while (count == 1){
                condition.await();
            }
            count ++;
            System.out.println(Thread.currentThread().getName() + ": " + count);
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }

    public void decrement(){
        lock.lock();
        try {
            while (count == 0){
                condition.await();
            }
            count --;
            System.out.println(Thread.currentThread().getName() + ": " + count);
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ConditionDemo demo = new ConditionDemo();

        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                demo.increment();
            }
        },"Thread-A").start();

        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                demo.decrement();
            }
        },"Thread-B").start();

        BigDecimal a = new BigDecimal(0.01);
        BigDecimal c = new BigDecimal("0.01");
        BigDecimal b = BigDecimal.valueOf(0.01);
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}









































































