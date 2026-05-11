package com.example.collegesecondhand_springboot.service.impl;

import com.example.collegesecondhand_springboot.entity.Banner;
import com.example.collegesecondhand_springboot.exception.ServiceException;
import com.example.collegesecondhand_springboot.mapper.BannerMapper;
import com.example.collegesecondhand_springboot.service.BannerService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

/**
 * @author 李永盛
 * @version v1.0
 * @className BannerServiceImpl
 * @description
 * @date 2025/11/11 10:04
 **/
@Slf4j
@Service
public class BannerServiceImpl implements BannerService {

  @Autowired
  private BannerMapper bannerMapper;

  @Override
  public List<Banner> getAllBanner() {
    return bannerMapper.getAllBanner();
  }

  @Override
  public List<Banner> getAllBannerByAdmin() {
    return bannerMapper.getAllBannerByAdmin();
  }

  @Override
  public Integer getAllTotal() {
    return bannerMapper.getAllTotal();
  }

  @Override
  public boolean insertBanner(Banner banner) {
    try {
      return bannerMapper.insertBanner(banner);
    } catch (DataAccessException e) {
      // 1. 记录详细的错误日志，方便排查
      log.error("插入Banner失败，banner信息：{}", banner, e);
      // 2. 抛出一个自定义的、对调用方友好的业务异常
      throw new ServiceException("600", "创建横幅失败，请稍后重试");
    }
  }

  @Override
  public Integer deleteBanner(Long Bid) {
    try {
      return bannerMapper.deleteBanner(Bid);
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException("删除失败" + e.getMessage());
    }
  }

  @Override
  public boolean updateBannerStatus(String Bid, String status) {
    try {
      return bannerMapper.updateBannerStatus(Bid, status);
    } catch (DataAccessException e) {
      // 1. 记录详细的错误日志，方便排查
      log.error("插入Banner失败，banner信息：{}", e);
      // 2. 抛出一个自定义的、对调用方友好的业务异常
      throw new ServiceException("600", "创建横幅失败，请稍后重试");
    }
  }
}
