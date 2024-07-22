package com.xuecheng.checkcode.controller;

import com.xuecheng.base.model.RestResponse;
import com.xuecheng.checkcode.model.CheckCodeParamsDto;
import com.xuecheng.checkcode.model.CheckCodeResultDto;
import com.xuecheng.checkcode.service.CheckCodeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/12
 */
@RestController
@RequestMapping("/checkcode")
public class CheckCodeController {

    @Resource(name = "PicCheckCodeService")
    private CheckCodeService picCheckCodeService;

    /**
    *  生成验证信息
    * @param checkCodeParamsDto 验证请求参数
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.checkcode.model.CheckCodeResultDto>
    */
    @PostMapping(value = "/pic")
    public RestResponse<CheckCodeResultDto>  generatePicCheckCode(CheckCodeParamsDto checkCodeParamsDto){
        return RestResponse.success(picCheckCodeService.generate(checkCodeParamsDto));
    }
    /**
    * 校验
    * @param key 验证key
	* @param code 验证码
    * @return com.xuecheng.base.model.RestResponse<java.lang.Boolean>
    */
    @PostMapping(value = "/verify")
    public RestResponse<Boolean>  verify(String key, String code){
        return RestResponse.success(picCheckCodeService.verify(key,code));
    }
}
