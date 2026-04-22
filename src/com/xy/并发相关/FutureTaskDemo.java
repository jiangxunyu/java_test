package com.xy.并发相关;

import javafx.concurrent.Task;

import java.util.concurrent.*;

public class FutureTaskDemo {
    public static void main(String[] args) {
        /**
         * 第一种方式:Future + ExecutorService
         * Task task = new Task();
         * ExecutorService service = Executors.newCachedThreadPool();
         * Future<Integer> future = service.submit(task1);
         * service.shutdown();
         */
        Task task = new Task();
        ExecutorService service = Executors.newCachedThreadPool();
        Future<Integer> future = service.submit(task);
        try {
            Integer i = future.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        /**
         * 第二种方式: FutureTask + ExecutorService
         * ExecutorService executor = Executors.newCachedThreadPool();
         * Task task = new Task();
         * FutureTask<Integer> futureTask = new FutureTask<Integer>(task);
         * executor.submit(futureTask);
         * executor.shutdown();
         */
        Task task1 = new Task();
        ExecutorService service1 = Executors.newCachedThreadPool();
        FutureTask<Integer> futureTask1 = new FutureTask<>(task1);
        Future<?> submit = service1.submit(futureTask1);

        /**
         * 第三种方式:FutureTask + Thread
         */
        FutureTask<Integer> futureTask = new FutureTask<>(new Task());
        //新建Thread对象并启动
        Thread thread = new Thread(futureTask);
        thread.setName("Task thread");
        thread.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Thread [" + Thread.currentThread().getName() + "] is running");
        //判断任务是否结束
        if (!futureTask.isDone()){
            System.out.println("Task is not done");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        int result = 0;
        try {
            // 5. 调用get()方法获取任务结果,如果任务没有执行完成则阻塞等待
            result = futureTask.get();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("result is " + result);
    }
    static class Task  implements Callable<Integer> {

        @Override
        public Integer call() throws Exception {
            System.out.println("Thread [" + Thread.currentThread().getName() + "] is running");
            int result = 0;
            for(int i = 0; i < 100;++i) {
                result += i;
            }

            Thread.sleep(3000);
            return result;
        }
    }
}






























