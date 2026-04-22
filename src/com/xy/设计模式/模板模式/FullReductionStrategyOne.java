package com.xy.设计模式.模板模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: 满减活动 -- 满300减80
 **/
public class FullReductionStrategyOne extends AbstractDiscountStrategy {
    @Override
    protected String getCalculationResult(Long userId, BigDecimal price){
        //执行折扣逻辑
        return "满减活动";
    }

    @Override
    protected  boolean canUpgrade(){
        return false;
    }
}
