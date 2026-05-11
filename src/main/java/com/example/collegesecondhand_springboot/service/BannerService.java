package com.example.collegesecondhand_springboot.service;

import com.example.collegesecondhand_springboot.entity.Banner;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * @author 李永盛
 * @version v1.0
 * @interfaceName BannerService
 * @description
 * @date 2025/11/11 10:03
 **/

public interface BannerService {

  List<Banner> getAllBanner();

  List<Banner> getAllBannerByAdmin();

  Integer getAllTotal();

  boolean insertBanner(Banner banner);

  Integer deleteBanner(Long Bid);

  boolean updateBannerStatus(String Bid,String status);
}
