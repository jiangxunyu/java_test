package com.xy.fork_join框架;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.RecursiveTask;

/**
 * @Author: jxy
 * @DATE: 2021/1/13
 * @Description:
 **/
public class RecursiveTaskTest extends RecursiveTask<Integer>{
    private static final int MAX = 50;
    private int[] arr;
    private int start;
    private int end;

    public RecursiveTaskTest(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if ((end - start) < MAX) {
            int sum = 0;
            for (int i = start; i <= end; i++) {
                sum += arr[i];
            }
            return sum;
        } else {
            int mid = (end + start) / 2;
            RecursiveTaskTest left = new RecursiveTaskTest(arr, start, mid);
            RecursiveTaskTest right = new RecursiveTaskTest(arr, mid + 1, end);
            //等同于下面的两个方法
            invokeAll(left, right);
            //left.fork();
            //right.fork();
            return left.join() + right.join();
        }
    }

    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        int[] randomArr = getRandomArr(1000);
        RecursiveTaskTest task = new RecursiveTaskTest(randomArr, 0, randomArr.length - 1);
        System.out.println("总数1=" + pool.invoke(task));

        System.out.println("总数2=" + Arrays.stream(randomArr).parallel().sum());
    }

    public static int[] getRandomArr(int num) {
        int[] arr = new int[num];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = new Random().nextInt(1000);
        }
        return arr;
    }
}
