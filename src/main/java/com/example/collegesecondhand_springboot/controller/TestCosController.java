package com.example.collegesecondhand_springboot.controller;

import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.utils.TencentCOSUtil;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author 李永盛
 * @version v1.0
 * @className TestCosController
 * @description
 * @date 2025/10/30 15:31
 **/
@RestController
@RequestMapping("/test")
public class TestCosController {
  @Autowired
  private TencentCOSUtil tencentCOSUtil;

  @PostMapping("/upload")
  public Result upload(MultipartFile image) {
//    log.info("正在上传，文件名{}", image.getOriginalFilename());
    String url = tencentCOSUtil.upLoadFile(image);
//    log.info("文件的Url：{}", url);

    return Result.success(url);
  }
//  @RequestMapping("/getImg")
//  public Result getUrl(@RequestBody Map<String, String> imgName){
//    String key = imgName.get("imgName");
//    String url = tencentCOSUtil.getFileUrl("img/"+key);
//    return Result.success(url);
//  }
}
