package com.xuecheng.checkcode.model;

import lombok.Data;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/12
 */
@Data
public class CheckCodeParamsDto {
    /**
     * 验证码类型:pic、sms、email等
     */
    private String checkCodeType;

    /**
     * 业务携带参数
     */
    private String param1;
    private String param2;
    private String param3;
}
