package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Goods;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName GoodsService
 * @description
 * @date 2025/11/4 10:02
 **/
public interface GoodsService {

  //查询
  List<Goods> findAll();

  //根据sid查询数据
  List<Goods> getSidGoods(String Sid, String Gstatus, String Gname);

  //根据id查找所有数据
  Goods findOne(Integer Gid);

  //插入
  Boolean insertGoods(Goods goods);

  //修改商品状态
  Boolean updateGoodsGstatus(String Gid, String Gstatus);

  //管理员修改
  Boolean updateGoods(Goods goods);

  //学生用户修改
  Boolean updateStudentGoods(Goods goods);

  //删除
  Integer deleteGoods(long Gid);

  //批量删除
  Integer deleteGoodsBatch(List<Integer> Gids);

  //学生分页查询
  List<Goods> getGoodsPage(Integer pageNum, Integer pageSize, String Gname);

  //查询Sid的所有数据量
  int getSidTotal(String Sid, String Gstatus, String Gname);

  //查询所有数据量
  int getTotal(String Gname);

  //查询商品总数
  int getAllTotal();

  //管理员分页查询
  List<Goods> getAdminGoodsPage(Integer pageNum, Integer pageSize, String Gname);

  //管理员查询所有数据量
  int getAdminTotal(String Gname);

  //查询某个分类的所有商品
  List<Goods> findByCategoryId(Integer categoryId);
}
