package com.luban;

/**
 * @author jxy
 * @date 2021/6/30
 * @Description
 */
public class Master {
    private int blood = 50000;

    //每次被击打后血量减5
    public synchronized int decreaseBlood() {
        blood = blood - 5;
        return blood;
    }

    //通过血量判断主宰是否还存活
    public boolean isAlive() {
        return blood > 0;
    }

    public static void main(String[] args) {

        //哪吒和兰陵王两个线程，让他们同时攻击主宰
        Master master = new Master();
        Thread neZhaThread = new Thread(){
            public void run(){
                while (master.isAlive()){
                    int remainBlood = master.decreaseBlood();
                    if (remainBlood == 0){
                        System.out.println("defined!");
                    }
                }
            }
        };

        Thread lanLingWangThread = new Thread(){
            public void run(){
                while (master.isAlive()){
                    int remainBlood = master.decreaseBlood();
                    if (remainBlood == 0){
                        System.out.println("defined!");
                    }
                }
            }
        };
        neZhaThread.start();
        lanLingWangThread.start();
    }
}
