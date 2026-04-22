package com.xy.设计模式.策略模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description:
 **/
public class Price {
    private DiscountStrategy discountStrategy;

    /**
     * 定义一个无参构造，用于实例对象
     */
    protected Price(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    /**
     * 获取折扣后的价格
     *
     * @param price 原始价格
     * @return
     */
    public String discount(Long userId, BigDecimal price) {
        return discountStrategy.getDiscountPrice(userId ,price);
    }

}
