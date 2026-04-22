package com.xy.设计模式.策略模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description:
 **/
public class Test {
    public static void main(String[] args) {
        Price price = new Price(new MerchandiseDiscountStrategy());
        String discount = price.discount(1L, new BigDecimal(300));
        System.out.println(discount);
    }
}
