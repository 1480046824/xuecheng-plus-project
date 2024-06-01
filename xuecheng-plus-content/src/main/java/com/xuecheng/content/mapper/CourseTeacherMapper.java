package com.xuecheng.content.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xuecheng.content.model.CourseTeacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CourseTeacherMapper extends BaseMapper<CourseTeacher> {

    /**
    * @Description 根据课程id批量删除师资信息
    * @param courseIds 课程id
    * @return int course_teacher表改变条数
    */
    int deleteByCourseIds(@Param("ids") Long[] courseIds);

    /**
    * @Description    根据id批量删除师资信息
     * @param ids 师资信息id
    * @return int course_teacher表改变条数
    */
    int deleteByIds(@Param("ids") Long[] ids);
}
