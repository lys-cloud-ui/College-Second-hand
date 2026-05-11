package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Collection;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName CollectionService
 * @description
 * @date 2025/11/4 10:00
 **/
public interface CollectionService {

  //根据学生id查找数据
  List<Collection> findCollection(String Sid, String Gname);

  //查询Sid的所有数据量
  int getSidTotal(String Sid, String Gname);

  //根据学生id和商品id查找数据
  Boolean findMyCollection(String Sid,String Gid);

  //插入
  Boolean insertCollection(String Sid,String Gid);

  //删除
  Integer deleteCollection(long Sid, long Gid);
}
