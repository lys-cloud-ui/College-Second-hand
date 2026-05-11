package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Student;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName StudentService
 * @description
 * @date 2025/11/4 10:04
 **/
public interface StudentService {

  //登录
  Student login(String Susername, String Spassword);

  //注册
  Boolean registerStudent(String Susername, String Spassword);

  //查询
  List<Student> findAll();

  //根据用户名查找ID
  String findId(String Susername);

  //根据id查找所有数据
  Student findOne(Integer Sid);

  //插入
  Boolean insertStudent(Student student);

  //修改
  Boolean updateStudent(Student student);

  //修改个人密码
  Boolean updatePassword(Integer Sid, String Spassword, String Snewpassword);

  //删除
  Integer deleteStudent(long Sid);

  //批量删除
  Integer deleteStudentBatch(List<Integer> Sids);

  //分页查询
  List<Student> getStudentPage(Integer pageNum, Integer pageSize, String Susername);

  //查询所有数据量
  int getTotal(String Susername);

  //查询学生总数
  int getAllTotal();
}
