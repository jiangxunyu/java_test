package com.xy.test;


import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TryLockDeadlock implements Runnable{

    int flag = 1;

    static Lock lock1 = new ReentrantLock();
    static Lock lock2 = new ReentrantLock();

    public static void main(String[] args) {
        TryLockDeadlock r1 = new TryLockDeadlock();
        TryLockDeadlock r2 = new TryLockDeadlock();

        r1.flag = 1;
        r2.flag = 0;
        new Thread(r1).start();
        new Thread(r2).start();
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            if (flag == 1) {
                try {
                    if (lock1.tryLock(800, TimeUnit.MICROSECONDS)) {
                        System.out.println("张程1获取到了锁1");

                        Thread.sleep(new Random().nextInt(1000));

                        if (lock2.tryLock(800, TimeUnit.MICROSECONDS)) {
                            System.out.println("线程1获取到了锁2");
                            System.out.println("线程1成功获取了两把锁");

                            lock2.unlock();
                            lock1.unlock();
                            break;
                        }else {
                            System.out.println(" 线程1尝试获取锁2 失败, 已经重试  ");
                            //释放锁1
                            lock1.unlock();
                            //随机的休眠
                            Thread.sleep(new Random().nextInt(1000));
                        }
                    }else {
                        System.out.println(" 线程1 获取锁1失败, 已重试  ");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            if (flag == 0) {
                try {
                    //给锁1 800毫秒与获取锁, 如果拿到锁, 返回true, 反之返回false
                    if (lock2.tryLock(3000, TimeUnit.MICROSECONDS)) {
                        System.out.println("线程2获取到了锁2  ");
                        //随机的休眠
                        Thread.sleep(new Random().nextInt(1000));

                        if (lock1.tryLock(3000, TimeUnit.MICROSECONDS)) {
                            System.out.println("线程2获取到了锁1  ");
                            System.out.println(" 线程2 成功获取了两把锁   ");
                            //释放两把锁, 退出循环
                            lock1.unlock();
                            lock2.unlock();
                            break;
                        } else {
                            System.out.println(" 线程2尝试获取锁1 失败, 已经重试  ");
                            //释放锁2
                            lock2.unlock();
                            //随机的休眠
                            Thread.sleep(new Random().nextInt(1000));
                        }
                    } else {
                        System.out.println(" 线程2 获取锁2失败, 已重试  ");
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
