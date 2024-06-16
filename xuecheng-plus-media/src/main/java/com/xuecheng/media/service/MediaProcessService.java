package com.xuecheng.media.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xuecheng.media.model.MediaProcess;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
public interface MediaProcessService extends IService<MediaProcess> {

    /**
    *   查询待处理视频
    * @param shardIndex 分片序号
	* @param shardTotal 分片总数
	* @param processors cpu核心数
    * @return java.util.List<com.xuecheng.media.model.MediaProcess>
    */
    List<MediaProcess> getMediaProcessList(int shardIndex, int shardTotal, int processors);

    /**
    *  开启任务
    * @param taskId 任务id
    * @return boolean
    */
    boolean startTask(long taskId);

    /**
    * 保存任务处理结果
    * @param taskId 任务id
	* @param status 状态
	* @param fileId 文件id
	* @param url    文件访问路径
	* @param errorMsg 错误消息
    * @return boolean
    */
    void saveProcessFinishStatus(Long taskId, String status, String fileId, String url, String errorMsg);

    /**
    *   查询超过执行期限的任务并将其状态更新为“失败”
    * @return boolean
    */
    boolean editTimeoutTasks();
}
