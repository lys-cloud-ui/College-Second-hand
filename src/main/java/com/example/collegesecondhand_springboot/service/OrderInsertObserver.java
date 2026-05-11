package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Order;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName OrderInsertObserver
 * @description
 * @date 2025/11/18 11:04
 **/
public interface OrderInsertObserver {
  /**
   * 当订单插入成功时调用
   * @param order 插入的订单对象
   * @param insertResult 插入结果
   */
  void onOrderInsertSuccess(Order order, boolean insertResult);

  /**
   * 当订单插入失败时调用
   * @param order 尝试插入的订单对象
   * @param errorMessage 错误信息
   */
  void onOrderInsertFailure(Order order, String errorMessage);

  /**
   * 获取观察者名称
   */
  String getObserverName();
}
