// AlipayStrategy.java - 支付宝支付策略
package com.example.collegesecondhand_springboot.strategy.Impl;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class AlipayStrategy implements PayStrategy {

  @Override
  public Result pay(String orderId, BigDecimal amount, Map<String, Object> payParams) {
    try {
      // 模拟支付宝支付逻辑
      String alipayAccount = (String) payParams.get("alipayAccount");

      // 这里应该是实际的支付宝支付API调用
      System.out.println("支付宝支付：订单" + orderId + "，金额：" + amount + "，账号：" + alipayAccount);

      // 模拟支付成功
      return Result.success("支付宝支付");
    } catch (Exception e) {
      return Result.error("支付宝支付失败：" , e.getMessage());
    }
  }

  @Override
  public String getPayType() {
    return "ALIPAY";
  }
}