package com.luban;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author jxy
 * @date 2021/6/30
 * @Description
 */
public class TicketDemo extends Thread {

    private static int index = 1;
    private static final Integer MAX = 5000;
    public void run(){
        synchronized (this) {
            while (index <= MAX) {
                System.out.println(Thread.currentThread().getName() + "叫到的号码是：" + (index++));
            }
        }
    }

    public static void main(String[] args) {
        TicketDemo t1 = new TicketDemo();
//        TicketDemo t2 = new TicketDemo();
//        TicketDemo t3 = new TicketDemo();
//        TicketDemo t4 = new TicketDemo();
//        t1.start();
//        t2.start();
//        t3.start();
//        t4.start();
        new Thread(){
            @Override
            public void run() {
                t1.run();
            }
        }.start();

        new Thread(){
            @Override
            public void run() {
                t1.run();
            }
        }.start();

        new Thread(){
            @Override
            public void run() {
                t1.run();
            }
        }.start();
    }
}
