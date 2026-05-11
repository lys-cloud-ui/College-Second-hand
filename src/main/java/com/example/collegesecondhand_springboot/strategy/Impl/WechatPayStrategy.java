// WechatPayStrategy.java - 微信支付策略
package com.example.collegesecondhand_springboot.strategy.Impl;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class WechatPayStrategy implements PayStrategy {

  @Override
  public Result pay(String orderId, BigDecimal amount, Map<String, Object> payParams) {
    try {
      // 模拟微信支付逻辑
      String openid = (String) payParams.get("openid");

      // 这里应该是实际的微信支付API调用
//      System.out.println("微信支付：订单" + orderId + "，金额：" + amount + "，OpenID：" + openid);

      // 模拟支付成功
      return Result.success("微信支付");
    } catch (Exception e) {
      return Result.error("微信支付失败：" ,e.getMessage());
    }
  }

  @Override
  public String getPayType() {
    return "WECHAT";
  }
}