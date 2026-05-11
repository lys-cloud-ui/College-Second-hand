package com.example.collegesecondhand_springboot.entity;

import lombok.Data;

/**
 * @author 李永盛
 * @version v1.0
 * @className Banner
 * @description
 * @date 2025/11/11 9:45
 **/
@Data
public class Banner {

  private Integer Bid;
  private String title;
  private String imageUrl;
  private Integer status;
}
