package com.xuecheng.content.controller;

import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.dto.CoursePreviewDto;
import com.xuecheng.content.service.CoursePublishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

/**
 * <p>
 *     课程发布接口类
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/17
 */

@Controller
public class CoursePublishController {

    @Autowired
    private CoursePublishService coursePublishService;
    
    /**
    * 课程预览
    * @param courseId 课程id
    * @return org.springframework.web.servlet.ModelAndView
    */
    @GetMapping("/coursepreview/{courseId}")
    public ModelAndView preview(@PathVariable("courseId") Long courseId) {

        ModelAndView modelAndView = new ModelAndView();
        //查询课程的信息作为模型数据
        CoursePreviewDto coursePreviewInfo = coursePublishService.getCoursePreviewInfo(courseId);
        //指定模型
        modelAndView.addObject("model", coursePreviewInfo);
        //指定模板
        modelAndView.setViewName("course_template");//根据视图名称加.ftl找到模板
        return modelAndView;
    }

    /**
    * 课程审核
    * @param courseId
    * @return void
    */
    @ResponseBody
    @PostMapping("/courseaudit/commit/{courseId}")
    public RestResponse commitAudit(@PathVariable("courseId") Long courseId) {
        Long companyId = 1232141425L;
        coursePublishService.commitAudit(companyId, courseId);
        return RestResponse.success(null);
    }

    /**
    * 课程发布
    * @param courseId
    * @return void
    */
    @ResponseBody
    @PostMapping ("/coursepublish/{courseId}")
    public RestResponse coursepublish(@PathVariable("courseId") Long courseId){
        Long companyId = 1232141425L;
        coursePublishService.publish(companyId,courseId);
        return RestResponse.success(null);
    }
}
