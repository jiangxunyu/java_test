package com.xy.test4;

/**
 * @Author: jxy
 * @DATE: 2021/1/12
 * @Description:
 **/
import java.util.concurrent.*;

public class CallableTest {
    public static void main(String[] args) {
        MyThread3 myThread3 = new MyThread3();
        FutureTask futureTask = new FutureTask(myThread3);
        Thread thread = new Thread(futureTask);
        thread.start();

        try {
            Object sum = futureTask.get();
            System.out.println(sum);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        System.out.println("我是主线程");

        //线程池
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(10,10,10, TimeUnit.SECONDS,new LinkedBlockingDeque<>());
        ThreadPoolExecutor poolExecutor1 = new ThreadPoolExecutor(10,10,10, TimeUnit.SECONDS,new ArrayBlockingQueue<>(10));
        poolExecutor.submit(new MyThread3());// 适用于实现Callable接口的线程
        poolExecutor1.execute(new MyThread4());// 适用于实现Runnable接口的线程
        poolExecutor.shutdown();
        poolExecutor1.shutdown();

        // 匿名写法
        new Thread(new FutureTask(new Callable() {

            @Override
            public Object call() throws Exception {
                // 此线程执行需要执行的操作声明在call中
                int sum = 0;
                for (int i = 0; i <= 100; i++) {
                    sum += i;
                }
                System.out.println("我是匿名新线程");
                return sum;// int类型赋值给Object,自动装箱
            }
        }) ).start();
    }
}

class MyThread3 implements Callable {

    @Override
    public Object call() throws Exception {
        // 此线程执行需要执行的操作声明在call中
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            sum += i;
        }
        System.out.println("我是新线程");
        return sum;// int类型赋值给Object,自动装箱
    }
}

class MyThread4 implements Runnable {
    @Override
    public void run() {
        // 此线程执行需要执行的操作声明在run中
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            sum += i;
        }
        System.out.println("我是新线程");
    }
}
