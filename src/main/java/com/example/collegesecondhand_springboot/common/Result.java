package com.example.collegesecondhand_springboot.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Configuration
public class Result {

    private String code;
    private String msg;
    private Object data;

    public static Result success(String msg) {
        return new Result(Constants.CODE_200, msg, null);
    }

    public static Result success(Object data) {
        return new Result(Constants.CODE_200, "", data);
    }

    public static Result success(Object data,String msg) {
        return new Result(Constants.CODE_200, msg, data);
    }

    public static Result error(String code, String msg) {
        return new Result(code, msg, null);
    }

    public static Result error(String msg) {
        return new Result(Constants.CODE_500, msg, null);
    }

    public static Result error() {
        return new Result(Constants.CODE_500, "系统错误", null);
    }

    /**
     * 判断操作是否成功
     * @return true=成功, false=失败
     */
    public boolean isSuccess() {
        return Constants.CODE_200.equals(this.code);
    }

}
