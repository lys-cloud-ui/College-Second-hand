package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Leave;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName LeaveService
 * @description
 * @date 2025/11/4 10:03
 **/
public interface LeaveService {

  //插入
  Boolean insertLeave(String Sid,String Gid, String Lmessage);

  //删除
  Integer deleteLeave(long Lid, long Sid);

  //根据Gid查询数据
  List<Leave> getLeavePage(Integer pageNum, Integer pageSize, String Gid);

  //查询Gid的所有数据量
  int getGidTotal(String Gid);

  //根据Sid查询数据
  List<Leave> getLeavePageSid(Integer pageNum, Integer pageSize, String Sid);

  //查询Gid的所有数据量
  int getSidTotal(String Sid);
}
