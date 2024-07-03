package com.xuecheng.search.controller;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.RestResponse;
import com.xuecheng.search.model.dto.SearchCourseParamDto;
import com.xuecheng.search.model.dto.SearchPageResultDto;
import com.xuecheng.search.model.pojo.CourseIndex;
import com.xuecheng.search.service.CourseSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  课程搜索接口
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/2
 */
@RestController
@RequestMapping("/course")
public class CourseSearchController {
    @Autowired
    CourseSearchService courseSearchService;

    /**
    *  课程搜索列表
    * @param pageParams
	* @param searchCourseParamDto
    * @return com.xuecheng.search.model.dto.SearchPageResultDto<com.xuecheng.search.model.pojo.CourseIndex>
    */
    @GetMapping("/list")
    public RestResponse<SearchPageResultDto<CourseIndex>> list(PageParams pageParams, SearchCourseParamDto searchCourseParamDto){
        return RestResponse.success(courseSearchService.queryCoursePubIndex(pageParams,searchCourseParamDto));

    }
}
