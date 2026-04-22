package com.luban;

/**
 * @author jxy
 * @date 2021/6/30
 * @Description
 */
public class ShutDowsnDemmo extends Thread {

    private volatile boolean started=false;

    @Override
    public void run() {
        while(started){
            System.out.println("运行--");
        }
    }
    public void shutdown(){
        started=false;
    }

    public static void main(String[] args) {
        ShutDowsnDemmo t1 = new ShutDowsnDemmo();
        ShutDowsnDemmo t2 = new ShutDowsnDemmo();
        ShutDowsnDemmo t3 = new ShutDowsnDemmo();
        t1.start();
        t1.shutdown();
        t2.start();
        t3.start();
    }

}
