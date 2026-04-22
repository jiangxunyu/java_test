package com.xy.设计模式.装饰器模式;

import java.io.*;

/**
 * @Author: jxy
 * @DATE: 2021/1/14
 * @Description: 客户端
 **/
public class Client {
    public static void main(String[] args) throws FileNotFoundException {
        Car benzCar = new BenzCar();
        Car bmwCar = new BmwCar();
        Car teslaCar = new TeslaCar();
        //创建自动驾驶的奔驰汽车
        AutoCarDecorator autoBenzCar = new AutoCarDecorator(benzCar);
        //创建飞行的、自动驾驶的宝马汽车
        FlyCarDecorator flyAutoBmwCar = new FlyCarDecorator(new AutoCarDecorator(bmwCar));
//        AutoCarDecorator autoCarDecorator = new AutoCarDecorator(new FlyCarDecorator(teslaCar));
        benzCar.run();
        bmwCar.run();
        teslaCar.run();
        autoBenzCar.run();
        flyAutoBmwCar.run();
//        FilterInputStream filterInputStream = new BufferedInputStream(new FileInputStream(new File("")));
    }
}
