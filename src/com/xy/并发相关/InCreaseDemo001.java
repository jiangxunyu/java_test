package com.luban;

/**
 * @author jxy
 * @date 2021/7/22
 * @Description
 */
public class InCreaseDemo001 {
    static volatile int m = 0;
    public static void increase(){
        //m++等同于m = m + 1这里并不具有原子性
        m++;
    }

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            new Thread(()->{
                for (int j = 0; j < 5; j++) {
                    increase();
                }
            }).start();
        }
//        Thread.sleep(1000);
        /**
         * 这里很有意思，m是用volatile修饰了的，满足内存可见性，这里创建了10个线程，每个线程都调用了5次increase方法
         * 但是输出的结果总是小于50的，这是因为主线程也是一个线程，主线程用来输出m的值，这里主线程并没有等所有线程执行完方法再输出
         * 这就很好理解为什么会出现这种结果了
         * 如果我们在输出之前睡眠一定的时间，m的值已经加完了，输出的自然是50
         */
        System.out.println(m);
    }
}
