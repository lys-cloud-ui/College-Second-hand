package com.example.collegesecondhand_springboot.service.impl;

import com.example.collegesecondhand_springboot.entity.Goods;
import com.example.collegesecondhand_springboot.mapper.CollectionMapper;
import com.example.collegesecondhand_springboot.mapper.GoodsMapper;
import com.example.collegesecondhand_springboot.mapper.LeaveMapper;
import com.example.collegesecondhand_springboot.mapper.OrderMapper;
import com.example.collegesecondhand_springboot.service.GoodsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class GoodsServiceImpl implements GoodsService {
  @Autowired
  private GoodsMapper goodsMapper;

  @Autowired
  private LeaveMapper leaveMapper;

  @Autowired
  private CollectionMapper collectionMapper;

  @Autowired
  private OrderMapper orderMapper;


  //查询
  @Override
  public List<Goods> findAll() {
    return goodsMapper.findAll();
  }

  //根据sid查询数据
  @Override
  public List<Goods> getSidGoods(String Sid, String Gstatus, String Gname) {
    return goodsMapper.getSidGoods(Sid, Gstatus, Gname);
  }

  //根据id查找所有数据
  @Override
  public Goods findOne(@Param("Gid") Integer Gid) {
    return goodsMapper.findOne(Gid);
  }

  //插入
  @Override
  public Boolean insertGoods(Goods goods) {
    try {
      return goodsMapper.insertGoods(goods);
    } catch (Exception e) {
      return false;
    }
  }

  //修改商品状态
  @Override
  public Boolean updateGoodsGstatus(String Gid, String Gstatus) {
    try {
      return goodsMapper.updateGoodsGstatus(Gid, Gstatus);
    } catch (Exception e) {
      return false;

    }

  }

  //管理员修改
  @Override
  public Boolean updateGoods(Goods goods) {
    try {
      return goodsMapper.updateGoods(goods);
    } catch (Exception e) {
      log.error(e.getMessage(), e);
      return false;
    }

  }

  //学生用户修改
  @Override
  public Boolean updateStudentGoods(Goods goods) {
    try {
      return goodsMapper.updateStudentGoods(goods);
    } catch (Exception e) {
      return false;

    }

  }

  //删除
  @Override
  public Integer deleteGoods(long Gid) {
    try {
      int leaveDeleted = leaveMapper.deleteLeaveByGid(Gid);
      int collectionDeleted = collectionMapper.deleteCollectionByGid(Gid);
      int orderDeleted = orderMapper.deleteOrderByGid(Gid);
      System.out.println("删除留言记录数: " + leaveDeleted);
      System.out.println("删除学生商品数: " + collectionDeleted);
      System.out.println("删除该商品订单数: " + orderDeleted);
      return goodsMapper.deleteGoods(Gid);
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException("删除失败" + e.getMessage());
    }
  }

  //批量删除
  @Override
  public Integer deleteGoodsBatch(List<Integer> Gids) {
    try {
      int leaveDeleted = leaveMapper.deleteLeaveBatchByGid(Gids);
      int collectionDeleted = collectionMapper.deleteCollectionBatchByGid(Gids);
      int orderDeleted = orderMapper.deleteOrderBatchByGid(Gids);
      System.out.println("删除留言记录数: " + leaveDeleted);
      System.out.println("删除学生商品数: " + collectionDeleted);
      System.out.println("删除该商品订单数: " + orderDeleted);
      return goodsMapper.deleteGoodsBatch(Gids);
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException("删除失败" + e.getMessage());
    }
  }

  //学生分页查询
  @Override
  public List<Goods> getGoodsPage(Integer pageNum, Integer pageSize, String Gname) {
    return goodsMapper.getGoodsPage(pageNum, pageSize, Gname);
  }

  //查询Sid的所有数据量
  @Override
  public int getSidTotal(String Sid, String Gstatus, String Gname) {
    return goodsMapper.getSidTotal(Sid, Gstatus, Gname);
  }

  //查询所有数据量
  @Override
  public int getTotal(String Gname) {
    return goodsMapper.getTotal(Gname);
  }

  //查询商品总数
  @Override
  public int getAllTotal() {
    return goodsMapper.getAllTotal();
  }

  //管理员分页查询
  @Override
  public List<Goods> getAdminGoodsPage(Integer pageNum, Integer pageSize, String Gname) {
    return goodsMapper.getAdminGoodsPage(pageNum, pageSize, Gname);
  }

  //管理员查询所有数据量
  @Override
  public int getAdminTotal(String Gname) {
    return goodsMapper.getAdminTotal(Gname);
  }

  //  查询某个分类的所有商品
  @Override
  public List<Goods> findByCategoryId(Integer categoryId) {
    List<Goods>  goodsList = goodsMapper.findByCategoryId(categoryId);
    log.info(goodsList.toString());
    return goodsList;
  }
}
