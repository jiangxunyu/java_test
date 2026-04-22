package com.luban;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

/**
 * @author jxy
 * @date 2021/7/27
 * @Description
 */
public class CollectionDemo {

    public static void main(String[] args) throws InterruptedException {
        //双端队列，这玩意的移除方法比一普通的list集合也快太多了
        ConcurrentLinkedDeque<String> list = new ConcurrentLinkedDeque<>();
//        ArrayList<String> list = new ArrayList<>();
        //添加数据
        Thread[] add = new Thread[100];
        for (int i = 0; i < 100; i++) {
            add[i] = new Thread(()->{
                for (int j = 0; j < 10000; j++) {
                    list.add(Thread.currentThread().getName()+":Element "+j);
                }
            });
            add[i].start();
            add[i].join();
        }

        System.out.println("after add size:"+list.size());

        //移除数据
        Thread[] poll = new Thread[100];
        for (int i = 0; i < 100; i++) {
            poll[i] = new Thread(()->{
                for (int j = 0; j < 10000; j++) {
                    list.pollLast();
                    list.pollFirst();
//                    list.remove(0);
                }
            });
            poll[i].start();
            poll[i].join();
        }

        System.out.println("after poll size:"+list.size());
    }
}
