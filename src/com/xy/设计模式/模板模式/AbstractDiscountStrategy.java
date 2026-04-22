package com.xy.设计模式.模板模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description:
 **/
public abstract class AbstractDiscountStrategy implements DiscountStrategy{
    @Override
    public String getDiscountPrice(Long userId , BigDecimal price) {

        //1.构造span
//        Span span = buildSpan();
        //2.具体通道推送逻辑由子类实现
        String  calculationResult =getCalculationResult(userId,price);

        //3.是否允许升级会员等级，如果允许执行升级逻辑
//        if(!calculationResult.isSuccess() && canUpgrade()){
//            upgradeLevel(userId,calculationResult);
//        }
        if (canUpgrade()){
            //
        }

        //4.trace结束
//        span.finish();
        return calculationResult;
    }

    //具体推送逻辑由子类实现
    protected abstract String getCalculationResult(Long userId,BigDecimal price) ;

    //是否允许升级会员等级由子类实现
    protected abstract boolean canUpgrade();

}
