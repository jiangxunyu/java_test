package com.xy.内存一致性;

/**
 * @Author: jxy
 * @DATE: 2021/1/12
 * @Description:
 **/
public class synchronizedTest {
    private static boolean flag = true;

    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(() -> {
            while (flag){
                synchronized (synchronizedTest.class){

                }
            };
            System.out.println("threadA over");
        });
        threadA.start();
        //休眠100毫秒，让线程A先执行
        Thread.sleep(100);
        //主线程设置共享变量flag等于false
        flag = false;
    }
}
