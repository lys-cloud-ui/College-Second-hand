package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Admin;
import com.example.collegesecondhand_springboot.mapper.AdminMapper;
import com.example.collegesecondhand_springboot.service.impl.AdminServiceImpl;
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
import static org.mockito.Mockito.*;

/**
 * AdminServiceImpl 单元测试
 */
@ExtendWith(MockitoExtension.class)
class AdminServiceImplTest {

    @Mock
    private AdminMapper adminMapper;

    @InjectMocks
    private AdminServiceImpl adminService;

    private Admin testAdmin;
    private Admin testAdmin2;
    private List<Admin> adminList;

    @BeforeEach
    void setUp() {
        // 准备测试数据 - 使用Admin类中实际存在的字段
        testAdmin = new Admin();
        testAdmin.setAid(1);
        testAdmin.setAusername("admin");
        testAdmin.setApassword("password123");
        testAdmin.setAphone("13800138000");
        testAdmin.setAavatar("avatar1.jpg");
        testAdmin.setAtime("2024-01-01 10:00:00");
        testAdmin.setToken("token123");
        testAdmin.setNewpassword("newpass123");

        testAdmin2 = new Admin();
        testAdmin2.setAid(2);
        testAdmin2.setAusername("user");
        testAdmin2.setApassword("password456");
        testAdmin2.setAphone("13800138001");
        testAdmin2.setAavatar("avatar2.jpg");
        testAdmin2.setAtime("2024-01-02 11:00:00");
        testAdmin2.setToken("token456");
        testAdmin2.setNewpassword("newpass456");

        adminList = Arrays.asList(testAdmin, testAdmin2);
    }

    @Test
    void login_Success() {
        // 准备
        String username = "admin";
        String password = "password123";
        when(adminMapper.login(username, password)).thenReturn(testAdmin);

        // 执行
        Admin result = adminService.login(username, password);

        // 验证
        assertNotNull(result);
        assertEquals(username, result.getAusername());
        assertEquals(testAdmin.getApassword(), result.getApassword());
        verify(adminMapper, times(1)).login(username, password);
    }

    @Test
    void login_Failure() {
        // 准备
        String username = "admin";
        String password = "wrongpassword";
        when(adminMapper.login(username, password)).thenReturn(null);

        // 执行
        Admin result = adminService.login(username, password);

        // 验证
        assertNull(result);
        verify(adminMapper, times(1)).login(username, password);
    }

    @Test
    void registerAdmin_Success() {
        // 准备
        String username = "newadmin";
        String password = "newpassword";
        when(adminMapper.registerAdmin(username, password)).thenReturn(true);

        // 执行
        boolean result = adminService.registerAdmin(username, password);

        // 验证
        assertTrue(result);
        verify(adminMapper, times(1)).registerAdmin(username, password);
    }

    @Test
    void registerAdmin_Failure_Exception() {
        // 准备
        String username = "newadmin";
        String password = "newpassword";
        when(adminMapper.registerAdmin(username, password)).thenThrow(new RuntimeException("Database error"));

        // 执行
        boolean result = adminService.registerAdmin(username, password);

        // 验证
        assertFalse(result);
        verify(adminMapper, times(1)).registerAdmin(username, password);
    }

    @Test
    void findAll_Success() {
        // 准备
        when(adminMapper.findAll()).thenReturn(adminList);

        // 执行
        List<Admin> result = adminService.findAll();

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("admin", result.get(0).getAusername());
        assertEquals("user", result.get(1).getAusername());
        verify(adminMapper, times(1)).findAll();
    }

    @Test
    void findAll_Empty() {
        // 准备
        when(adminMapper.findAll()).thenReturn(Collections.emptyList());

        // 执行
        List<Admin> result = adminService.findAll();

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(adminMapper, times(1)).findAll();
    }

    @Test
    void findId_Success() {
        // 准备
        String username = "admin";
        String expectedId = "1";
        when(adminMapper.findId(username)).thenReturn(expectedId);

        // 执行
        String result = adminService.findId(username);

        // 验证
        assertEquals(expectedId, result);
        verify(adminMapper, times(1)).findId(username);
    }

    @Test
    void findId_NotFound() {
        // 准备
        String username = "nonexistent";
        when(adminMapper.findId(username)).thenReturn(null);

        // 执行
        String result = adminService.findId(username);

        // 验证
        assertNull(result);
        verify(adminMapper, times(1)).findId(username);
    }

    @Test
    void findOne_Success() {
        // 准备
        Integer aid = 1;
        when(adminMapper.findOne(aid)).thenReturn(testAdmin);

        // 执行
        Admin result = adminService.findOne(aid);

        // 验证
        assertNotNull(result);
        assertEquals(aid, result.getAid());
        assertEquals("admin", result.getAusername());
        verify(adminMapper, times(1)).findOne(aid);
    }

    @Test
    void findOne_NotFound() {
        // 准备
        Integer aid = 999;
        when(adminMapper.findOne(aid)).thenReturn(null);

        // 执行
        Admin result = adminService.findOne(aid);

        // 验证
        assertNull(result);
        verify(adminMapper, times(1)).findOne(aid);
    }

    @Test
    void insertAdmin_Success() {
        // 准备
        when(adminMapper.insertAdmin(testAdmin)).thenReturn(true);

        // 执行
        boolean result = adminService.insertAdmin(testAdmin);

        // 验证
        assertTrue(result);
        verify(adminMapper, times(1)).insertAdmin(testAdmin);
    }

    @Test
    void insertAdmin_Failure_Exception() {
        // 准备
        when(adminMapper.insertAdmin(testAdmin)).thenThrow(new RuntimeException("Insert failed"));

        // 执行
        boolean result = adminService.insertAdmin(testAdmin);

        // 验证
        assertFalse(result);
        verify(adminMapper, times(1)).insertAdmin(testAdmin);
    }

    @Test
    void updateAdmin_Success() {
        // 准备
        when(adminMapper.updateAdmin(testAdmin)).thenReturn(true);

        // 执行
        boolean result = adminService.updateAdmin(testAdmin);

        // 验证
        assertTrue(result);
        verify(adminMapper, times(1)).updateAdmin(testAdmin);
    }

    @Test
    void updateAdmin_Failure_Exception() {
        // 准备
        when(adminMapper.updateAdmin(testAdmin)).thenThrow(new RuntimeException("Update failed"));

        // 执行
        boolean result = adminService.updateAdmin(testAdmin);

        // 验证
        assertFalse(result);
        verify(adminMapper, times(1)).updateAdmin(testAdmin);
    }

    @Test
    void updatePassword_Success() {
        // 准备
        Integer aid = 1;
        String oldPassword = "oldpassword";
        String newPassword = "newpassword";
        when(adminMapper.updatePassword(aid, oldPassword, newPassword)).thenReturn(true);

        // 执行
        boolean result = adminService.updatePassword(aid, oldPassword, newPassword);

        // 验证
        assertTrue(result);
        verify(adminMapper, times(1)).updatePassword(aid, oldPassword, newPassword);
    }

    @Test
    void updatePassword_Failure_Exception() {
        // 准备
        Integer aid = 1;
        String oldPassword = "oldpassword";
        String newPassword = "newpassword";
        when(adminMapper.updatePassword(aid, oldPassword, newPassword)).thenThrow(new RuntimeException("Update failed"));

        // 执行
        boolean result = adminService.updatePassword(aid, oldPassword, newPassword);

        // 验证
        assertFalse(result);
        verify(adminMapper, times(1)).updatePassword(aid, oldPassword, newPassword);
    }

    @Test
    void deleteAdmin_Success() {
        // 准备
        long aid = 1L;
        Integer expectedResult = 1;
        when(adminMapper.deleteAdmin(aid)).thenReturn(expectedResult);

        // 执行
        Integer result = adminService.deleteAdmin(aid);

        // 验证
        assertEquals(expectedResult, result);
        verify(adminMapper, times(1)).deleteAdmin(aid);
    }

    @Test
    void deleteAdmin_ZeroRowsAffected() {
        // 准备
        long aid = 999L;
        Integer expectedResult = 0;
        when(adminMapper.deleteAdmin(aid)).thenReturn(expectedResult);

        // 执行
        Integer result = adminService.deleteAdmin(aid);

        // 验证
        assertEquals(expectedResult, result);
        verify(adminMapper, times(1)).deleteAdmin(aid);
    }

    @Test
    void deleteAdminBatch_Success() {
        // 准备
        List<Integer> aids = Arrays.asList(1, 2, 3);
        Integer expectedResult = 3;
        when(adminMapper.deleteAdminBatch(aids)).thenReturn(expectedResult);

        // 执行
        Integer result = adminService.deleteAdminBatch(aids);

        // 验证
        assertEquals(expectedResult, result);
        verify(adminMapper, times(1)).deleteAdminBatch(aids);
    }

    @Test
    void deleteAdminBatch_EmptyList() {
        // 准备
        List<Integer> aids = Collections.emptyList();
        Integer expectedResult = 0;
        when(adminMapper.deleteAdminBatch(aids)).thenReturn(expectedResult);

        // 执行
        Integer result = adminService.deleteAdminBatch(aids);

        // 验证
        assertEquals(expectedResult, result);
        verify(adminMapper, times(1)).deleteAdminBatch(aids);
    }

    @Test
    void getAdminPage_Success() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String username = "admin";
        when(adminMapper.getAdminPage(pageNum, pageSize, username)).thenReturn(adminList);

        // 执行
        List<Admin> result = adminService.getAdminPage(pageNum, pageSize, username);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(adminMapper, times(1)).getAdminPage(pageNum, pageSize, username);
    }

    @Test
    void getAdminPage_NoResults() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String username = "nonexistent";
        when(adminMapper.getAdminPage(pageNum, pageSize, username)).thenReturn(Collections.emptyList());

        // 执行
        List<Admin> result = adminService.getAdminPage(pageNum, pageSize, username);

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(adminMapper, times(1)).getAdminPage(pageNum, pageSize, username);
    }

    @Test
    void getAdminPage_NullParameters() {
        // 准备
        when(adminMapper.getAdminPage(null, null, null)).thenReturn(adminList);

        // 执行
        List<Admin> result = adminService.getAdminPage(null, null, null);

        // 验证
        assertNotNull(result);
        verify(adminMapper, times(1)).getAdminPage(null, null, null);
    }

    @Test
    void getTotal_WithUsername() {
        // 准备
        String username = "admin";
        int expectedTotal = 5;
        when(adminMapper.getTotal(username)).thenReturn(expectedTotal);

        // 执行
        int result = adminService.getTotal(username);

        // 验证
        assertEquals(expectedTotal, result);
        verify(adminMapper, times(1)).getTotal(username);
    }

    @Test
    void getTotal_WithoutUsername() {
        // 准备
        String username = null;
        int expectedTotal = 10;
        when(adminMapper.getTotal(username)).thenReturn(expectedTotal);

        // 执行
        int result = adminService.getTotal(username);

        // 验证
        assertEquals(expectedTotal, result);
        verify(adminMapper, times(1)).getTotal(username);
    }

    @Test
    void getAllTotal_Success() {
        // 准备
        int expectedTotal = 20;
        when(adminMapper.getAllTotal()).thenReturn(expectedTotal);

        // 执行
        int result = adminService.getAllTotal();

        // 验证
        assertEquals(expectedTotal, result);
        verify(adminMapper, times(1)).getAllTotal();
    }

    @Test
    void getAllTotal_Zero() {
        // 准备
        int expectedTotal = 0;
        when(adminMapper.getAllTotal()).thenReturn(expectedTotal);

        // 执行
        int result = adminService.getAllTotal();

        // 验证
        assertEquals(expectedTotal, result);
        verify(adminMapper, times(1)).getAllTotal();
    }

    // 边界条件测试
    @Test
    void login_NullParameters() {
        // 准备
        when(adminMapper.login(null, null)).thenReturn(null);

        // 执行
        Admin result = adminService.login(null, null);

        // 验证
        assertNull(result);
        verify(adminMapper, times(1)).login(null, null);
    }

    @Test
    void findOne_NullId() {
        // 准备
        when(adminMapper.findOne(null)).thenReturn(null);

        // 执行
        Admin result = adminService.findOne(null);

        // 验证
        assertNull(result);
        verify(adminMapper, times(1)).findOne(null);
    }

    @Test
    void deleteAdmin_NegativeId() {
        // 准备
        long aid = -1L;
        Integer expectedResult = 0;
        when(adminMapper.deleteAdmin(aid)).thenReturn(expectedResult);

        // 执行
        Integer result = adminService.deleteAdmin(aid);

        // 验证
        assertEquals(expectedResult, result);
        verify(adminMapper, times(1)).deleteAdmin(aid);
    }
}