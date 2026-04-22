package com.luban;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author jxy
 * @date 2021/7/28
 * @Description
 */
public class SingleThreadPoolDemo {
    public static void main(String[] args) {
        //创建固定大小的线程池
        ExecutorService pool = Executors.newSingleThreadExecutor();
        //创建10个任务
        for (int i = 0; i < 10; i++) {
            //创建任务交给线程池执行
            FixedThreadPoolDemo.TaskDemo taskDemo = new FixedThreadPoolDemo.TaskDemo();
            pool.execute(taskDemo);
        }
        //关闭线程
        pool.shutdown();
    }

    static class TaskDemo implements Runnable{

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName()+"在执行");
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
