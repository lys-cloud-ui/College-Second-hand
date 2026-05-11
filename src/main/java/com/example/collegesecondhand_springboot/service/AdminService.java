package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Admin;
import com.example.collegesecondhand_springboot.mapper.AdminMapper;
import com.example.collegesecondhand_springboot.service.impl.AdminServiceImpl;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface AdminService {
//    @Autowired
//    private AdminMapper adminMapper;

  //登录
  Admin login(String Ausername, String Apassword);

  //注册
  Boolean registerAdmin(String Ausername, String Apassword);

  //查询
  List<Admin> findAll();

  //根据用户名查找ID
  String findId(String Ausername);

  //根据id查找所有数据
  Admin findOne(Integer Aid);

  //插入
  Boolean insertAdmin(Admin admin);

  //修改
  Boolean updateAdmin(Admin admin);

  //修改个人密码
  Boolean updatePassword(Integer Aid, String Apassword, String Anewpassword);

  //删除
  Integer deleteAdmin(long Aid);

  //批量删除
  Integer deleteAdminBatch(List<Integer> Aids);

  //分页查询
  List<Admin> getAdminPage(Integer pageNum, Integer pageSize, String Ausername);

  //查询所有数据量
  int getTotal(String Ausername);

  //查询管理员总数
  int getAllTotal();
}
