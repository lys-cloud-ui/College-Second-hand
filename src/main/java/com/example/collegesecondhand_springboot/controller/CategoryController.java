package com.example.collegesecondhand_springboot.controller;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.entity.Goods;
import com.example.collegesecondhand_springboot.entity.GoodsCategory;
import com.example.collegesecondhand_springboot.service.CategoryService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 李永盛
 * @version v1.0
 * @className CategoryController
 * @description
 * @date 2025/11/4 11:16
 **/
@RestController
@RequestMapping("/category")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  @GetMapping("/getCategory")
  public Result getCategory() {
    List<GoodsCategory> categoryList = categoryService.findAllCategory();
    return Result.success(categoryList);
  }

}
