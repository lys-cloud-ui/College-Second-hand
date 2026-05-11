package com.example.collegesecondhand_springboot.controller;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 支付控制器
 * 演示如何使用代理后的支付策略
 */
@RestController
@RequestMapping("/api/payment")
public class PayController {

    private final PayStrategy payStrategy;

    /**
     * 构造函数注入代理后的支付策略
     * 由于使用了@Primary，这里会自动注入代理版本
     */
    @Autowired
    public PayController(PayStrategy payStrategy) {
        this.payStrategy = payStrategy;
    }



    /**
     * 微信支付接口
     */
    @PostMapping("/wechat")
    public Result wechatPay(@RequestBody WechatPayRequest request) {
        // 构建支付参数
        Map<String, Object> payParams = new HashMap<>();
        payParams.put("openid", request.getOpenid());
        payParams.put("appId", request.getAppId());
        payParams.put("description", request.getDescription());

        // 调用支付策略（自动记录日志）
        return payStrategy.pay(request.getOrderId(), request.getAmount(), payParams);
    }

    /**
     * 查询支付类型
     */
//    @GetMapping("/type")
//    public Result getPayType() {
//        return Result.success("当前支付类型: " + payStrategy.getPayType());
//    }

    /**
     * 微信支付请求参数类
     */
    public static class WechatPayRequest {
        private String payType;
        private String orderId;
        private BigDecimal amount;
        private String openid;
        private String appId;
        private String description;

        // getter和setter方法
        public String getPayType() { return payType; }
        public void setPayType(String payType) { this.payType = payType; }
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }

        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }

        public String getOpenid() { return openid; }
        public void setOpenid(String openid) { this.openid = openid; }

        public String getAppId() { return appId; }
        public void setAppId(String appId) { this.appId = appId; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }
}