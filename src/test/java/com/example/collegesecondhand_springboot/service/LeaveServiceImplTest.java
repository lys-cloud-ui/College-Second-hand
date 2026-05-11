package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Leave;
import com.example.collegesecondhand_springboot.mapper.LeaveMapper;
import com.example.collegesecondhand_springboot.service.impl.LeaveServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LeaveServiceImplTest {

    @Mock
    private LeaveMapper leaveMapper;

    @InjectMocks
    private LeaveServiceImpl leaveService;

    private Leave leave1;
    private Leave leave2;

    @BeforeEach
    void setUp() {
        // 准备测试数据
        leave1 = new Leave();
        leave1.setLid(1);
        leave1.setGid(1001);
        leave1.setSid(2001);
        leave1.setLmessage("商品咨询");
        leave1.setLtime("2024-01-15 10:00:00");
        leave1.setSusername("张三");
        leave1.setSavatar("avatar1.jpg");

        leave2 = new Leave();
        leave2.setLid(2);
        leave2.setGid(1001);
        leave2.setSid(2002);
        leave2.setLmessage("价格优惠吗？");
        leave2.setLtime("2024-01-15 11:00:00");
        leave2.setSusername("李四");
        leave2.setSavatar("avatar2.jpg");
    }

    @Test
    void insertLeave_Success() {
        // 准备
        String sid = "2001";
        String gid = "1001";
        String lmessage = "商品咨询";

        when(leaveMapper.insertLeave(sid, gid, lmessage)).thenReturn(true);

        // 执行
        Boolean result = leaveService.insertLeave(sid, gid, lmessage);

        // 验证
        assertTrue(result);
        verify(leaveMapper, times(1)).insertLeave(sid, gid, lmessage);
    }

    @Test
    void insertLeave_ExceptionOccurs_ReturnsFalse() {
        // 准备
        String sid = "2001";
        String gid = "1001";
        String lmessage = "商品咨询";

        when(leaveMapper.insertLeave(sid, gid, lmessage)).thenThrow(new RuntimeException("数据库异常"));

        // 执行
        Boolean result = leaveService.insertLeave(sid, gid, lmessage);

        // 验证
        assertFalse(result);
        verify(leaveMapper, times(1)).insertLeave(sid, gid, lmessage);
    }

    @Test
    void deleteLeave_Success() {
        // 准备
        long lid = 1L;
        long sid = 2001L;
        int expectedResult = 1;

        when(leaveMapper.deleteLeave(lid, sid)).thenReturn(expectedResult);

        // 执行
        Integer result = leaveService.deleteLeave(lid, sid);

        // 验证
        assertEquals(expectedResult, result);
        verify(leaveMapper, times(1)).deleteLeave(lid, sid);
    }

    @Test
    void deleteLeave_NoRecordDeleted() {
        // 准备
        long lid = 999L; // 不存在的ID
        long sid = 2001L;
        int expectedResult = 0;

        when(leaveMapper.deleteLeave(lid, sid)).thenReturn(expectedResult);

        // 执行
        Integer result = leaveService.deleteLeave(lid, sid);

        // 验证
        assertEquals(expectedResult, result);
        verify(leaveMapper, times(1)).deleteLeave(lid, sid);
    }

    @Test
    void getLeavePage_ByGid_Success() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String gid = "1001";
        List<Leave> expectedLeaves = Arrays.asList(leave1, leave2);

        when(leaveMapper.getLeavePage(pageNum, pageSize, gid)).thenReturn(expectedLeaves);

        // 执行
        List<Leave> result = leaveService.getLeavePage(pageNum, pageSize, gid);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("张三", result.get(0).getSusername());
        assertEquals("李四", result.get(1).getSusername());
        verify(leaveMapper, times(1)).getLeavePage(pageNum, pageSize, gid);
    }

    @Test
    void getLeavePage_ByGid_EmptyResult() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String gid = "9999"; // 不存在的Gid

        when(leaveMapper.getLeavePage(pageNum, pageSize, gid)).thenReturn(Arrays.asList());

        // 执行
        List<Leave> result = leaveService.getLeavePage(pageNum, pageSize, gid);

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(leaveMapper, times(1)).getLeavePage(pageNum, pageSize, gid);
    }

    @Test
    void getGidTotal_Success() {
        // 准备
        String gid = "1001";
        int expectedTotal = 5;

        when(leaveMapper.getGidTotal(gid)).thenReturn(expectedTotal);

        // 执行
        int result = leaveService.getGidTotal(gid);

        // 验证
        assertEquals(expectedTotal, result);
        verify(leaveMapper, times(1)).getGidTotal(gid);
    }

    @Test
    void getGidTotal_ZeroRecords() {
        // 准备
        String gid = "9999";
        int expectedTotal = 0;

        when(leaveMapper.getGidTotal(gid)).thenReturn(expectedTotal);

        // 执行
        int result = leaveService.getGidTotal(gid);

        // 验证
        assertEquals(expectedTotal, result);
        verify(leaveMapper, times(1)).getGidTotal(gid);
    }

    @Test
    void getLeavePageSid_BySid_Success() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String sid = "2001";
        List<Leave> expectedLeaves = Arrays.asList(leave1);

        when(leaveMapper.getLeavePageSid(pageNum, pageSize, sid)).thenReturn(expectedLeaves);

        // 执行
        List<Leave> result = leaveService.getLeavePageSid(pageNum, pageSize, sid);

        // 验证
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(2001, result.get(0).getSid());
        assertEquals("商品咨询", result.get(0).getLmessage());
        verify(leaveMapper, times(1)).getLeavePageSid(pageNum, pageSize, sid);
    }

    @Test
    void getSidTotal_Success() {
        // 准备
        String sid = "2001";
        int expectedTotal = 3;

        when(leaveMapper.getSidTotal(sid)).thenReturn(expectedTotal);

        // 执行
        int result = leaveService.getSidTotal(sid);

        // 验证
        assertEquals(expectedTotal, result);
        verify(leaveMapper, times(1)).getSidTotal(sid);
    }

    @Test
    void getSidTotal_ZeroRecords() {
        // 准备
        String sid = "9999";
        int expectedTotal = 0;

        when(leaveMapper.getSidTotal(sid)).thenReturn(expectedTotal);

        // 执行
        int result = leaveService.getSidTotal(sid);

        // 验证
        assertEquals(expectedTotal, result);
        verify(leaveMapper, times(1)).getSidTotal(sid);
    }

    @Test
    void getLeavePageSid_WithNullParameters() {
        // 准备
        List<Leave> expectedLeaves = Arrays.asList(leave1, leave2);

        when(leaveMapper.getLeavePageSid(null, null, null)).thenReturn(expectedLeaves);

        // 执行
        List<Leave> result = leaveService.getLeavePageSid(null, null, null);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(leaveMapper, times(1)).getLeavePageSid(null, null, null);
    }

    @Test
    void getLeavePage_WithNullParameters() {
        // 准备
        List<Leave> expectedLeaves = Arrays.asList(leave1, leave2);

        when(leaveMapper.getLeavePage(null, null, null)).thenReturn(expectedLeaves);

        // 执行
        List<Leave> result = leaveService.getLeavePage(null, null, null);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(leaveMapper, times(1)).getLeavePage(null, null, null);
    }
}