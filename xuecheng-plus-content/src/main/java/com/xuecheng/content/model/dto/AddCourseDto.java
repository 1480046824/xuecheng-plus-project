package com.xuecheng.content.model.dto;

import com.xuecheng.base.valid.group.AddGroup;
import com.xuecheng.base.valid.group.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @CLassName :   AddCourseDto
 * @description : 添加课程DTO
 * @Date :  2024/5/19 19:43
 * @Created BxSmecta
 */
@Data
public class AddCourseDto {

    @NotBlank(message = "课程名称不能为空")
    private String name;

    private String users;

    private String tags;
    @NotBlank(message = "课程大分类不能为空",groups = {
            AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.ValidateSequence.Validate1.class,})
    private String mt;
    @NotBlank(message = "课程小分类不能为空",groups = {
            AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.ValidateSequence.Validate1.class})
    private String st;
    @NotBlank(message = "课程等级不能为空",groups = {
            AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.ValidateSequence.Validate1.class})
    private String grade;
    @NotBlank(message = "教育模式不能为空",groups = {
            AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.ValidateSequence.Validate1.class})
    private String teachmode;

    private String description;

    private String pic;
    @NotBlank(message = "课程收费规则不能为空")
    private String charge;

    private Float price;

    private Float originalPrice;

    private String qq;

    private String wechat;

    private String phone;

    private Integer validDays;
}
