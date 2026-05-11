package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.entity.Goods;
import com.example.collegesecondhand_springboot.entity.Order;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName OrderService
 * @description
 * @date 2025/11/4 10:04
 **/
public interface OrderService {

  //查询
  List<Order> findAll();

  //根据订单Oid查找所有数据(左外连接)
  Order getOneOrder(String Oid);

  //根据订单id查找所有数据(数据库的)
  Order findOne(String Oid);

  //根据买家id查找所有数据
  List<Order> findOneBUY(String BUYSid, String Oid);

  //买家查询所有数据量
  int getBUYTotal(String BUYSid, String Oid);

  //根据卖家id查找所有数据
  List<Order> findOneSELL(String SELLSid, String Oid);

  //买家查询所有数据量
  int getSELLTotal(String SELLSid, String Oid);

  //插入
  Order insertOrder(String BUYSid, String SELLSid, String Gid, String Oprice);

  Result insertOrder(Order order);

  //删除
  Integer deleteOrder(long Oid);

  //批量删除
  Integer deleteOrderBatch(List<Integer> Oids);

  //分页查询
  List<Order> getOrderPage(Integer pageNum, Integer pageSize, String Oid);

  //查询所有数据量
  int getTotal(String Oid);

  //查询订单总数
  int getAllTotal();

  //查询订单总数
  String getOpriceTotal();

  // 新增支付方法
  Result payOrder(String Oid, String payType, Map<String, Object> payParams);

  // 新增支付状态查询方法
  String getPayStatus(String Oid);

//  void updateOrderPayStatus(String Oid, String payStatus, String payType);
}
