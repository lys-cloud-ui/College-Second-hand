package com.example.collegesecondhand_springboot.strategy.proxy;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 支付策略的日志记录代理
 * 在不修改原有支付逻辑的情况下添加日志记录功能
 * 使用静态代理模式实现
 */
@Component
public class PayStrategyLoggingProxy implements PayStrategy {

    private static final Logger logger = LoggerFactory.getLogger(PayStrategyLoggingProxy.class);

    // 被代理的目标支付策略
    private final PayStrategy targetPayStrategy;

    /**
     * 构造函数注入目标支付策略
     * @param targetPayStrategy 需要被代理的支付策略
     */
    public PayStrategyLoggingProxy(PayStrategy targetPayStrategy) {
        this.targetPayStrategy = targetPayStrategy;
        logger.info("支付策略代理创建成功 - 支付类型: {}", targetPayStrategy.getPayType());
    }

    @Override
    public Result pay(String orderId, BigDecimal amount, Map<String, Object> payParams) {
        // 支付前日志记录
        logPaymentStart(orderId, amount, payParams);

        long startTime = System.currentTimeMillis();
        Result result = null;
        boolean success = false;

        try {
            // 调用原始支付逻辑（核心业务逻辑不变）
            result = targetPayStrategy.pay(orderId, amount, payParams);
            success = result != null && result.isSuccess();

            return result;

        } catch (Exception e) {
            // 异常处理
            logPaymentException(orderId, e, System.currentTimeMillis() - startTime);
            throw e; // 重新抛出异常，保持原有行为

        } finally {
            // 支付后日志记录（无论成功失败都会执行）
            logPaymentEnd(orderId, result, success, System.currentTimeMillis() - startTime);
        }
    }

    @Override
    public String getPayType() {
        return targetPayStrategy.getPayType();
    }

    /**
     * 记录支付开始日志
     */
    private void logPaymentStart(String orderId, BigDecimal amount, Map<String, Object> payParams) {
        if (logger.isInfoEnabled()) {
            logger.info("支付参数: {}", maskSensitiveInfo(payParams));
        }

        if (logger.isDebugEnabled()) {
            logger.debug("支付详细参数: {}", payParams);
        }
    }

    /**
     * 记录支付结束日志
     */
    private void logPaymentEnd(String orderId, Result result, boolean success, long duration) {
        if (logger.isInfoEnabled()) {
            if (success) {
                if (result != null) {
                    logger.info("返回信息: {}", result.getMsg());
                }
            } else {
                logger.warn("支付失败 - 订单ID: {}", orderId);
                if (result != null) {
                    logger.warn("错误信息: {}", result.getMsg());
                }
            }
        }
    }

    /**
     * 记录支付异常日志
     */
    private void logPaymentException(String orderId, Exception e, long duration) {
        logger.error("支付异常 - 订单ID: {}", orderId);
        logger.error("异常类型: {}", e.getClass().getSimpleName());
        logger.error("异常信息: {}", e.getMessage());
    }

    /**
     * 敏感信息脱敏处理
     */
    private Map<String, Object> maskSensitiveInfo(Map<String, Object> payParams) {
        if (payParams == null) {
            return null;
        }

        // 创建副本以避免修改原始参数
        Map<String, Object> maskedParams = new java.util.HashMap<>(payParams);

        // 对敏感字段进行脱敏
        maskedParams.replaceAll((key, value) -> {
            if (value instanceof String) {
                String strValue = (String) value;
                if (key.toLowerCase().contains("password") || key.toLowerCase().contains("pwd")) {
                    return "***"; // 密码完全隐藏
                } else if (key.toLowerCase().contains("card") || key.toLowerCase().contains("account")) {
                    return maskString(strValue, 4); // 银行卡号等部分隐藏
                } else if (key.toLowerCase().contains("id") || key.toLowerCase().contains("openid")) {
                    return maskString(strValue, 3); // ID类信息部分隐藏
                }
            }
            return value;
        });

        return maskedParams;
    }

    /**
     * 字符串脱敏处理
     */
    private String maskString(String str, int visibleChars) {
        if (str == null || str.length() <= visibleChars * 2) {
            return "***";
        }
        int start = Math.min(visibleChars, str.length());
        int end = Math.max(str.length() - visibleChars, start);
        return str.substring(0, start) + "***" + str.substring(end);
    }

    /**
     * 获取被代理的目标策略（用于测试和监控）
     */
    public PayStrategy getTargetPayStrategy() {
        return targetPayStrategy;
    }
}