package com.luban;

import java.util.concurrent.TimeUnit;

/**
 * @author jxy
 * @date 2021/6/30
 * @Description
 */
public class JconsoleTest extends Thread{

    public void run(){
        try {
            Thread.sleep(10000);
            System.out.println("-----");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
           new JconsoleTest().start();
        }
    }
}
