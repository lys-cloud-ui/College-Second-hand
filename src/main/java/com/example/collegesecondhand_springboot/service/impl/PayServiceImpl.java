package com.example.collegesecondhand_springboot.service.impl;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.factory.PayStrategyFactory;
import com.example.collegesecondhand_springboot.service.PayService;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 李永盛
 * @version v1.0
 * @className PayServiceImpl
 * @description
 * @date 2025/11/12 16:58
 **/
@Service
public class PayServiceImpl implements PayService {

  @Autowired
  private PayStrategyFactory payStrategyFactory;
  @Autowired
  private Result result;

  /**
   * 执行支付
   */
  public Result executePay(String orderId, BigDecimal amount, String payType, Map<String, Object> payParams) {
    try {
      if (!payStrategyFactory.supports(payType)) {
        return result.error("不支持的支付方式：" + payType);
      }

      PayStrategy strategy = payStrategyFactory.getStrategy(payType);
      return strategy.pay(orderId, amount, payParams);
    } catch (Exception e) {
      return result.error("支付处理失败：" + e.getMessage());
    }
  }

  /**
   * 获取支持的支付方式
   */
  public String[] getSupportedPayTypes() {
    return new String[]{"WECHAT", "ALIPAY", "BALANCE"};
  }
}
