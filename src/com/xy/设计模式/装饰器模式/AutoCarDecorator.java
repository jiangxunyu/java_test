package com.xy.设计模式.装饰器模式;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 装饰器的子类，也即包装类的子类，可以扩展被包装类的功能
 **/
public class AutoCarDecorator extends CarDecorator{

    public AutoCarDecorator(Car decoratedCar) {
        super(decoratedCar);
    }

    @Override
    public void run(){
        decoratedCar.run();
        autoRun();
    }

    private void autoRun() {
        System.out.println("开启自动驾驶");
    }
}
