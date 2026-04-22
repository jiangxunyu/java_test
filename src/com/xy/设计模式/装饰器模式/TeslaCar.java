package com.xy.设计模式.装饰器模式;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 被包装类的又又一个实现类
 **/
public class TeslaCar implements Car{
    @Override
    public void run() {
        System.out.println("特斯拉开车了！");
    }
}
