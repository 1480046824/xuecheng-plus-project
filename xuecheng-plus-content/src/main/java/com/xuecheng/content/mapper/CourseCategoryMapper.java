package com.xuecheng.content.mapper;

import com.xuecheng.content.model.CourseCategory;
import com.xuecheng.content.model.dto.CourseCategoryTreeDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CourseCategoryMapper {
    /**
    * @Description 根据id查询课程分类
    * @param id 课程分类id
    * @return com.xuecheng.content.model.CourseCategory
    */
    CourseCategory selectById(String id);

    /**
    * @Description  查询课程分类树形结构
    * @param rootNodeId 跟节点id
    * @return java.util.List<com.xuecheng.content.model.dto.CourseCategoryTreeDto>
    */
    List<CourseCategoryTreeDto> selectTreeNodes(String rootNodeId);
}
