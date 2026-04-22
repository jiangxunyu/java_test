package com.xy.设计模式.策略模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: 满减活动 -- 满300减80
 **/
public class FullReductionStrategyOne extends DiscountStrategy{
    @Override
    public String getDiscountPrice(Long userId, BigDecimal price) {
        if (price.doubleValue() < 300) {
            return "不减";
        }
        BigDecimal dealPrice= price.subtract(BigDecimal.valueOf(80));
        return "减100";
    }
}
