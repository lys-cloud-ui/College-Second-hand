package com.example.collegesecondhand_springboot.service.impl;

import com.example.collegesecondhand_springboot.common.Constants;
import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.entity.Order;

import com.example.collegesecondhand_springboot.mapper.OrderMapper;
import com.example.collegesecondhand_springboot.service.OrderInsertObserver;
import com.example.collegesecondhand_springboot.service.OrderInsertSubject;
import com.example.collegesecondhand_springboot.service.OrderService;
import com.example.collegesecondhand_springboot.service.PayService;
import com.example.collegesecondhand_springboot.strategy.PayStrategy;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class OrderServiceImpl implements OrderService, OrderInsertSubject {

  @Autowired
  private OrderMapper orderMapper;
  @Autowired
  private PayService payService;
  @Autowired
  private PayStrategy payStrategy;

  // 观察者列表
  private List<OrderInsertObserver> observers = new ArrayList<>();

  // 自动注入观察者
  @Autowired(required = false)  // required=false确保没有观察者时也能正常运行
  public void setObservers(List<OrderInsertObserver> observerList) {
    if (observerList != null) {
      for (OrderInsertObserver observer : observerList) {
        registerObserver(observer);
      }
    }
  }

  // 注册单个观察者
  @Autowired
  public void setOrderInsertObserver(OrderInsertObserverImpl observer) {
    registerObserver(observer);
  }

  @Override
  public void registerObserver(OrderInsertObserver observer) {
    if (!observers.contains(observer)) {
      observers.add(observer);
      log.info("注册订单插入观察者: {}", observer.getObserverName());
    }
  }

  @Override
  public void removeObserver(OrderInsertObserver observer) {
    observers.remove(observer);
    log.info("移除订单插入观察者: {}", observer.getObserverName());
  }

  @Override
  public void notifyOrderInsertSuccess(Order order, boolean insertResult) {
    for (OrderInsertObserver observer : observers) {
      try {
        log.debug("通知观察者订单插入成功: {} -> {}",
            observer.getObserverName(), order.getOid());
        observer.onOrderInsertSuccess(order, insertResult);
      } catch (Exception e) {
        // 单个观察者异常不影响其他观察者
        log.error("观察者处理订单插入成功异常: {}", observer.getObserverName(), e);
      }
    }
  }

  @Override
  public void notifyOrderInsertFailure(Order order, String errorMessage) {
    for (OrderInsertObserver observer : observers) {
      try {
        log.debug("通知观察者订单插入失败: {} -> {}",
            observer.getObserverName(), order != null ? order.getOid() : "null");
        observer.onOrderInsertFailure(order, errorMessage);
      } catch (Exception e) {
        log.error("观察者处理订单插入失败异常: {}", observer.getObserverName(), e);
      }
    }
  }


  //查询
  @Override
  public List<Order> findAll() {
    return orderMapper.findAll();
  }

  //根据订单Oid查找所有数据(左外连接)
  @Override
  public Order getOneOrder(String Oid) {
    return orderMapper.getOneOrder(Oid);
  }

  //根据订单id查找所有数据(数据库的)
  @Override
  public Order findOne(@Param("Oid") String Oid) {
    return orderMapper.findOne(Oid);
  }

  //根据买家id查找所有数据
  @Override
  public List<Order> findOneBUY(String BUYSid, String Oid) {
    return orderMapper.findOneBUY(BUYSid, Oid);
  }

  //买家查询所有数据量
  @Override
  public int getBUYTotal(String BUYSid, String Oid) {
    return orderMapper.getBUYTotal(BUYSid, Oid);
  }

  //根据卖家id查找所有数据
  @Override
  public List<Order> findOneSELL(String SELLSid, String Oid) {
    return orderMapper.findOneSELL(SELLSid, Oid);
  }

  //买家查询所有数据量
  @Override
  public int getSELLTotal(String SELLSid, String Oid) {
    return orderMapper.getSELLTotal(SELLSid, Oid);
  }

  //插入
  @Override
  public Order insertOrder(String BUYSid, String SELLSid, String Gid, String Oprice) {
    try {
      // 创建Order对象
      Order order = new Order();
      order.setBUYSid(Integer.valueOf(BUYSid));
      order.setSELLSid(Integer.valueOf(SELLSid));
      order.setGid(Integer.valueOf(Gid));
      order.setOprice(Oprice);

      // 插入订单
      int result = orderMapper.insertOrder(order);
      log.info("插入订单结果: {}", result);
      log.info("插入后Oid: {}", order.getOid()); // 输出: 自增ID值，如: 1001

      return order;
    } catch (DataAccessException e) {
      throw new RuntimeException("创建订单失败", e);
    }
  }

  //插入(基于观察者模式)
  public Result insertOrder(Order order) {
    log.info("开始插入订单: {}", order.getOid());

    try {
      // 1. 参数验证
      if (order == null || order.getOid() == null) {
        String errorMsg = "订单参数不能为空";
        notifyOrderInsertFailure(order, errorMsg);
        return Result.error(errorMsg);
      }

      // 2. 执行插入操作
      int result = orderMapper.insertOrder(order);
      boolean insertSuccess = (result > 0);

      if (insertSuccess) {
        log.info("订单插入成功: {}", order.getOid());

        // 3. 通知所有观察者插入成功
        notifyOrderInsertSuccess(order, true);

        return Result.success("订单创建成功");
      } else {
        String errorMsg = "订单插入失败，影响行数为0";
        log.error(errorMsg);

        // 4. 通知所有观察者插入失败
        notifyOrderInsertFailure(order, errorMsg);

        return Result.error(errorMsg);
      }

    } catch (Exception e) {
      String errorMsg = "订单插入异常: " + e.getMessage();
      log.error(errorMsg, e);

      // 5. 通知所有观察者插入异常
      notifyOrderInsertFailure(order, errorMsg);

      return Result.error(errorMsg);
    }
  }

  //删除
  @Override
  public Integer deleteOrder(long Oid) {
    return orderMapper.deleteOrder(Oid);
  }

  //批量删除
  @Override
  public Integer deleteOrderBatch(List<Integer> Oids) {
    return orderMapper.deleteOrderBatch(Oids);
  }

  //分页查询
  @Override
  public List<Order> getOrderPage(Integer pageNum, Integer pageSize, String Oid) {
    return orderMapper.getOrderPage(pageNum, pageSize, Oid);
  }

  //查询所有数据量
  @Override
  public int getTotal(String Oid) {
    return orderMapper.getTotal(Oid);
  }

  //查询订单总数
  @Override
  public int getAllTotal() {
    return orderMapper.getAllTotal();
  }

  //查询订单总数
  @Override
  public String getOpriceTotal() {
    return orderMapper.getOpriceTotal();
  }

  @Override
  public Result payOrder(String Oid, String payType, Map<String, Object> payParams) {
    try {
      Order order = findOne(Oid);
      if (order == null) {
        return Result.error("订单不存在");
      }

      // 检查订单是否已支付
      if ("PAID".equals(order.getPayStatus())) {
        return Result.error("订单已支付");
      }

      BigDecimal amount = new BigDecimal(order.getOprice());

      Result payResult = payService.executePay(Oid, amount, payType, payParams);

//      String orderId = String.valueOf(order.getOid());
//      payStrategy.pay(orderId, amount, payParams);

      // 更新订单支付状态
      if (payResult.getCode().equals(Constants.CODE_200)) {
        updateOrderPayStatus(Oid, "PAID", payType,0);
      } else {
        updateOrderPayStatus(Oid, "FAILED", payType,-1);
      }

      return payResult;
    } catch (Exception e) {
      updateOrderPayStatus(Oid, "FAILED", payType,-1);
      return Result.error("支付处理异常：" + e.getMessage());
    }
  }

  @Override
  public String getPayStatus(String Oid) {
    Order order = findOne(Oid);
    return order != null ? order.getPayStatus() : "NOT_EXIST";
  }

  private void updateOrderPayStatus(String Oid, String payStatus, String payType,Integer transactionStatus) {
    // 实现更新订单支付状态的逻辑
    orderMapper.updatePayStatus(Oid, payStatus, payType, transactionStatus);
  }


}
