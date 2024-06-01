package com.xuecheng.content.service;

import com.xuecheng.content.model.dto.CourseCategoryTreeDto;

import java.util.List;

public interface CourseCategoryService {

    /**
    * @Description  查询课程分类树形结构
     * @param rootNodeId 根节点id
    * @return java.util.List<com.xuecheng.content.model.dto.CourseCategoryTreeDto>
    *
     **/
    List<CourseCategoryTreeDto> queryTreeNode(String rootNodeId);
}
