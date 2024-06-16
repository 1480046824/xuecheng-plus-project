package com.xuecheng.media.service.jobhandler;

import com.xuecheng.base.feign.VideoModerationService;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.media.model.MediaFiles;
import com.xuecheng.media.model.dto.EditMediaFileDto;
import com.xuecheng.media.model.dto.QueryMediaParamsDto;
import com.xuecheng.media.service.MediaFilesService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 * 任务处理类
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/5
 */
@Slf4j
@Component
@RefreshScope//开启动态刷新
public class VideoAuditTask {

    @Autowired
    private VideoModerationService videoModerationService;
    @Autowired
    private MediaFilesService mediaFileService;

    /**
     * 视频自动审核任务
     */
    @XxlJob("videoAuditJobHandler")
    public void videoAuditJobHandler() throws Exception {
        //确定cpu的核心数
        long processors = Runtime.getRuntime().availableProcessors();
        //查询待审核视频
        QueryMediaParamsDto queryMediaParamsDto = new QueryMediaParamsDto();
        queryMediaParamsDto.setAuditStatus("002003");
        PageResult<MediaFiles> pageResult = mediaFileService.queryList(null, new PageParams(0L, processors), queryMediaParamsDto);
        List<MediaFiles> mediaFiles = pageResult.getItems();
        int size = mediaFiles.size();
        if(size <= 0){
            return;
        }
        ExecutorService executorService = Executors.newFixedThreadPool(size);
        CountDownLatch countDownLatch = new CountDownLatch(size);
        mediaFiles.forEach(mediaFile -> {
            executorService.execute(() -> {
                try{
                    //幂等处理
                    if("002004".equals(mediaFile.getAuditStatus())){
                        return;
                    }
                    //自动审核视频
                    String result = videoModerationService.videoModeration(1L);
                    //更新处理结果
                    if("true".equals(result)){
                    EditMediaFileDto editMediaFileDto = new EditMediaFileDto();
                    editMediaFileDto.setAuditStatus("002004").setId(mediaFile.getId()); //自动审核成功
                    mediaFileService.editMediaFiles(editMediaFileDto);}
                    else{
                        EditMediaFileDto editMediaFileDto = new EditMediaFileDto();
                        editMediaFileDto.setAuditStatus("002005").setId(mediaFile.getId()).setAuditMind(result);//自动审核失败
                        mediaFileService.editMediaFiles(editMediaFileDto);
                    }
                }finally {
                    countDownLatch.countDown();
                }
            });
        });
        //阻塞,指定最大限制的等待时间，阻塞最多等待一定的时间后就解除阻塞
        countDownLatch.await(30, TimeUnit.MINUTES);

    }
}
