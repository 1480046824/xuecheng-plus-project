package com.xuecheng.content.service;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.content.model.CourseTeacher;

public interface CourseTeacherService {

    PageResult<CourseTeacher> queryList(PageParams pageParams, Long courseid);

    CourseTeacher saveCourseTeacher(CourseTeacher courseTeacher);

    void removeCourseTeacher(Long[] ids);

    CourseTeacher queryCourseTeacher(CourseTeacher courseTeacher);

    CourseTeacher queryCourseTeacherByCourseId(Long courseId);
}
