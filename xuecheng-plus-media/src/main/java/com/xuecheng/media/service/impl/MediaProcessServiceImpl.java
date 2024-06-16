package com.xuecheng.media.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xuecheng.media.mapper.MediaFilesMapper;
import com.xuecheng.media.mapper.MediaProcessHistoryMapper;
import com.xuecheng.media.mapper.MediaProcessMapper;
import com.xuecheng.media.model.MediaFiles;
import com.xuecheng.media.model.MediaProcess;
import com.xuecheng.media.model.MediaProcessHistory;
import com.xuecheng.media.service.MediaProcessService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
@Service
@Transactional
public class MediaProcessServiceImpl extends ServiceImpl<MediaProcessMapper, MediaProcess> implements MediaProcessService {

    @Autowired
    private MediaProcessMapper mediaProcessMapper;
    @Autowired
    private MediaFilesMapper mediaFilesMapper;
    @Autowired
    private MediaProcessHistoryMapper mediaProcessHistoryMapper;

    @Override
    public List<MediaProcess> getMediaProcessList(int shardIndex, int shardTotal, int processors) {
        return mediaProcessMapper.selectMediaProcess(shardIndex,shardTotal,processors);
    }

    @Override
    public boolean startTask(long taskId){
        return mediaProcessMapper.startTask(taskId) > 0;
    }

    @Override
    public void saveProcessFinishStatus(Long taskId, String status, String fileId, String url, String errorMsg) {
        //要更新的任务
        MediaProcess mediaProcess = mediaProcessMapper.selectById(taskId);
        if(mediaProcess == null){
            return ;
        }
        if("3".equals(status)) {
            //任务执行失败
            mediaProcess.setFailCount(mediaProcess.getFailCount()+1)
                    .setStatus(status)
                    .setErrormsg(errorMsg);
            mediaProcessMapper.updateById(mediaProcess);
            return;
        }
        //任务执行成功
        //更新媒资信息
        MediaFiles mediaFiles = new MediaFiles();
        mediaFiles.setId(fileId).setUrl(url);
        mediaFilesMapper.updateById(mediaFiles);
        //将MediaProcess表记录插入到MediaProcessHistory表
        mediaProcess.setUrl(url)
                .setStatus(status)
                .setFinishDate(LocalDateTime.now());
        MediaProcessHistory mediaProcessHistory = new MediaProcessHistory();
        BeanUtils.copyProperties(mediaProcess,mediaProcessHistory);
        mediaProcessHistoryMapper.insert(mediaProcessHistory);
        //从MediaProcess删除当前任务
        mediaProcessMapper.deleteById(taskId);
    }

    @Override
    public boolean editTimeoutTasks() {
        return mediaProcessMapper.updateTimeoutTasks() > 0;
    }
}
