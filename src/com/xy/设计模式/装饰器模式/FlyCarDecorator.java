package com.xy.设计模式.装饰器模式;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 装饰器（包装类）的另一个子类
 **/
public class FlyCarDecorator extends CarDecorator{

    public FlyCarDecorator(Car decoratedCar) {
        super(decoratedCar);
    }

    @Override
    public void run() {
        decoratedCar.run();
        fly();
    }

    private void fly() {
        System.out.println("开启飞行汽车模式");
    }
}
