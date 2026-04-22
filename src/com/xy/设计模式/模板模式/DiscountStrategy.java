package com.xy.设计模式.模板模式;

import java.math.BigDecimal;

/**
 * @Author: jxy
 * @DATE: 2021/1/27
 * @Description: 模板模式接口 流程相同,流程内容不同
 **/
public interface DiscountStrategy {

    String getDiscountPrice(Long userId , BigDecimal price);

}
