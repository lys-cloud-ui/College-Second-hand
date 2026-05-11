package com.example.collegesecondhand_springboot.controller;

import com.example.collegesecondhand_springboot.common.Constants;
import com.example.collegesecondhand_springboot.common.Result;
import com.example.collegesecondhand_springboot.exception.ServiceException;
import java.util.concurrent.Callable;

/**
 * @author 李永盛
 * @version v1.0
 * @className BaseController
 * @description
 * @date 2025/11/13 14:30
 **/
// 控制器模板基类
public abstract class BaseController<T> {

  // 模板方法
  public final Result executeApi(Callable<T> businessLogic, String successMsg) {
    try {
      // 前置处理：参数验证、权限检查等
      preProcess();

      // 执行业务逻辑
      T result = businessLogic.call();

      // 后置处理：日志记录、数据包装等
      return postProcess(result, successMsg);

    } catch (ServiceException e) {
      return Result.error(e.getCode(), e.getMessage());
    } catch (Exception e) {
      return Result.error(Constants.CODE_500, "系统异常");
    }
  }

  protected void preProcess() {
    // 公共前置处理
  }

  protected Result postProcess(T result, String successMsg) {
    // 公共后置处理
    String resultString = (result != null) ? result.toString() : null;
    return Result.success(successMsg, resultString);
  }
}