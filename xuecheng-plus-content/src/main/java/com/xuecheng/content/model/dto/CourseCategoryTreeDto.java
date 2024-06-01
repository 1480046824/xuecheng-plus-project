package com.xuecheng.content.model.dto;

import com.xuecheng.content.model.CourseCategory;
import lombok.Data;

import java.util.List;

/**
 * @CLassName :   CourseCategoryTreeDto
 * @description : 课程分类树形结构dto类
 * @Date :  2024/5/22 20:35
 * @Created BxSmecta
 */
@Data
public class CourseCategoryTreeDto extends CourseCategory {
    List<CourseCategory> childrenTreeNodes;
}
