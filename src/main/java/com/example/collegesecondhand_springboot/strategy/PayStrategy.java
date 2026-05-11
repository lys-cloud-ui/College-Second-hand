package com.example.collegesecondhand_springboot.strategy;

import com.example.collegesecondhand_springboot.common.Result;
import java.math.BigDecimal;
import java.util.Map;

/**
 * @author 李永盛
 * @version v1.0
 * @className PayStrategy
 * @description
 * @date 2025/11/12 16:49
 **/
public interface PayStrategy {
  /**
   * 支付方法
   * @param orderId 订单ID
   * @param amount 支付金额
   * @param payParams 支付参数（如微信openid、支付宝账号等）
   * @return 支付结果
   */
  Result pay(String orderId, BigDecimal amount, Map<String, Object> payParams);

  /**
   * 获取支付方式类型
   */
  String getPayType();

}
