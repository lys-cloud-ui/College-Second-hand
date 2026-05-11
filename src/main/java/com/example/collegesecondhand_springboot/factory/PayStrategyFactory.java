// PayStrategyFactory.java - 支付策略工厂
package com.example.collegesecondhand_springboot.factory;

import com.example.collegesecondhand_springboot.strategy.Impl.AlipayStrategy;
import com.example.collegesecondhand_springboot.strategy.Impl.WechatPayStrategy;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import com.example.collegesecondhand_springboot.strategy.proxy.PayStrategyLoggingProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PayStrategyFactory {
/*
  private final Map<String, PayStrategy> strategyMap = new ConcurrentHashMap<>();

  @Autowired
  public PayStrategyFactory(Map<String, PayStrategy> strategyMap) {
    strategyMap.forEach((key, strategy) -> {
      this.strategyMap.put(strategy.getPayType().toUpperCase(), strategy);
    });
  }

  public PayStrategy getStrategy(String payType) {
    PayStrategy strategy = strategyMap.get(payType.toUpperCase());
    if (strategy == null) {
      throw new IllegalArgumentException("不支持的支付方式：" + payType);
    }
    return strategy;
  }

  public boolean supports(String payType) {
    return strategyMap.containsKey(payType.toUpperCase());
  }*/


  private final Map<String, PayStrategy> strategyMap = new ConcurrentHashMap<>();
  private final ApplicationContext applicationContext;

  @Autowired
  public PayStrategyFactory(ApplicationContext applicationContext) {
    this.applicationContext = applicationContext;
    initializeStrategies();
  }

  private void initializeStrategies() {
    // 手动获取具体的支付策略实现（排除代理类）
    Map<String, PayStrategy> rawStrategies = applicationContext.getBeansOfType(PayStrategy.class);

    for (Map.Entry<String, PayStrategy> entry : rawStrategies.entrySet()) {
      PayStrategy strategy = entry.getValue();
      String beanName = entry.getKey();

      // 排除代理类，只处理具体的支付策略
      if (!(strategy instanceof PayStrategyLoggingProxy)) {
        // 为每个具体策略创建代理
        PayStrategyLoggingProxy proxy = new PayStrategyLoggingProxy(strategy);
        strategyMap.put(strategy.getPayType().toUpperCase(), proxy);
      }
    }

    // 如果没有找到任何策略，使用默认配置
    if (strategyMap.isEmpty()) {
      initializeDefaultStrategies();
    }
  }

  private void initializeDefaultStrategies() {
    // 手动创建具体的支付策略（避免依赖注入问题）
    PayStrategy alipay = new AlipayStrategy();
    PayStrategy wechat = new WechatPayStrategy();


    // 创建代理
    strategyMap.put("ALIPAY", new PayStrategyLoggingProxy(alipay));
    strategyMap.put("WECHAT", new PayStrategyLoggingProxy(wechat));
  }

  public PayStrategy getStrategy(String payType) {
    PayStrategy strategy = strategyMap.get(payType.toUpperCase());
    if (strategy == null) {
      throw new IllegalArgumentException("不支持的支付方式：" + payType);
    }
    return strategy;
  }

  public boolean supports(String payType) {
    return strategyMap.containsKey(payType.toUpperCase());
  }
}