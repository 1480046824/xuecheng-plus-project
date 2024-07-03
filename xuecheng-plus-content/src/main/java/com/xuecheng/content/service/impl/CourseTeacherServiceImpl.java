package com.xuecheng.content.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.content.mapper.CourseTeacherMapper;
import com.xuecheng.content.model.CourseTeacher;
import com.xuecheng.content.service.CourseTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @CLassName :   CourseTeacherServiceImpl
 * @description :
 * @Date :  2024/5/28 22:53
 * @Created BxSmecta
 */
@Service
@Transactional
public class CourseTeacherServiceImpl implements CourseTeacherService {
    @Autowired
    private CourseTeacherMapper courseTeacherMapper;
    @Autowired
    private CourseTeacherService courseTeacherService;

    @Override
    public PageResult<CourseTeacher> queryList(PageParams pageParams, Long courseid) {
        //设置查询条件
        LambdaQueryWrapper<CourseTeacher> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(courseid != null,CourseTeacher::getCourseId,courseid);
        //分页
        Page<CourseTeacher> ipage = new Page<CourseTeacher>(pageParams.getPageNo(),pageParams.getPageSize());
        Page<CourseTeacher> page = courseTeacherMapper.selectPage(ipage, queryWrapper);
        return new PageResult<>(page.getRecords(),page.getTotal(),page.getCurrent(),page.getSize());
    }

    @Override
    public CourseTeacher saveCourseTeacher(CourseTeacher courseTeacher) {
        if(courseTeacher.getId() == null){
            //添加师资信息
            int insert = courseTeacherMapper.insert(courseTeacher);
            if(insert<1){
                XueChengPlusException.cast("添加师资信息失败");
            }
        }else{
            //修改师资信息
            int update = courseTeacherMapper.updateById(courseTeacher);
            if(update<1){
                XueChengPlusException.cast("修改师资信息失败");
            }
        }
        return courseTeacherService.queryCourseTeacher(courseTeacher);
    }

    public CourseTeacher queryCourseTeacher(CourseTeacher courseTeacher){
        return courseTeacherMapper.selectById(courseTeacher);
    }

    public CourseTeacher queryCourseTeacherByCourseId(Long courseId){
        LambdaQueryWrapper<CourseTeacher> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CourseTeacher::getCourseId,courseId);
        return courseTeacherMapper.selectById(queryWrapper);
    }

    @Override
    public void removeCourseTeacher(Long[] ids) {
        courseTeacherMapper.deleteByIds(ids);
    }
}
