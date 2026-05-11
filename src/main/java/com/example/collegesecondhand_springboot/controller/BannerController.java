package com.example.collegesecondhand_springboot.controller;

import com.example.collegesecondhand_springboot.common.Constants;
import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.entity.Banner;
import com.example.collegesecondhand_springboot.entity.Goods;
import com.example.collegesecondhand_springboot.exception.ServiceException;
import com.example.collegesecondhand_springboot.service.BannerService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 李永盛
 * @version v1.0
 * @className BannerController
 * @description
 * @date 2025/11/11 9:44
 **/
@RestController
@RequestMapping("/banner")
public class BannerController {

  @Autowired
  private BannerService bannerService;

  @GetMapping("/getBanner")
  public Map<String, Object> getBanner() {
    Map<String, Object> res = new HashMap<>();
    List<Banner> data = bannerService.getAllBanner();
    Integer total = bannerService.getAllTotal();
    res.put("data", data);
    res.put("total", total);
    return res;
  }

  @GetMapping("/getBannerByAdmin")
  public Map<String, Object> getAllBannerByAdmin() {
    Map<String, Object> res = new HashMap<>();
    List<Banner> data = bannerService.getAllBannerByAdmin();
    Integer total = bannerService.getAllTotal();
    res.put("data", data);
    res.put("total", total);
    return res;
  }

  @PostMapping("/insertBanner")
  public Result addGoods(@RequestBody Banner banner) {

    if (bannerService.insertBanner(banner)) {
      return Result.success("banner添加成功");
    } else {
      throw new ServiceException(Constants.CODE_600, "后台异常");//自定义异常
    }
  }

  @DeleteMapping("/deleteBanner/{Bid}")
  public Result deleteBanner(@PathVariable("Bid") Long Bid) {
    Integer status = bannerService.deleteBanner(Bid);
    if (status == 1) {
      return Result.success("删除成功");
    } else {
      return Result.error();
    }
  }

  @PostMapping("/updateBanner")
  public Result updateBannerStatus(@RequestParam("Bid") String Bid,@RequestParam("status") String status) {

    if(bannerService.updateBannerStatus(Bid,status))
    {
      return Result.success("修改成功");
    }
    else
    {
      throw new ServiceException(Constants.CODE_600, "后台异常");//自定义异常
    }
  }
}
