package com.xy.内存一致性;

public class TestVolatile {
    private static boolean stop = false;

    public static void main(String[] args) {
        new Thread("Thread A"){
            @Override
            public void run(){
                while (!stop){

                }
                System.out.println(Thread.currentThread() + " stopped");
            }
        }.start();

        try {
            Thread.sleep(1000);
            System.out.println(Thread.currentThread() + " after 1 seconds");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        stop = true;
    }
}
