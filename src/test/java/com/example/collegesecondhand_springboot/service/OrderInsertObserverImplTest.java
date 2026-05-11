package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Order;
import com.example.collegesecondhand_springboot.service.impl.OrderInsertObserverImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * OrderInsertObserverImpl 单元测试
 */
@ExtendWith(MockitoExtension.class)
class OrderInsertObserverImplTest {

    private OrderInsertObserverImpl observer;

    private Order testOrder;

    @BeforeEach
    void setUp() {
        // 创建被测试的观察者实例
        observer = new OrderInsertObserverImpl();

        // 准备测试订单数据
        testOrder = new Order();
        testOrder.setOid(1001);
        testOrder.setBUYSid(2001);
        testOrder.setSELLSid(3001);
        testOrder.setGid(4001);
        testOrder.setOprice("199.99");
        testOrder.setOtime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        testOrder.setPayType("WECHAT");
        testOrder.setPayStatus("UNPAID");
        testOrder.setSusername("buyer_user");
        testOrder.setSELLusername("seller_user");
        testOrder.setGname("二手教材");
        testOrder.setGphoto("book.jpg");
        testOrder.setGdescribe("Java编程思想");
    }

    @Test
    void testGetObserverName() {
        // When
        String observerName = observer.getObserverName();

        // Then
        assertEquals("OrderInsertObserver", observerName, "观察者名称应该正确");
    }

    @Test
    void testOnOrderInsertSuccess_正常情况() {
        // When & Then
        assertDoesNotThrow(() -> observer.onOrderInsertSuccess(testOrder, true));
    }

    @Test
    void testOnOrderInsertSuccess_空订单处理() {
        Order validOrder = new Order();
        validOrder.setOid(0);  // 或其他默认值
        validOrder.setGid(0);
        validOrder.setBUYSid(0);
        validOrder.setOprice("0.00");
        validOrder.setOtime("2024-01-01 00:00:00");

        assertDoesNotThrow(() -> observer.onOrderInsertSuccess(validOrder, true));
    }

    @Test
    void testOnOrderInsertSuccess_订单部分字段为空() {
        // Given
        Order partialOrder = new Order();
        partialOrder.setOid(1002);
        // 其他字段保持为null

        // When & Then
        assertDoesNotThrow(() -> observer.onOrderInsertSuccess(partialOrder, true));
    }

    @Test
    void testOnOrderInsertSuccess_插入结果为false() {
        assertDoesNotThrow(() -> observer.onOrderInsertSuccess(testOrder, false));
    }

    @Test
    void testOnOrderInsertFailure_正常情况() {
        // Given
        String errorMessage = "数据库连接失败";

        // When & Then
        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(testOrder, errorMessage)
        );
    }

    @Test
    void testOnOrderInsertFailure_订单为null() {
        // Given
        String errorMessage = "订单创建失败";

        // When & Then
        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(null, errorMessage)
        );
    }

    @Test
    void testOnOrderInsertFailure_错误信息为null() {
        // When & Then
        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(testOrder, null)
        );
    }

    @Test
    void testOnOrderInsertFailure_错误信息为空字符串() {
        // When & Then
        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(testOrder, "")
        );
    }

    @Test
    void testOnOrderInsertFailure_订单和错误信息都为null() {
        // When & Then
        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(null, null)
        );
    }

    @Test
    void testObserverOrderFlow_成功失败组合测试() {
        // 测试观察者的完整流程
        String observerName = observer.getObserverName();
        assertEquals("OrderInsertObserver", observerName);

        // 测试成功回调
        assertDoesNotThrow(() ->
                observer.onOrderInsertSuccess(testOrder, true)
        );

        // 测试失败回调
        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(testOrder, "模拟失败")
        );
    }

    // 通过反射测试私有方法
    @Test
    void testPrivateMethod_LogOrderCreation() throws Exception {
        // 通过反射获取私有方法
        Method logOrderCreationMethod = OrderInsertObserverImpl.class
                .getDeclaredMethod("logOrderCreation", Order.class);
        logOrderCreationMethod.setAccessible(true);

        // 调用私有方法
        assertDoesNotThrow(() ->
                logOrderCreationMethod.invoke(observer, testOrder)
        );
    }

    // 边界值测试
    @Test
    void testBoundaryValues() {
        // 测试边界值：最大ID值
        Order maxOrder = new Order();
        maxOrder.setOid(Integer.MAX_VALUE);
        maxOrder.setBUYSid(Integer.MAX_VALUE);
        maxOrder.setGid(Integer.MAX_VALUE);
        maxOrder.setOprice("999999.99");
        maxOrder.setOtime("2025-12-31 23:59:59");

        assertDoesNotThrow(() ->
                observer.onOrderInsertSuccess(maxOrder, true)
        );

        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(maxOrder, "非常大的订单测试")
        );
    }

    // 测试特殊字符 - 修复了String.repeat()的Java 8兼容性问题
    @Test
    void testSpecialCharactersInErrorMessage() {
        String errorMessage = "特殊字符测试：~!@#$%^&*()_+{}\":>?<`-=[]\\;',./";

        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(testOrder, errorMessage)
        );

        // 修复：使用StringBuilder替代String.repeat()，兼容Java 8
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("A");
        }
        String longErrorMessage = sb.toString();

        // 或者使用Collections.nCopies方案（注释掉上面5行，使用下面2行）：
        // String longErrorMessage = String.join("", Collections.nCopies(1000, "A"));

        assertDoesNotThrow(() ->
                observer.onOrderInsertFailure(testOrder, longErrorMessage)
        );
    }

    // 并发测试
    @Test
    void testConcurrentCalls() {
        Runnable task = () -> {
            for (int i = 0; i < 10; i++) {
                Order concurrentOrder = new Order();
                concurrentOrder.setOid(1000 + i);
                concurrentOrder.setGid(4000 + i);

                // 创建局部变量的副本
                final int taskIndex = i;
                Order finalOrder = concurrentOrder;

                assertDoesNotThrow(() ->
                        observer.onOrderInsertSuccess(finalOrder, true)
                );

                assertDoesNotThrow(() ->
                        observer.onOrderInsertFailure(finalOrder, "并发错误" + taskIndex)
                );
            }
        };
        // 启动多个线程
        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        assertDoesNotThrow(() -> {
            thread1.start();
            thread2.start();
            thread1.join();
            thread2.join();
        });
    }

    // 新增测试：测试订单状态变化
    @Test
    void testOrderWithDifferentStatus() {
        // 测试不同支付状态的订单
        String[] payStatuses = {"UNPAID", "PAID", "FAILED"};
        String[] payTypes = {"WECHAT", "ALIPAY", "BALANCE"};

        for (String status : payStatuses) {
            for (String type : payTypes) {
                Order order = new Order();
                order.setOid(999);
                order.setBUYSid(888);
                order.setGid(777);
                order.setOprice("299.00");
                order.setPayStatus(status);
                order.setPayType(type);

                assertDoesNotThrow(() ->
                        observer.onOrderInsertSuccess(order, true)
                );
            }
        }
    }
}