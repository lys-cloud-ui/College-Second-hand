package com.example.collegesecondhand_springboot.service.impl;

import com.example.collegesecondhand_springboot.entity.GoodsCategory;
import com.example.collegesecondhand_springboot.mapper.CategoryMapper;
import com.example.collegesecondhand_springboot.service.CategoryService;
import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName CategoryService
 * @description
 * @date 2025/11/4 11:24
 **/
@Service
public class CategoryServiceImpl implements CategoryService {
  private static final Logger logger = LoggerFactory.getLogger(CategoryServiceImpl.class);

  @Autowired
  private CategoryMapper categoryMapper;


  @Override
  public List<GoodsCategory> findAllCategory(){
    return categoryMapper.findAll();
  };
}
