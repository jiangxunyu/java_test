package com.xy.test.生产者消费者;

import java.util.Date;
import java.util.Vector;

public class Producer extends Thread {
    public static final int MAX_BOX_SIZE = 5;
    Vector<String> messageBox = new Vector<>();

    @Override
    public void run() {
        try {
            while (true) {
                putMessage();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void putMessage() throws InterruptedException {
       while (messageBox.size() == MAX_BOX_SIZE){
           this.wait();
       }
       messageBox.add(new Date().toString());
       System.out.println("放入一条消息"+new Date().toString());
       this.notify();
    }

    public synchronized void getMessage() throws InterruptedException {
        while (messageBox.size() == 0){
            this.wait();
        }
        String message = messageBox.firstElement();
        messageBox.removeElement(message);
        System.out.println("取出一条消息"+message);
        this.notify();
    }
}

