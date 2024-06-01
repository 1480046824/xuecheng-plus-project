package com.xuecheng.content.controller;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.CourseTeacher;
import com.xuecheng.content.service.CourseTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;

/**
 * @CLassName :   CourseTeacherController
 * @description :师资信息接口类
 * @Date :  2024/5/28 22:15
 * @Created BxSmecta
 */
@RestController
@RequestMapping("/course-teacher")
@Validated
public class CourseTeacherController {
    @Autowired
    private CourseTeacherService courseTeacherService;

    /**
    * @Description  [根据课程id]分页展示师资信息
    * @param pageParams 分页请求参数
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.base.model.PageResult<com.xuecheng.content.model.CourseTeacher>>
    */
    @GetMapping("/list")
    public RestResponse<PageResult<CourseTeacher>> queryList(@Validated PageParams pageParams, @RequestParam(required = false) Long courseid){
        return RestResponse.success(courseTeacherService.queryList(pageParams,courseid));
    }

    /**
    * @Description  添加/修改师资信息
    * @param courseTeacher
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.content.model.CourseTeacher>
    */
    @PostMapping()
    public RestResponse<CourseTeacher> saveCourseTeacher(@RequestBody CourseTeacher courseTeacher){
        return RestResponse.success(courseTeacherService.saveCourseTeacher(courseTeacher));
    }

    /**
    * @Description  根据id删除师资信息
    * @param ids 师资id
    * @return com.xuecheng.base.model.RestResponse
    */
    @DeleteMapping()
    public RestResponse removeCourseTeacher(@NotEmpty(message = "师资id不能为空")Long[] ids){
        courseTeacherService.removeCourseTeacher(ids);
        return RestResponse.success(null);
    }

}
