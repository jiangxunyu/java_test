package com.xy.设计模式.策略模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: 部分商品5折
 **/
public class MerchandiseDiscountStrategy extends DiscountStrategy{
    @Override
    public String getDiscountPrice(Long userId, BigDecimal price) {
        BigDecimal dealPrice=  price.multiply(BigDecimal.valueOf(0.5));
        return "打五折";
    }
}
