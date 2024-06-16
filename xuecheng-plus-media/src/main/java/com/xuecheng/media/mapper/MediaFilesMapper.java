package com.xuecheng.media.mapper;

import com.xuecheng.media.model.MediaFiles;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 媒资信息 Mapper 接口
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
@Mapper
public interface MediaFilesMapper extends BaseMapper<MediaFiles> {

    /**
    * 查询媒资信息
	* @param pageSize
    * @return java.util.List<com.xuecheng.media.model.MediaFiles>
    */
    List<MediaFiles> selectMediaFiles(@Param("pageSize") int pageSize,@Param("auditStatus") String auditStatus);

}
