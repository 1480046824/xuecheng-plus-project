package com.xuecheng.content.model.dto;

import com.xuecheng.content.model.CourseBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @CLassName :   CourseBaseInfoDto
 * @description : 课程基础信息dto
 * @Date :  2024/5/19 19:53
 * @Created BxSmecta
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CourseBaseInfoDto  extends CourseBase {
    /**
     * 收费规则，对应数据字典
     */
    private String charge;

    /**
     * 价格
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

    /**
     * 大分类名称
     */
    private String mtName;

    /**
     * 小分类名称
     */
    private String stName;
}
