package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.common.Constants;
import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.entity.Order;
import com.example.collegesecondhand_springboot.mapper.OrderMapper;
import com.example.collegesecondhand_springboot.service.OrderInsertObserver;
import com.example.collegesecondhand_springboot.service.PayService;
import com.example.collegesecondhand_springboot.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessException;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderMapper orderMapper;

    @Mock
    private PayService payService;

    @Mock
    private OrderInsertObserver orderInsertObserver;

    @InjectMocks
    private OrderServiceImpl orderService;

    private Order mockOrder;
    private List<Order> mockOrderList;

    @BeforeEach
    void setUp() {
        // 初始化测试数据
        mockOrder = new Order();
        mockOrder.setOid(1);
        mockOrder.setBUYSid(1001);
        mockOrder.setSELLSid(2001);
        mockOrder.setGid(3001);
        mockOrder.setOprice("150.00");
        mockOrder.setPayStatus("UNPAID");
        mockOrder.setPayType("WECHAT");

        mockOrderList = Arrays.asList(mockOrder, createOrder(2, "250.00"));
    }

    private Order createOrder(Integer oid, String price) {
        Order order = new Order();
        order.setOid(oid);
        order.setBUYSid(1001);
        order.setSELLSid(2001);
        order.setGid(3001);
        order.setOprice(price);
        return order;
    }

    @Test
    void testFindAll() {
        // 准备
        when(orderMapper.findAll()).thenReturn(mockOrderList);

        // 执行
        List<Order> result = orderService.findAll();

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(orderMapper, times(1)).findAll();
    }

    @Test
    void testFindAll_Empty() {
        // 准备
        when(orderMapper.findAll()).thenReturn(Collections.emptyList());

        // 执行
        List<Order> result = orderService.findAll();

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetOneOrder() {
        // 准备
        String orderId = "1";
        when(orderMapper.getOneOrder(orderId)).thenReturn(mockOrder);

        // 执行
        Order result = orderService.getOneOrder(orderId);

        // 验证
        assertNotNull(result);
        assertEquals(1, result.getOid());
        verify(orderMapper, times(1)).getOneOrder(orderId);
    }

    @Test
    void testFindOne() {
        // 准备
        String orderId = "1";
        when(orderMapper.findOne(orderId)).thenReturn(mockOrder);

        // 执行
        Order result = orderService.findOne(orderId);

        // 验证
        assertNotNull(result);
        assertEquals(1, result.getOid());
        verify(orderMapper, times(1)).findOne(orderId);
    }

    @Test
    void testFindOne_NotFound() {
        // 准备
        String orderId = "999";
        when(orderMapper.findOne(orderId)).thenReturn(null);

        // 执行
        Order result = orderService.findOne(orderId);

        // 验证
        assertNull(result);
    }

    @Test
    void testFindOneBUY() {
        // 准备
        String buyerId = "1001";
        String orderId = "1";
        when(orderMapper.findOneBUY(buyerId, orderId)).thenReturn(mockOrderList);

        // 执行
        List<Order> result = orderService.findOneBUY(buyerId, orderId);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(orderMapper, times(1)).findOneBUY(buyerId, orderId);
    }

    @Test
    void testGetBUYTotal() {
        // 准备
        String buyerId = "1001";
        String orderId = "1";
        when(orderMapper.getBUYTotal(buyerId, orderId)).thenReturn(5);

        // 执行
        int result = orderService.getBUYTotal(buyerId, orderId);

        // 验证
        assertEquals(5, result);
        verify(orderMapper, times(1)).getBUYTotal(buyerId, orderId);
    }

    @Test
    void testFindOneSELL() {
        // 准备
        String sellerId = "2001";
        String orderId = "1";
        when(orderMapper.findOneSELL(sellerId, orderId)).thenReturn(mockOrderList);

        // 执行
        List<Order> result = orderService.findOneSELL(sellerId, orderId);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(orderMapper, times(1)).findOneSELL(sellerId, orderId);
    }

    @Test
    void testGetSELLTotal() {
        // 准备
        String sellerId = "2001";
        String orderId = "1";
        when(orderMapper.getSELLTotal(sellerId, orderId)).thenReturn(3);

        // 执行
        int result = orderService.getSELLTotal(sellerId, orderId);

        // 验证
        assertEquals(3, result);
        verify(orderMapper, times(1)).getSELLTotal(sellerId, orderId);
    }

    @Test
    void testInsertOrderWithParams_Success() {
        // 准备
        String buyerId = "1001";
        String sellerId = "2001";
        String goodsId = "3001";
        String price = "150.00";

        when(orderMapper.insertOrder(any(Order.class))).thenAnswer(invocation -> {
            Order order = invocation.getArgument(0);
            // 模拟MyBatis设置自增ID
            order.setOid(1001);
            return 1;
        });

        // 执行
        Order result = orderService.insertOrder(buyerId, sellerId, goodsId, price);

        // 验证
        assertNotNull(result);
        assertEquals(1001, result.getOid());
        assertEquals(1001, result.getBUYSid());
        assertEquals(2001, result.getSELLSid());
        assertEquals(3001, result.getGid());
        assertEquals("150.00", result.getOprice());
        verify(orderMapper, times(1)).insertOrder(any(Order.class));
    }

    @Test
    void testInsertOrderWithParams_DataAccessException() {
        // 准备
        String buyerId = "1001";
        String sellerId = "2001";
        String goodsId = "3001";
        String price = "150.00";

        when(orderMapper.insertOrder(any(Order.class))).thenThrow(new DataAccessException("数据库异常") {});

        // 执行 & 验证
        assertThrows(RuntimeException.class, () -> {
            orderService.insertOrder(buyerId, sellerId, goodsId, price);
        });
    }

    @Test
    void testInsertOrderWithObserver_Success() {
        // 准备
        Order newOrder = new Order();
        newOrder.setOid(1001);
        newOrder.setBUYSid(1001);
        newOrder.setSELLSid(2001);

        when(orderMapper.insertOrder(newOrder)).thenReturn(1);

        // 注册观察者
        orderService.registerObserver(orderInsertObserver);
        when(orderInsertObserver.getObserverName()).thenReturn("TestObserver");

        // 执行
        Result result = orderService.insertOrder(newOrder);

        // 验证
        assertNotNull(result);
        assertEquals(Constants.CODE_200, result.getCode());
        assertEquals("订单创建成功", result.getMsg());
        verify(orderMapper, times(1)).insertOrder(newOrder);
        verify(orderInsertObserver, times(1)).onOrderInsertSuccess(newOrder, true);
    }

    @Test
    void testInsertOrderWithObserver_Failure() {
        // 准备
        Order newOrder = new Order();
        newOrder.setOid(1001);

        when(orderMapper.insertOrder(newOrder)).thenReturn(0);
        when(orderInsertObserver.getObserverName()).thenReturn("TestObserver");

        // 注册观察者
        orderService.registerObserver(orderInsertObserver);

        // 执行
        Result result = orderService.insertOrder(newOrder);

        // 验证
        assertNotNull(result);
        assertNotEquals(Constants.CODE_200, result.getCode());
        assertTrue(result.getMsg().contains("失败"));
        verify(orderMapper, times(1)).insertOrder(newOrder);
        verify(orderInsertObserver, times(1)).onOrderInsertFailure(eq(newOrder), anyString());
    }


    @Test
    void testInsertOrderWithObserver_NullOrderId() {
        // 准备
        Order order = new Order();
        order.setOid(null);

        when(orderInsertObserver.getObserverName()).thenReturn("TestObserver");
        orderService.registerObserver(orderInsertObserver);

        // 执行
        Result result = orderService.insertOrder(order);

        // 验证
        assertNotNull(result);
        assertNotEquals(Constants.CODE_200, result.getCode());
        verify(orderMapper, never()).insertOrder(any());
        verify(orderInsertObserver, times(1)).onOrderInsertFailure(eq(order), anyString());
    }

    @Test
    void testInsertOrderWithObserver_Exception() {
        // 准备
        Order newOrder = new Order();
        newOrder.setOid(1001);

        when(orderMapper.insertOrder(newOrder)).thenThrow(new RuntimeException("数据库异常"));
        when(orderInsertObserver.getObserverName()).thenReturn("TestObserver");
        orderService.registerObserver(orderInsertObserver);

        // 执行
        Result result = orderService.insertOrder(newOrder);

        // 验证
        assertNotNull(result);
        assertNotEquals(Constants.CODE_200, result.getCode());
        assertTrue(result.getMsg().contains("异常"));
        verify(orderMapper, times(1)).insertOrder(newOrder);
        verify(orderInsertObserver, times(1)).onOrderInsertFailure(eq(newOrder), anyString());
    }

    @Test
    void testDeleteOrder() {
        // 准备
        long orderId = 1L;
        when(orderMapper.deleteOrder(orderId)).thenReturn(1);

        // 执行
        Integer result = orderService.deleteOrder(orderId);

        // 验证
        assertEquals(Integer.valueOf(1), result);
        verify(orderMapper, times(1)).deleteOrder(orderId);
    }

    @Test
    void testDeleteOrderBatch() {
        // 准备
        List<Integer> orderIds = Arrays.asList(1, 2, 3);
        when(orderMapper.deleteOrderBatch(orderIds)).thenReturn(3);

        // 执行
        Integer result = orderService.deleteOrderBatch(orderIds);

        // 验证
        assertEquals(Integer.valueOf(3), result);
        verify(orderMapper, times(1)).deleteOrderBatch(orderIds);
    }

    @Test
    void testGetOrderPage() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String orderId = "1";
        when(orderMapper.getOrderPage(pageNum, pageSize, orderId)).thenReturn(mockOrderList);

        // 执行
        List<Order> result = orderService.getOrderPage(pageNum, pageSize, orderId);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(orderMapper, times(1)).getOrderPage(pageNum, pageSize, orderId);
    }

    @Test
    void testGetTotal() {
        // 准备
        String orderId = "1";
        when(orderMapper.getTotal(orderId)).thenReturn(5);

        // 执行
        int result = orderService.getTotal(orderId);

        // 验证
        assertEquals(5, result);
        verify(orderMapper, times(1)).getTotal(orderId);
    }

    @Test
    void testGetAllTotal() {
        // 准备
        when(orderMapper.getAllTotal()).thenReturn(100);

        // 执行
        int result = orderService.getAllTotal();

        // 验证
        assertEquals(100, result);
        verify(orderMapper, times(1)).getAllTotal();
    }

    @Test
    void testGetOpriceTotal() {
        // 准备
        String totalPrice = "15000.00";
        when(orderMapper.getOpriceTotal()).thenReturn(totalPrice);

        // 执行
        String result = orderService.getOpriceTotal();

        // 验证
        assertEquals(totalPrice, result);
        verify(orderMapper, times(1)).getOpriceTotal();
    }


    @Test
    void testPayOrder_OrderNotFound() {
        // 准备
        String orderId = "999";
        String payType = "WECHAT";
        Map<String, Object> payParams = new HashMap<>();

        when(orderMapper.findOne(orderId)).thenReturn(null);

        // 执行
        Result result = orderService.payOrder(orderId, payType, payParams);

        // 验证
        assertNotNull(result);
        assertNotEquals(Constants.CODE_200, result.getCode());
        assertTrue(result.getMsg().contains("不存在"));
        verify(orderMapper, times(1)).findOne(orderId);
        verify(payService, never()).executePay(any(), any(), any(), any());
        verify(orderMapper, never()).updatePayStatus(any(), any(), any(),any());
    }

    @Test
    void testPayOrder_AlreadyPaid() {
        // 准备
        String orderId = "1";
        String payType = "WECHAT";
        Map<String, Object> payParams = new HashMap<>();

        Order mockOrder = new Order();
        mockOrder.setOid(1);
        mockOrder.setPayStatus("PAID");

        when(orderMapper.findOne(orderId)).thenReturn(mockOrder);

        // 执行
        Result result = orderService.payOrder(orderId, payType, payParams);

        // 验证
        assertNotNull(result);
        assertNotEquals(Constants.CODE_200, result.getCode());
        assertTrue(result.getMsg().contains("已支付"));
        verify(orderMapper, times(1)).findOne(orderId);
        verify(payService, never()).executePay(any(), any(), any(), any());
        verify(orderMapper, never()).updatePayStatus(any(), any(), any(),any());
    }


    @Test
    void testGetPayStatus_OrderExists() {
        // 准备
        String orderId = "1";
        Order mockOrder = new Order();
        mockOrder.setPayStatus("PAID");

        when(orderMapper.findOne(orderId)).thenReturn(mockOrder);

        // 执行
        String result = orderService.getPayStatus(orderId);

        // 验证
        assertEquals("PAID", result);
        verify(orderMapper, times(1)).findOne(orderId);
    }

    @Test
    void testGetPayStatus_OrderNotExists() {
        // 准备
        String orderId = "999";
        when(orderMapper.findOne(orderId)).thenReturn(null);

        // 执行
        String result = orderService.getPayStatus(orderId);

        // 验证
        assertEquals("NOT_EXIST", result);
        verify(orderMapper, times(1)).findOne(orderId);
    }

    @Test
    void testRegisterAndRemoveObserver() {
        // 测试注册和移除观察者
        // 因为observers是私有字段，我们需要验证没有异常抛出
        assertDoesNotThrow(() -> {
            // 注册观察者
            orderService.registerObserver(orderInsertObserver);

            // 再次注册同一观察者（应该不会重复添加）
            orderService.registerObserver(orderInsertObserver);

            // 移除观察者
            orderService.removeObserver(orderInsertObserver);
        });
    }
}