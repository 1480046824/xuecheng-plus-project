package com.xuecheng.auth.service;

import com.xuecheng.auth.model.XcUser;

import java.util.Map;

public interface WxAuthService {

    /**
    *   微信扫码认证，申请令牌，携带令牌查询用户信息、保存用户信息到数据库
    * @param code 授权码
    * @return com.xuecheng.auth.model.XcUser
    */
    XcUser wxAuth(String code);

    /**
     *   保存用户信息到数据库
     * @param userinfo 用户信息
     * @return com.xuecheng.auth.model.XcUser
     */
    XcUser addWxUser(Map<String, String> userInfo_map);
}
