package com.xuecheng.content.model.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;

/**
 * @CLassName :   EditCourseDto
 * @description : 修改课程信息dto
 * @Date :  2024/5/19 19:54
 * @Created BxSmecta
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EditCourseDto extends AddCourseDto {
    @NotNull(message = "课程id不能为空")
    private Long id;
}
