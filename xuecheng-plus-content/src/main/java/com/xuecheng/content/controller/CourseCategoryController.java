package com.xuecheng.content.controller;

import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.dto.CourseCategoryTreeDto;
import com.xuecheng.content.service.CourseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @CLassName :   CourseCategoryController
 * @description :  课程分类接口类
 * * @Date :  2024/5/22 20:30
 * @Created BxSmecta
 */
@RestController
@RequestMapping("/course-category")
public class CourseCategoryController {

    @Autowired
    private CourseCategoryService courseCategoryService;

    /**
    * @Description 查询课程分类树形结构
    * @param
    * @return com.xuecheng.base.model.RestResponse<java.util.List<com.xuecheng.content.model.dto.CourseCategoryTreeDto>>
    */
    @GetMapping("/tree-nodes")
    public RestResponse<List<CourseCategoryTreeDto>> queryTreeNode(){
        return RestResponse.success(courseCategoryService.queryTreeNode("1"));
    }
}
