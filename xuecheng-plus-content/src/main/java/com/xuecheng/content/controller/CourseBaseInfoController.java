package com.xuecheng.content.controller;


import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.CourseBase;
import com.xuecheng.content.model.dto.AddCourseDto;
import com.xuecheng.content.model.dto.CourseBaseInfoDto;
import com.xuecheng.content.model.dto.EditCourseDto;
import com.xuecheng.content.model.dto.QueryCourseParamsDto;
import com.xuecheng.content.service.CourseBaseInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;

/**
 * @CLassName :   CourseBaseInfoController
 * @description : 课程基础信息接口类
 * @Date :  2024/5/18 13:25
 * @Created BxSmecta
 */
@RestController
@RequestMapping("/course")
@Slf4j
@Validated
public class CourseBaseInfoController {
    @Autowired
    private CourseBaseInfoService courseBaseInfoService;
    /**
     * TODO 分页请求参数数据校验报错400并没有被GlobalExceptionHandler捕获：在InvocableHandlerMethod#getMethodArgumentValues使用参数解析器来解析参数时报No suitable resolver
     * @Description   查询课程基础信息
     * @param pageParams  分页查询参数
     * @param queryCourseParamsDto 课程查询
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.base.model.PageResult<com.xuecheng.content.model.CourseBase>>
    */
    @PostMapping("/list")
    public RestResponse<PageResult<CourseBase>> getList(@Validated PageParams pageParams, @RequestBody(required = false) QueryCourseParamsDto queryCourseParamsDto){
//        if(pageParams.getPageNo()==null||pageParams.getPageNo()==0||pageParams.getPageSize()==null||pageParams.getPageSize()==0){
//            XueChengPlusException.cast("当前页不能为空或每页条数不能为空");
//        }
        //暂时手动编码，等待后期认证模块上线调整
        Long companyId=1232141425L;
        return RestResponse.success(courseBaseInfoService.getList(companyId,pageParams,queryCourseParamsDto));
    }
    /**
    * @Description  查询课程基础信息根据课程id
    * @param id 课程id
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.content.model.dto.CourseBaseInfoDto>
    */
    @GetMapping("/{id}")
    public RestResponse<CourseBaseInfoDto> queryCourseBaseInfo(@PathVariable Long id){
        return RestResponse.success(courseBaseInfoService.queryCourseInfo(id));
    }
    /**
    * @Description  添加课程基础信息
    * @param addCourseDto 添加课程dto
    * @return com.xuecheng.base.model.RestResponse
    */
    @PostMapping()
    public RestResponse<CourseBaseInfoDto> addCourseBaseInfo(@Validated @RequestBody AddCourseDto addCourseDto){
        Long companyId=1232141425L;
        return RestResponse.success(courseBaseInfoService.addCourseBaseInfo(companyId,addCourseDto));
    }
    /**
    * @Description  修改课程基础信息
    * @param editCourseDto 修改课程Dto
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.content.model.dto.CourseBaseInfoDto>
    */
    @PutMapping()
    public RestResponse<CourseBaseInfoDto> editCourseBaseInfo(@Validated @RequestBody EditCourseDto editCourseDto){
        Long companyId=1232141425L;
        return RestResponse.success(courseBaseInfoService.editCourseBaseInfo(companyId,editCourseDto));
    }
    /**
    * @Description  删除课程基础信息
    * @param ids 课程id
    * @return com.xuecheng.base.model.RestResponse
    */
    @DeleteMapping()
    public RestResponse removeCourseBaseInfo(@NotEmpty(message = "课程id不能为空") Long[] ids){
        Long companyId=1232141425L;
        courseBaseInfoService.removeCourseBaseInfo(companyId,ids);
        return  RestResponse.success(null);
    }


    @GetMapping("/videoModeration")
    public String videoModerationTest(Long id){
        return "true";
    }
}
