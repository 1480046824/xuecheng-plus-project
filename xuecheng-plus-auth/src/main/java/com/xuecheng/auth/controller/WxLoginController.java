package com.xuecheng.auth.controller;

import com.xuecheng.auth.model.XcUser;
import com.xuecheng.auth.service.WxAuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/8
 */
@Slf4j
@RestController
@RequestMapping("/auth")
public class WxLoginController {
    @Autowired
    WxAuthService wxAuthService;

    /**
    * 微信登陆
    * @param code 授权码
	* @param state 请求状态（用于防止CSRF攻击）
    * @return java.lang.String
    */
    @RequestMapping("/wxLogin")
    public String wxLogin(String code, String state) throws IOException {
        log.debug("微信扫码回调,code:{},state:{}", code, state);
        //远程调用微信请令牌，拿到令牌查询用户信息，将用户信息写入本项目数据库
        XcUser xcUser = wxAuthService.wxAuth(code);
        if (xcUser == null) {
            return "redirect:http://www.51xuecheng.cn/error.html";
        }
        String username = xcUser.getUsername();
        return "redirect:http://www.51xuecheng.cn/sign.html?username=" + username + "&authType=wx";
    }
}

