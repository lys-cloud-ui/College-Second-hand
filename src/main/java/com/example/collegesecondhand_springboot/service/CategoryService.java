package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.GoodsCategory;
import java.util.List;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName CategoryService
 * @description
 * @date 2025/11/4 11:26
 **/
public interface CategoryService {

  //查询
  List<GoodsCategory> findAllCategory();
}
