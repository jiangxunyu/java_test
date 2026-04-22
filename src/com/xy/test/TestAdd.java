package com.xy.test;

public class TestAdd {
    private String abc;
    private static long count = 0;
    private synchronized static void add(){
        int idx = 0;
        while (idx ++ < 100000){
            count+=1;
        }
    }

    synchronized long get() {
        return count;
    }

    public static long calc() throws InterruptedException {
        TestAdd testAdd = new TestAdd();
        Thread thread1 = new Thread(() -> {
            TestAdd.add();
        });
        Thread thread2 = new Thread(() -> {
            TestAdd.add();
        });
        Thread thread3 = new Thread(() -> {
            TestAdd.add();
        });
        thread1.start();
        thread2.start();
        thread3.start();
        thread1.join();
        thread2.join();
        thread3.join();
        return testAdd.get();
    }

    public void setAbc(){
        synchronized (this){
            abc="3";
        }
    }

    public static void main(String[] args) throws InterruptedException {
        long calc = TestAdd.calc();
        System.out.println(calc);
//        TestAdd testAdd = new TestAdd();
//        Thread thread = new Thread(() -> {
//            testAdd.setAbc();
//        });
//        Thread thread1 = new Thread(() -> {
//            System.out.println(testAdd.abc);
//        });
//        thread.start();
//        thread1.start();
    }
}
