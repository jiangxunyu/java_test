package com.xy.并发相关;

import java.util.concurrent.*;

public class BlockingQueueTest {
    private static Integer getPriceByS1() {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return 1;
    }
    private static Integer getPriceByS2() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return 2;
    }
    private static Integer getPriceByS3() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return 3;
    }

    private static void save(Integer i) {
        System.out.println("save " + i);
    }

    public static void main(String[] args) throws Exception {
        // 创建线程池
        ExecutorService executor =
                Executors.newFixedThreadPool(3);
        // 异步向电商S1询价
        Future<Integer> f1 =
                executor.submit(
                        BlockingQueueTest::getPriceByS1);
        // 异步向电商S2询价
        Future<Integer> f2 =
                executor.submit(
                        BlockingQueueTest::getPriceByS2);
        // 异步向电商S3询价
        Future<Integer> f3 =
                executor.submit(
                        BlockingQueueTest::getPriceByS3);

        // 创建阻塞队列
        BlockingQueue<Integer> bq =
                new LinkedBlockingQueue<>();
        //电商S1报价异步进入阻塞队列
        executor.execute(() ->
        {
            try {
                bq.put(f1.get());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        //电商S2报价异步进入阻塞队列
        executor.execute(() ->
        {
            try {
                bq.put(f2.get());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        //电商S3报价异步进入阻塞队列
        executor.execute(() ->
        {
            try {
                bq.put(f3.get());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        //异步保存所有报价
        for (int i = 0; i < 3; i++) {
            Integer r1 = bq.take();
            executor.execute(() -> save(r1));
        }
    }
}