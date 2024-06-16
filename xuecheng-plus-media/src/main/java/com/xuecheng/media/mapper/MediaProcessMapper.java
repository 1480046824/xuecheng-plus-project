package com.xuecheng.media.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xuecheng.media.model.MediaProcess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
@Mapper
public interface MediaProcessMapper extends BaseMapper<MediaProcess> {

    /**
    *   查询待处理视频
    * @param shardIndex 分片序号
	* @param shardTotal 分片总数
	* @param count 分页条数
    * @return java.util.List<com.xuecheng.media.model.MediaProcess>
    */
    List<MediaProcess> selectMediaProcess(@Param("shardIndex") int shardIndex,@Param("shardTotal") int shardTotal, @Param("count") int count);

    /**
    * 开启任务
    * @param id
    * @return int
    */
    @Update("update media_process set status = '4' where (status = '1' or status = '3')  and fail_count < 3 and id=#{id} ")
    int startTask(long id);

    /**
    *  查询超过执行期限的任务并将其状态更新为“失败”
    * @param
    * @return int
    */
    @Update("update `media_process` set `status` = '3',`errormsg`='未知异常:任务处理超时',`fail_count`=fail_count + 1 where `status` = '4' and `create_date` < NOW() -  INTERVAL '30' MINUTE and `fail_count` < 3;")
    int updateTimeoutTasks();

}
