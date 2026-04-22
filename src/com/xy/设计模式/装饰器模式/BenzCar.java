package com.xy.设计模式.装饰器模式;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 被包装类的一个实现类
 **/
public class BenzCar implements Car{
    @Override
    public void run() {
        System.out.println("奔驰开车了！");
    }
}
