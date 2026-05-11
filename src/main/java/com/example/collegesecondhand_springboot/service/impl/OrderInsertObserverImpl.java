package com.example.collegesecondhand_springboot.service.impl;

import com.example.collegesecondhand_springboot.entity.Order;
import com.example.collegesecondhand_springboot.service.OrderInsertObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author 李永盛
 * @version v1.0
 * @className OrderInsertObserverImpl
 * @description
 * @date 2025/11/18 11:06
 **/
@Slf4j
@Component
public class OrderInsertObserverImpl implements OrderInsertObserver {
  @Override
  public void onOrderInsertSuccess(Order order, boolean insertResult) {
    log.info("📦 订单插入成功观察者开始处理 - 订单ID: {}, 商品ID: {}, 买家: {}",
        order.getOid(), order.getGid(), order.getBUYSid());

    try {
      // 1. 记录订单创建日志
      logOrderCreation(order);

      // 2. 更新商品状态为交易中
      updateGoodsTradingStatus(order.getGid());

      // 3. 发送新订单通知给卖家
      notifySellerNewOrder(order);

      // 4. 可以扩展：库存锁定、风控检查等
      performRiskControlCheck(order);

      log.info("✅ 订单插入成功处理完成: {}", order.getOid());

    } catch (Exception e) {
      log.error("❌ 订单插入成功观察者处理异常: {}", order.getOid(), e);
    }
  }

  @Override
  public void onOrderInsertFailure(Order order, String errorMessage) {
    log.warn("⚠️ 订单插入失败观察者处理 - 订单ID: {}, 错误: {}",
        order != null ? order.getOid() : "null", errorMessage);

    try {
      // 1. 记录失败日志
      logFailure(order, errorMessage);

      // 2. 可以扩展：发送失败通知、清理临时数据等
      handleInsertFailure(order, errorMessage);

    } catch (Exception e) {
      log.error("❌ 订单插入失败观察者处理异常", e);
    }
  }

  @Override
  public String getObserverName() {
    return "OrderInsertObserver";
  }

  private void logOrderCreation(Order order) {
    log.info("📝 记录订单创建日志 - 订单: {}, 金额: {}, 时间: {}",
        order.getOid(), order.getOprice(), order.getOtime());
  }

  private void updateGoodsTradingStatus(Integer goodsId) {
    // 更新商品状态为交易中，防止重复购买
    log.info("🔄 更新商品状态为交易中: {}", goodsId);
    // goodsService.updateGoodsStatus(goodsId, "TRADING");
  }

  private void notifySellerNewOrder(Order order) {
    // 发送新订单通知给卖家
    log.info("📧 发送新订单通知 - 商品: {}, 买家: {}", order.getGid(), order.getBUYSid());
    // notificationService.sendToSeller(order.getGid(), "您有新的订单，请及时处理");
  }

  private void performRiskControlCheck(Order order) {
    // 风控检查：同一用户频繁下单检查等
    log.info("🔒 执行风控检查 - 订单: {}, 买家: {}", order.getOid(), order.getBUYSid());
  }

  private void logFailure(Order order, String errorMessage) {
    log.error("💥 订单插入失败记录 - 订单: {}, 错误: {}",
        order != null ? order.getOid() : "unknown", errorMessage);
  }

  private void handleInsertFailure(Order order, String errorMessage) {
    // 处理插入失败的逻辑，如清理、重试等
    log.info("🛠️ 处理订单插入失败情况");
  }
}
