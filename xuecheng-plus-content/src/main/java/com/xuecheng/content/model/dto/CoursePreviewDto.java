package com.xuecheng.content.model.dto;

import com.xuecheng.content.model.CourseTeacher;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * <p>
 *  课程预览模型类
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/17
 */
@Data
@Accessors(chain = true)
public class CoursePreviewDto {
    //课程基本信息，营销信息
    private CourseBaseInfoDto courseBase;

    //课程计划信息
    private List<TeachplanDto> teachplans;

    //课程师资信息...
    private CourseTeacher courseTeacher;
}
