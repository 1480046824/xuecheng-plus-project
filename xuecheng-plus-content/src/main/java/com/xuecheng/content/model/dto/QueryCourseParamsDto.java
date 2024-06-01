package com.xuecheng.content.model.dto;

import lombok.Data;

/**
 * @CLassName :   QueryCourseParamsDto
 * @description : 查询课程参数dto
 * @Date :  2024/5/19 19:30
 * @Created BxSmecta
 */
@Data
public class QueryCourseParamsDto {
    //审核状态
    private String auditStatus;
    //课程名称
    private String courseName;
    //发布状态
    private String publishStatus;
}
