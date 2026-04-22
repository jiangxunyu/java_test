package com.xy.test;

/**
 * @Author: jxy
 * @DATE: 2021/1/5
 * @Description:
 **/
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.sun.deploy.util.StringUtils;
import com.sun.management.OperatingSystemMXBean;

public class test {

    private static OperatingSystemMXBean osmxb = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

    public static void main(String[] args) throws InterruptedException {

//        while(true) {
//
//            //获取CPU
//            double cpuLoad = osmxb.getSystemCpuLoad();
//            int percentCpuLoad = (int) (cpuLoad * 100);
//            //获取内存
//            double totalvirtualMemory = osmxb.getTotalPhysicalMemorySize();
//            double freePhysicalMemorySize = osmxb.getFreePhysicalMemorySize();
//            double value = freePhysicalMemorySize/totalvirtualMemory;
//            int percentMemoryLoad = (int) ((1-value)*100);
//
//            System.out.println("CPU = "+percentCpuLoad+" Mem = "+percentMemoryLoad);
//            Thread.sleep(1000);
//
//        }

        List<String> list = new ArrayList<>();

        // 创建十个线程，每个线程向List中添加一千个元素
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            Thread thread = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    list.add(j+"");
                }
            });
            threads.add(thread);
        }

        // 启动所有线程
        for (Thread thread : threads) {
            thread.start();
        }

        // 等待所有线程执行完毕
        for (Thread thread : threads) {
            thread.join();
        }

        // 打印List的大小
        System.out.println("List size: " + list.size());
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == null){
                System.out.println(i+" is null");
            }
        }
//        System.out.println(list);
    }

    public void test(){
        Optional.of(new Outer()).map(Outer::getNested).map(Nested::getInner).map(Inner::getFoo).ifPresent(System.out::println);
    }

    class Outer {
        Nested nested;
        Nested getNested() {
            return nested;
        }
    }
    class Nested {
        Inner inner;
        Inner getInner() {
            return inner;
        }
    }
    class Inner {
        String foo;
        String getFoo() {
            return foo;
        }
    }
}
