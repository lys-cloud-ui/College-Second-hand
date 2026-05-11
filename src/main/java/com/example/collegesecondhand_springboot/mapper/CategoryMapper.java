package com.example.collegesecondhand_springboot.mapper;

import com.example.collegesecondhand_springboot.entity.GoodsCategory;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName CategoryMapper
 * @description
 * @date 2025/11/4 11:17
 **/
@Mapper
public interface CategoryMapper {
  @Select("SELECT * FROM goods_category")
  List<GoodsCategory> findAll();
}
