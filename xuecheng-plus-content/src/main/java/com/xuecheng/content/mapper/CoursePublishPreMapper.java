package com.xuecheng.content.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xuecheng.content.model.CoursePublishPre;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CoursePublishPreMapper extends BaseMapper<CoursePublishPre> {

    /**
    *   查询待处理课程审核信息
    * @param shardIndex
	* @param shardTotal
	* @param count
	* @param status
    * @return java.util.List<com.xuecheng.content.model.CoursePublishPre>
    */
    List<CoursePublishPre> selectList(@Param("shardIndex") int shardIndex,@Param("shardTotal") int shardTotal,@Param("count") int count, @Param("status") String status);
}
