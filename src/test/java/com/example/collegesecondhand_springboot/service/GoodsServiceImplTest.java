package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Goods;
import com.example.collegesecondhand_springboot.mapper.CollectionMapper;
import com.example.collegesecondhand_springboot.mapper.GoodsMapper;
import com.example.collegesecondhand_springboot.mapper.LeaveMapper;
import com.example.collegesecondhand_springboot.mapper.OrderMapper;
import com.example.collegesecondhand_springboot.service.impl.GoodsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GoodsServiceImplTest {

    @Mock
    private GoodsMapper goodsMapper;

    @Mock
    private LeaveMapper leaveMapper;

    @Mock
    private CollectionMapper collectionMapper;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private GoodsServiceImpl goodsService;

    private Goods mockGoods;
    private List<Goods> mockGoodsList;

    @BeforeEach
    void setUp() {
        // 创建测试数据
        mockGoods = new Goods();
        mockGoods.setGid(1);
        mockGoods.setGname("测试商品");
        mockGoods.setSid(123);
        mockGoods.setGstatus("出售中");
        mockGoods.setGdescribe("这是一个测试商品");
        mockGoods.setGbuyprice("100.00");
        mockGoods.setGsellprice("80.00");
        mockGoods.setCategoryId(1);

        Goods goods2 = new Goods();
        goods2.setGid(2);
        goods2.setGname("测试商品2");

        mockGoodsList = Arrays.asList(mockGoods, goods2);
    }

    @Test
    void testFindAll() {
        // 准备
        when(goodsMapper.findAll()).thenReturn(mockGoodsList);

        // 执行
        List<Goods> result = goodsService.findAll();

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("测试商品", result.get(0).getGname());
        verify(goodsMapper, times(1)).findAll();
    }

    @Test
    void testGetSidGoods() {
        // 准备
        String sid = "123";
        String gstatus = "出售中";
        String gname = "测试";
        when(goodsMapper.getSidGoods(sid, gstatus, gname)).thenReturn(mockGoodsList);

        // 执行
        List<Goods> result = goodsService.getSidGoods(sid, gstatus, gname);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(goodsMapper, times(1)).getSidGoods(sid, gstatus, gname);
    }

    @Test
    void testFindOne() {
        // 准备
        Integer gid = 1;
        when(goodsMapper.findOne(gid)).thenReturn(mockGoods);

        // 执行
        Goods result = goodsService.findOne(gid);

        // 验证
        assertNotNull(result);
        assertEquals(gid, result.getGid());
        assertEquals("测试商品", result.getGname());
        verify(goodsMapper, times(1)).findOne(gid);
    }

    @Test
    void testFindOne_WhenNotFound() {
        // 准备
        Integer gid = 999;
        when(goodsMapper.findOne(gid)).thenReturn(null);

        // 执行
        Goods result = goodsService.findOne(gid);

        // 验证
        assertNull(result);
        verify(goodsMapper, times(1)).findOne(gid);
    }

    @Test
    void testInsertGoods_Success() {
        // 准备
        when(goodsMapper.insertGoods(mockGoods)).thenReturn(true);

        // 执行
        Boolean result = goodsService.insertGoods(mockGoods);

        // 验证
        assertTrue(result);
        verify(goodsMapper, times(1)).insertGoods(mockGoods);
    }

    @Test
    void testInsertGoods_Failure() {
        // 准备
        when(goodsMapper.insertGoods(mockGoods)).thenThrow(new RuntimeException("数据库错误"));

        // 执行
        Boolean result = goodsService.insertGoods(mockGoods);

        // 验证
        assertFalse(result);
        verify(goodsMapper, times(1)).insertGoods(mockGoods);
    }

    @Test
    void testUpdateGoodsGstatus_Success() {
        // 准备
        String gid = "1";
        String gstatus = "已售出";
        when(goodsMapper.updateGoodsGstatus(gid, gstatus)).thenReturn(true);

        // 执行
        Boolean result = goodsService.updateGoodsGstatus(gid, gstatus);

        // 验证
        assertTrue(result);
        verify(goodsMapper, times(1)).updateGoodsGstatus(gid, gstatus);
    }

    @Test
    void testUpdateGoodsGstatus_Failure() {
        // 准备
        String gid = "1";
        String gstatus = "已售出";
        when(goodsMapper.updateGoodsGstatus(gid, gstatus)).thenThrow(new RuntimeException("更新失败"));

        // 执行
        Boolean result = goodsService.updateGoodsGstatus(gid, gstatus);

        // 验证
        assertFalse(result);
        verify(goodsMapper, times(1)).updateGoodsGstatus(gid, gstatus);
    }

    @Test
    void testUpdateGoods_Success() {
        // 准备
        when(goodsMapper.updateGoods(mockGoods)).thenReturn(true);

        // 执行
        Boolean result = goodsService.updateGoods(mockGoods);

        // 验证
        assertTrue(result);
        verify(goodsMapper, times(1)).updateGoods(mockGoods);
    }

    @Test
    void testUpdateGoods_Failure() {
        // 准备
        when(goodsMapper.updateGoods(mockGoods)).thenThrow(new RuntimeException("更新失败"));

        // 执行
        Boolean result = goodsService.updateGoods(mockGoods);

        // 验证
        assertFalse(result);
        verify(goodsMapper, times(1)).updateGoods(mockGoods);
    }

    @Test
    void testUpdateStudentGoods_Success() {
        // 准备
        when(goodsMapper.updateStudentGoods(mockGoods)).thenReturn(true);

        // 执行
        Boolean result = goodsService.updateStudentGoods(mockGoods);

        // 验证
        assertTrue(result);
        verify(goodsMapper, times(1)).updateStudentGoods(mockGoods);
    }

    @Test
    void testUpdateStudentGoods_Failure() {
        // 准备
        when(goodsMapper.updateStudentGoods(mockGoods)).thenThrow(new RuntimeException("更新失败"));

        // 执行
        Boolean result = goodsService.updateStudentGoods(mockGoods);

        // 验证
        assertFalse(result);
        verify(goodsMapper, times(1)).updateStudentGoods(mockGoods);
    }

    @Test
    void testDeleteGoods_Success() {
        // 准备
        long gid = 1L;
        when(leaveMapper.deleteLeaveByGid(gid)).thenReturn(2);
        when(collectionMapper.deleteCollectionByGid(gid)).thenReturn(1);
        when(orderMapper.deleteOrderByGid(gid)).thenReturn(1);
        when(goodsMapper.deleteGoods(gid)).thenReturn(1);

        // 执行
        Integer result = goodsService.deleteGoods(gid);

        // 验证
        assertEquals(1, result);
        verify(leaveMapper, times(1)).deleteLeaveByGid(gid);
        verify(collectionMapper, times(1)).deleteCollectionByGid(gid);
        verify(orderMapper, times(1)).deleteOrderByGid(gid);
        verify(goodsMapper, times(1)).deleteGoods(gid);
    }

    @Test
    void testDeleteGoods_WithException() {
        // 准备
        long gid = 1L;
        when(leaveMapper.deleteLeaveByGid(gid)).thenThrow(new RuntimeException("删除留言失败"));

        // 执行和验证
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            goodsService.deleteGoods(gid);
        });

        assertTrue(exception.getMessage().contains("删除失败"));
        verify(leaveMapper, times(1)).deleteLeaveByGid(gid);
        verify(collectionMapper, never()).deleteCollectionByGid(anyLong());
        verify(orderMapper, never()).deleteOrderByGid(anyLong());
        verify(goodsMapper, never()).deleteGoods(anyLong());
    }

    @Test
    void testDeleteGoodsBatch_Success() {
        // 准备
        List<Integer> gids = Arrays.asList(1, 2, 3);
        when(leaveMapper.deleteLeaveBatchByGid(gids)).thenReturn(5);
        when(collectionMapper.deleteCollectionBatchByGid(gids)).thenReturn(3);
        when(orderMapper.deleteOrderBatchByGid(gids)).thenReturn(2);
        when(goodsMapper.deleteGoodsBatch(gids)).thenReturn(3);

        // 执行
        Integer result = goodsService.deleteGoodsBatch(gids);

        // 验证
        assertEquals(3, result);
        verify(leaveMapper, times(1)).deleteLeaveBatchByGid(gids);
        verify(collectionMapper, times(1)).deleteCollectionBatchByGid(gids);
        verify(orderMapper, times(1)).deleteOrderBatchByGid(gids);
        verify(goodsMapper, times(1)).deleteGoodsBatch(gids);
    }

    @Test
    void testDeleteGoodsBatch_WithException() {
        // 准备
        List<Integer> gids = Arrays.asList(1, 2, 3);
        when(leaveMapper.deleteLeaveBatchByGid(gids)).thenThrow(new RuntimeException("批量删除失败"));

        // 执行和验证
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            goodsService.deleteGoodsBatch(gids);
        });

        assertTrue(exception.getMessage().contains("删除失败"));
        verify(leaveMapper, times(1)).deleteLeaveBatchByGid(gids);
        verify(collectionMapper, never()).deleteCollectionBatchByGid(anyList());
        verify(orderMapper, never()).deleteOrderBatchByGid(anyList());
        verify(goodsMapper, never()).deleteGoodsBatch(anyList());
    }

    @Test
    void testGetGoodsPage() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String gname = "测试";
        when(goodsMapper.getGoodsPage(pageNum, pageSize, gname)).thenReturn(mockGoodsList);

        // 执行
        List<Goods> result = goodsService.getGoodsPage(pageNum, pageSize, gname);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(goodsMapper, times(1)).getGoodsPage(pageNum, pageSize, gname);
    }

    @Test
    void testGetSidTotal() {
        // 准备
        String sid = "123";
        String gstatus = "出售中";
        String gname = "测试";
        when(goodsMapper.getSidTotal(sid, gstatus, gname)).thenReturn(5);

        // 执行
        int result = goodsService.getSidTotal(sid, gstatus, gname);

        // 验证
        assertEquals(5, result);
        verify(goodsMapper, times(1)).getSidTotal(sid, gstatus, gname);
    }

    @Test
    void testGetTotal() {
        // 准备
        String gname = "测试";
        when(goodsMapper.getTotal(gname)).thenReturn(10);

        // 执行
        int result = goodsService.getTotal(gname);

        // 验证
        assertEquals(10, result);
        verify(goodsMapper, times(1)).getTotal(gname);
    }

    @Test
    void testGetTotal_WithNullGname() {
        // 准备
        when(goodsMapper.getTotal(null)).thenReturn(20);

        // 执行
        int result = goodsService.getTotal(null);

        // 验证
        assertEquals(20, result);
        verify(goodsMapper, times(1)).getTotal(null);
    }

    @Test
    void testGetAllTotal() {
        // 准备
        when(goodsMapper.getAllTotal()).thenReturn(50);

        // 执行
        int result = goodsService.getAllTotal();

        // 验证
        assertEquals(50, result);
        verify(goodsMapper, times(1)).getAllTotal();
    }

    @Test
    void testGetAdminGoodsPage() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String gname = "测试";
        when(goodsMapper.getAdminGoodsPage(pageNum, pageSize, gname)).thenReturn(mockGoodsList);

        // 执行
        List<Goods> result = goodsService.getAdminGoodsPage(pageNum, pageSize, gname);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(goodsMapper, times(1)).getAdminGoodsPage(pageNum, pageSize, gname);
    }

    @Test
    void testGetAdminTotal() {
        // 准备
        String gname = "测试";
        when(goodsMapper.getAdminTotal(gname)).thenReturn(15);

        // 执行
        int result = goodsService.getAdminTotal(gname);

        // 验证
        assertEquals(15, result);
        verify(goodsMapper, times(1)).getAdminTotal(gname);
    }

    @Test
    void testFindByCategoryId() {
        // 准备
        Integer categoryId = 1;
        when(goodsMapper.findByCategoryId(categoryId)).thenReturn(mockGoodsList);

        // 执行
        List<Goods> result = goodsService.findByCategoryId(categoryId);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(goodsMapper, times(1)).findByCategoryId(categoryId);
    }

    @Test
    void testFindByCategoryId_EmptyResult() {
        // 准备
        Integer categoryId = 999;
        when(goodsMapper.findByCategoryId(categoryId)).thenReturn(Collections.emptyList());

        // 执行
        List<Goods> result = goodsService.findByCategoryId(categoryId);

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(goodsMapper, times(1)).findByCategoryId(categoryId);
    }
}