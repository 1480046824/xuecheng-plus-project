package com.xuecheng.base.model;

import lombok.Data;

/**
 * @CLassName :   RestResponse
 * @description :   通用结果返回类
 * * @Date :  2024/5/18 14:00
 * @Created BxSmecta
 */
@Data
public class RestResponse<T> {
    private  int  code; //相应编码 0为正常 -1为错误
    private  T result; //响应内容
    private  String msg; //响应提示信息

    /**
     * 错误信息的封装
     */
    public static <T> RestResponse<T> validfail(String msg) {
        RestResponse<T> response = new RestResponse<>();
        response.setCode(-1);
        response.setMsg(msg);
        return response;
    }
    public static <T> RestResponse<T> validfail(String msg, T result) {
        RestResponse<T> response = new RestResponse<>();
        response.setCode(-1);
        response.setMsg(msg);
        response.setResult(result);
        return response;
    }
    /**
     * 正常信息的封装
     */
    public static <T> RestResponse<T> success(T result) {
        RestResponse<T> response = new RestResponse<>();
        response.setCode(0);
        response.setResult(result);
        return response;
    }
    public static <T> RestResponse<T> success(String msg, T result) {
        RestResponse<T> response = new RestResponse<>();
        response.setCode(0);
        response.setMsg(msg);
        response.setResult(result);
        return response;
    }


}
