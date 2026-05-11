package com.example.collegesecondhand_springboot.config;

import com.example.collegesecondhand_springboot.strategy.Impl.WechatPayStrategy;
import com.example.collegesecondhand_springboot.strategy.proxy.PayStrategyLoggingProxy;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProxyConfig {

    @Bean
    @Primary  // 优先使用代理版本
    public PayStrategy payStrategy(WechatPayStrategy wechatPayStrategy) {
        return new PayStrategyLoggingProxy(wechatPayStrategy);
    }
}