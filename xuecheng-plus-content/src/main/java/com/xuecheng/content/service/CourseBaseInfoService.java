package com.xuecheng.content.service;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.content.model.CourseBase;
import com.xuecheng.content.model.dto.AddCourseDto;
import com.xuecheng.content.model.dto.CourseBaseInfoDto;
import com.xuecheng.content.model.dto.EditCourseDto;
import com.xuecheng.content.model.dto.QueryCourseParamsDto;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * @CLassName :   CourseBaseInfoService
 * @description :
 * @Date :  2024/5/19 20:20
 * @Created BxSmecta
 */
public interface CourseBaseInfoService {
    /**
     * <p>查询课程基础信息</p>
     * @param pageParams  分页查询参数
     * @param queryCourseParamsDto 课程查询
    * @return com.xuecheng.base.model.PageResult<com.xuecheng.content.model.CourseBase>
    */
    PageResult<CourseBase> getList(Long companyId,PageParams pageParams,QueryCourseParamsDto queryCourseParamsDto);
    /**
     * @Description   添加课程基础信息
     * @param addCourseDto 添加课程dto
    * @return com.xuecheng.content.model.dto.CourseBaseInfoDto
    */
    @PostMapping("/add")
   CourseBaseInfoDto addCourseBaseInfo(Long companyId, AddCourseDto addCourseDto);

    /**
     * @Description  修改课程基础信息
     * @param editCourseDto 修改课程Dto
    * @return com.xuecheng.content.model.dto.CourseBaseInfoDto
    */
   CourseBaseInfoDto editCourseBaseInfo(Long companyId,EditCourseDto editCourseDto);

    /**
     * @Description  删除课程基础信息
     * @param ids 课程id
    * @return void
    */
    void removeCourseBaseInfo(Long companyId,Long[] ids);
    /**
    * @Description  查询课程信息(基础信息+营销信息)
    * @param id 课程id
    * @return com.xuecheng.content.model.dto.CourseBaseInfoDto
    */
    CourseBaseInfoDto queryCourseInfo(Long id);

    /**
    * 保存审核状态
    * @param courseId 课程id
 	* @param auditStatus 审核状态
	* @param errorMsg 错误消息
    * @return void
    */
    void saveAuditStatus(Long courseId, String auditStatus, String errorMsg);
}
