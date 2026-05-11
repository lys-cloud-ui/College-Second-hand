package com.example.collegesecondhand_springboot.config;

import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author 李永盛
 * @version v1.0
 * @className AppConfigManager
 * @description
 * @date 2025/11/14 9:19
 **/
@Component
public class AppConfigManager {
  // 1. 单例实例（Spring管理的单例Bean）
  private static AppConfigManager instance;

  // 2. 配置属性（从配置文件读取）
  @Value("${tencent.cos.secret-id}")
  private String cosSecretId;

  @Value("${tencent.cos.secret-key}")
  private String cosSecretKey;

  @Value("${tencent.cos.bucket-name}")
  private String cosBucketName;



  @Value("${tencent.cos.root-src}")
  private String cosRootSrc;

  @Value("${tencent.cos.region}")
  private String cosRegion;


  // 3. 私有构造方法
  private AppConfigManager() {
    // 构造方法私有化，防止外部实例化
  }

  // 4. 静态获取实例方法（双重检查锁实现线程安全）
  public static AppConfigManager getInstance() {
    if (instance == null) {
      synchronized (AppConfigManager.class) {
        if (instance == null) {
          instance = new AppConfigManager();
        }
      }
    }
    return instance;
  }

  // 5. Spring初始化后设置静态实例
  @PostConstruct
  public void init() {
    instance = this;
  }

  // 6. 获取配置的方法
  public String getCosSecretId() {
    return cosSecretId;
  }

  public String getCosSecretKey() {
    return cosSecretKey;
  }

  public String getCosBucketName() {
    return cosBucketName;
  }

  public String getCosRegion() {
    return cosRegion;
  }

  public String getCosRootSrc() {
    return cosRootSrc;
  }

  // 7. 验证配置完整性
  public void validateConfig() {
    if (cosSecretId == null || cosSecretId.trim().isEmpty()) {
      throw new IllegalStateException("腾讯云COS SecretId未配置");
    }
    if (cosSecretKey == null || cosSecretKey.trim().isEmpty()) {
      throw new IllegalStateException("腾讯云COS SecretKey未配置");
    }
    // 其他配置验证...
  }
}
