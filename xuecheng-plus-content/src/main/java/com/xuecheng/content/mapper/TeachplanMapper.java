package com.xuecheng.content.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xuecheng.content.model.Teachplan;
import com.xuecheng.content.model.dto.TeachplanDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeachplanMapper extends BaseMapper<Teachplan> {

    int deleteByCourseIds(@Param("ids") Long[] ids);

    /**
    * @Description 查询课程计划树节点
    * @param courseId 课程id
    * @return java.util.List<com.xuecheng.content.model.dto.TeachplanDto>
    */
    List<TeachplanDto> selectTreeNodes(Long courseId);

    /**
    * @Description  添加课程计划
    * @param teachplan 课程计划
    * @return int teachplan表改变条数
    */
    int insertTeachplan(Teachplan teachplan);

    /**
    * @Description  根据id修改课程计划
    * @param teachplan
    * @return int
    */
    int updateById(Teachplan teachplan);
}
