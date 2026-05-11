// PayService.java - 支付服务
package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.factory.PayStrategyFactory;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

public interface PayService {


  Result executePay(String orderId, BigDecimal amount, String payType,
      Map<String, Object> payParams);
  /**
   * 获取支持的支付方式
   */
  String[] getSupportedPayTypes();
}