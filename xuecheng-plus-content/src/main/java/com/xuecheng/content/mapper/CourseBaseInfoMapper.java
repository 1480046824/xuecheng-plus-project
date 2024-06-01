package com.xuecheng.content.mapper;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.content.model.CourseBase;
import com.xuecheng.content.model.dto.QueryCourseParamsDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseBaseInfoMapper {
    /**
    * @Description  根据机构id [审核状态、课程名称、发布状态、分页]查询course_base表
    * @param companyId 机构id
	* @param pageParams 分页请求参数
	* @param queryCourseParamsDto 课程请求查询参数
    * @return java.util.List<com.xuecheng.content.model.CourseBase>
    */
    List<CourseBase> selectList(@Param("companyId")Long companyId, @Param("pageParams") PageParams pageParams,  @Param("qcp")QueryCourseParamsDto queryCourseParamsDto);

    /**
    * @Description 根据机构id [审核状态、课程名称、发布状态、分页]查询course_base表所有条数
    * @param queryCourseParamsDto  查询请求参数
    * @return long course_base表条数
    */
    long selectCount(@Param("companyId")Long companyId,@Param("qcp")QueryCourseParamsDto queryCourseParamsDto);

    /**
    * @Description  添加课程基础信息
    * @param courseBase 课程基础信息
    * @return int course_base表改变条数
    */
    int insertCourse(CourseBase courseBase);

    /**
    * @Description   根据id查询课程基础信息
    * @param id 课程id
    * @return com.xuecheng.content.model.CourseBase
    */
    CourseBase selectById(Long id);

    /**
    * @Description   根据id修改课程基础信息
    * @param courseBase 课程基础信息
    * @return int
    */
    int updateById(CourseBase courseBase);

    /**
    * @Description  根据机构id查询id
    * @param companyId 机构id
    * @return java.lang.Long[]
    */
    List<Long> selectIdByCompanyId(Long companyId);

    /**
    * @Description 批量删除课程基础信息
    * @param ids 课程ids
    * @return int
    */
    int deleteByIds(@Param("ids")Long[] ids);
}
