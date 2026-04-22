package com.xy.设计模式.装饰器模式;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 装饰器类，即包装类，用来包装被包装类
 **/
public class CarDecorator implements Car{
    //这个角色包含了被装饰的成员对象,用接口对象，体现多态性
    protected Car decoratedCar;

    public CarDecorator(Car decoratedCar){
        this.decoratedCar = decoratedCar;
    }

    @Override
    public void run() {
        decoratedCar.run();
    }
}
