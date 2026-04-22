package com.xy.设计模式.模板模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: 折扣
 **/
public class MerchandiseDiscountStrategy extends AbstractDiscountStrategy {
    @Override
    protected String getCalculationResult(Long userId, BigDecimal price) {
        return "美丽不打折";
    }

    @Override
    protected boolean canUpgrade() {
        return false;
    }
}
