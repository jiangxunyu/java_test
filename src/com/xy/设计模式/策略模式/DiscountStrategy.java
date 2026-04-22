package com.xy.设计模式.策略模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: 抽象折扣策略接口
 **/
public abstract class DiscountStrategy {
    /**
     * 计算折扣后的价格
     * @param price      原价
     * @return           折扣后的价格
     */
    public abstract String getDiscountPrice(Long userId , BigDecimal price);

}
