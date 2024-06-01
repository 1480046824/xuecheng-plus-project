package com.xuecheng.content.mapper;

import com.xuecheng.content.model.CourseMarket;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CourseMarketMapper {

    /**
    * @Description 根据id查询课程营销信息
    * @param id
    * @return com.xuecheng.content.model.CourseMarket
    */
    CourseMarket selectById(Long id);

    /**
    * @Description  添加课程营销信息
    * @param courseMarket
    * @return int
    */
    int insertCourseMarket(CourseMarket courseMarket);

    /**
    * @Description   根据id修改课程营销信息
    * @param courseMarket1
    * @return int
    */
    int updateById(CourseMarket courseMarket1);
    /**
     * @Description 批量删除课程营销信息
     * @param ids 课程ids
     * @return int
     */
    int deleteByIds(@Param("ids") Long[] ids);

}
