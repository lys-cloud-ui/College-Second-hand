package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Order;

/**
 * @author 李永盛
 * @version v1.0
 * @className OrderInsertSubject
 * @description
 * @date 2025/11/18 11:05
 **/
public interface OrderInsertSubject {
  /**
   * 注册观察者
   */
  void registerObserver(OrderInsertObserver observer);

  /**
   * 移除观察者
   */
  void removeObserver(OrderInsertObserver observer);

  /**
   * 通知所有观察者订单插入成功
   */
  void notifyOrderInsertSuccess(Order order, boolean insertResult);

  /**
   * 通知所有观察者订单插入失败
   */
  void notifyOrderInsertFailure(Order order, String errorMessage);
}
