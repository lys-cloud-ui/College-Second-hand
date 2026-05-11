package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Student;
import com.example.collegesecondhand_springboot.mapper.StudentMapper;
import com.example.collegesecondhand_springboot.service.impl.StudentServiceImpl;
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
class StudentServiceImplTest {

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student testStudent;
    private List<Student> studentList;

    @BeforeEach
    void setUp() {
        // 初始化测试数据
        testStudent = new Student();
        testStudent.setSid("1");
        testStudent.setSusername("testUser");
        testStudent.setSpassword("password123");
        testStudent.setSschool("测试大学");
        testStudent.setScollege("计算机学院");
        testStudent.setSgrade("2022级");
        testStudent.setSclass("1班");
        testStudent.setSmajor("计算机科学与技术");
        testStudent.setSno("20220101");
        testStudent.setSsex("男");
        testStudent.setSqq("123456789");
        testStudent.setSwx("test_wx");
        testStudent.setSphone("13800138000");
        testStudent.setSadress("测试地址");
        testStudent.setSavatar("avatar.jpg");
        testStudent.setStime("2023-01-01");

        // 创建学生列表
        Student student2 = new Student();
        student2.setSid("2");
        student2.setSusername("user2");

        studentList = Arrays.asList(testStudent, student2);
    }

    @Test
    void testLogin_Success() {
        // 准备
        String username = "testUser";
        String password = "password123";
        when(studentMapper.login(username, password)).thenReturn(testStudent);

        // 执行
        Student result = studentService.login(username, password);

        // 验证
        assertNotNull(result);
        assertEquals("1", result.getSid());
        assertEquals("testUser", result.getSusername());
        verify(studentMapper, times(1)).login(username, password);
    }

    @Test
    void testLogin_UserNotFound() {
        // 准备
        String username = "notExist";
        String password = "password";
        when(studentMapper.login(username, password)).thenReturn(null);

        // 执行
        Student result = studentService.login(username, password);

        // 验证
        assertNull(result);
        verify(studentMapper, times(1)).login(username, password);
    }

    @Test
    void testRegisterStudent_Success() {
        // 准备
        String username = "newUser";
        String password = "newPass";
        when(studentMapper.registerStudent(username, password)).thenReturn(true);

        // 执行
        Boolean result = studentService.registerStudent(username, password);

        // 验证
        assertTrue(result);
        verify(studentMapper, times(1)).registerStudent(username, password);
    }

    @Test
    void testRegisterStudent_Failure() {
        // 准备
        String username = "newUser";
        String password = "newPass";
        when(studentMapper.registerStudent(username, password))
                .thenThrow(new RuntimeException("数据库异常"));

        // 执行
        Boolean result = studentService.registerStudent(username, password);

        // 验证
        assertFalse(result);
        verify(studentMapper, times(1)).registerStudent(username, password);
    }

    @Test
    void testFindAll() {
        // 准备
        when(studentMapper.findAll()).thenReturn(studentList);

        // 执行
        List<Student> result = studentService.findAll();

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("1", result.get(0).getSid());
        verify(studentMapper, times(1)).findAll();
    }

    @Test
    void testFindAll_EmptyList() {
        // 准备
        when(studentMapper.findAll()).thenReturn(Collections.emptyList());

        // 执行
        List<Student> result = studentService.findAll();

        // 验证
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(studentMapper, times(1)).findAll();
    }

    @Test
    void testFindId() {
        // 准备
        String username = "testUser";
        when(studentMapper.findId(username)).thenReturn("1");

        // 执行
        String result = studentService.findId(username);

        // 验证
        assertEquals("1", result);
        verify(studentMapper, times(1)).findId(username);
    }

    @Test
    void testFindOne() {
        // 准备
        Integer sid = 1;
        when(studentMapper.findOne(sid)).thenReturn(testStudent);

        // 执行
        Student result = studentService.findOne(sid);

        // 验证
        assertNotNull(result);
        assertEquals("1", result.getSid());
        assertEquals("testUser", result.getSusername());
        verify(studentMapper, times(1)).findOne(sid);
    }

    @Test
    void testInsertStudent_Success() {
        // 准备
        when(studentMapper.insertStudent(testStudent)).thenReturn(true);

        // 执行
        Boolean result = studentService.insertStudent(testStudent);

        // 验证
        assertTrue(result);
        verify(studentMapper, times(1)).insertStudent(testStudent);
    }

    @Test
    void testInsertStudent_Failure() {
        // 准备
        when(studentMapper.insertStudent(testStudent))
                .thenThrow(new RuntimeException("插入失败"));

        // 执行
        Boolean result = studentService.insertStudent(testStudent);

        // 验证
        assertFalse(result);
        verify(studentMapper, times(1)).insertStudent(testStudent);
    }

    @Test
    void testUpdateStudent_Success() {
        // 准备
        when(studentMapper.updateStudent(testStudent)).thenReturn(true);

        // 执行
        Boolean result = studentService.updateStudent(testStudent);

        // 验证
        assertTrue(result);
        verify(studentMapper, times(1)).updateStudent(testStudent);
    }

    @Test
    void testUpdateStudent_Failure() {
        // 准备
        when(studentMapper.updateStudent(testStudent))
                .thenThrow(new RuntimeException("更新失败"));

        // 执行
        Boolean result = studentService.updateStudent(testStudent);

        // 验证
        assertFalse(result);
        verify(studentMapper, times(1)).updateStudent(testStudent);
    }

    @Test
    void testUpdatePassword_Success() {
        // 准备
        Integer sid = 1;
        String oldPassword = "oldPass";
        String newPassword = "newPass";
        when(studentMapper.updatePassword(sid, oldPassword, newPassword)).thenReturn(true);

        // 执行
        Boolean result = studentService.updatePassword(sid, oldPassword, newPassword);

        // 验证
        assertTrue(result);
        verify(studentMapper, times(1)).updatePassword(sid, oldPassword, newPassword);
    }

    @Test
    void testUpdatePassword_Failure() {
        // 准备
        Integer sid = 1;
        String oldPassword = "oldPass";
        String newPassword = "newPass";
        when(studentMapper.updatePassword(sid, oldPassword, newPassword))
                .thenThrow(new RuntimeException("密码更新失败"));

        // 执行
        Boolean result = studentService.updatePassword(sid, oldPassword, newPassword);

        // 验证
        assertFalse(result);
        verify(studentMapper, times(1)).updatePassword(sid, oldPassword, newPassword);
    }

    @Test
    void testDeleteStudent() {
        // 准备
        long sid = 1L;
        Integer expectedResult = 1;
        when(studentMapper.deleteStudent(sid)).thenReturn(expectedResult);

        // 执行
        Integer result = studentService.deleteStudent(sid);

        // 验证
        assertEquals(expectedResult, result);
        verify(studentMapper, times(1)).deleteStudent(sid);
    }

    @Test
    void testDeleteStudentBatch() {
        // 准备
        List<Integer> sids = Arrays.asList(1, 2, 3);
        Integer expectedResult = 3;
        when(studentMapper.deleteStudentBatch(sids)).thenReturn(expectedResult);

        // 执行
        Integer result = studentService.deleteStudentBatch(sids);

        // 验证
        assertEquals(expectedResult, result);
        verify(studentMapper, times(1)).deleteStudentBatch(sids);
    }

    @Test
    void testGetStudentPage() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        String username = "test";
        when(studentMapper.getStudentPage(pageNum, pageSize, username)).thenReturn(studentList);

        // 执行
        List<Student> result = studentService.getStudentPage(pageNum, pageSize, username);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(studentMapper, times(1)).getStudentPage(pageNum, pageSize, username);
    }

    @Test
    void testGetTotal() {
        // 准备
        String username = "test";
        int expectedTotal = 10;
        when(studentMapper.getTotal(username)).thenReturn(expectedTotal);

        // 执行
        int result = studentService.getTotal(username);

        // 验证
        assertEquals(expectedTotal, result);
        verify(studentMapper, times(1)).getTotal(username);
    }

    @Test
    void testGetAllTotal() {
        // 准备
        int expectedTotal = 100;
        when(studentMapper.getAllTotal()).thenReturn(expectedTotal);

        // 执行
        int result = studentService.getAllTotal();

        // 验证
        assertEquals(expectedTotal, result);
        verify(studentMapper, times(1)).getAllTotal();
    }

    @Test
    void testGetStudentPage_WithNullUsername() {
        // 准备
        Integer pageNum = 1;
        Integer pageSize = 10;
        when(studentMapper.getStudentPage(pageNum, pageSize, null)).thenReturn(studentList);

        // 执行
        List<Student> result = studentService.getStudentPage(pageNum, pageSize, null);

        // 验证
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(studentMapper, times(1)).getStudentPage(pageNum, pageSize, null);
    }

    @Test
    void testGetTotal_WithNullUsername() {
        // 准备
        int expectedTotal = 50;
        when(studentMapper.getTotal(null)).thenReturn(expectedTotal);

        // 执行
        int result = studentService.getTotal(null);

        // 验证
        assertEquals(expectedTotal, result);
        verify(studentMapper, times(1)).getTotal(null);
    }

    @Test
    void testGetTotal_WithEmptyUsername() {
        // 准备
        int expectedTotal = 50;
        when(studentMapper.getTotal("")).thenReturn(expectedTotal);

        // 执行
        int result = studentService.getTotal("");

        // 验证
        assertEquals(expectedTotal, result);
        verify(studentMapper, times(1)).getTotal("");
    }
}