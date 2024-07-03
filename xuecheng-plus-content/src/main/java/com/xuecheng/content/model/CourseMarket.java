package com.xuecheng.content.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @CLassName :   CourseMarket
 * @description : 课程营销信息
 * @Date :  2024/5/20 17:29
 * @Created BxSmecta
 */
@Data
@Accessors(chain = true)
public class CourseMarket implements Serializable {
    /**
     * 主键，课程id
     */
    private Long id;

    /**
     * 收费规则，对应数据字典
     */
    private String charge;

    /**
     * 现价
     */
    private Float price;

    /**
     * 原价
     */
    private Float originalPrice;

    /**
     * 咨询qq
     */
    private String qq;

    /**
     * 微信
     */
    private String wechat;

    /**
     * 电话
     */
    private String phone;

    /**
     * 有效期天数
     */
    private Integer validDays;
}
