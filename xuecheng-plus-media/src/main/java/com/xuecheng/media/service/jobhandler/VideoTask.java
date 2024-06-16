package com.xuecheng.media.service.jobhandler;

import com.xuecheng.base.utils.Mp4VideoUtil;
import com.xuecheng.media.model.MediaProcess;
import com.xuecheng.media.service.MediaProcessService;
import com.xuecheng.media.service.impl.MediaFilesServiceImpl;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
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
public class VideoTask {

    @Autowired
    private MediaProcessService mediaFileProcessService;
    @Autowired
    private MediaFilesServiceImpl mediaFileService;
    //ffmpeg的路径
    @Value("${videoprocess.ffmpegpath}")
    private String ffmpegpath;

    /**
     * 视频处理任务
     */
    @XxlJob("videoJobHandler")
    public void videoJobHandler() throws Exception {
        // 分片参
        int shardIndex = XxlJobHelper.getShardIndex();//执行器的序号，从0开始
        int shardTotal = XxlJobHelper.getShardTotal();//执行器总数
        //确定cpu的核心数
        int processors = Runtime.getRuntime().availableProcessors();
        //查询待处理视频
        List<MediaProcess> mediaProcessList = mediaFileProcessService.getMediaProcessList(shardIndex, shardTotal, processors);
        //视频转码
        int size = mediaProcessList.size();
        log.debug("取到视频处理任务数:" + size);
        if (size <= 0) {
            return;
        }
        ExecutorService executorService = Executors.newFixedThreadPool(size);
        CountDownLatch countDownLatch = new CountDownLatch(size);
        mediaProcessList.forEach(mediaProcess -> {
            //将任务加入线程池
            executorService.execute(() -> {
                try {
                    //保证幂等性和实现分布式锁
                    Long taskId = mediaProcess.getId();
                    String fileId = mediaProcess.getFileId();
                    String bucket = mediaProcess.getBucket();
                    String filePath = mediaProcess.getFilePath();
                    if (!mediaFileProcessService.startTask(taskId)) {
                        log.info("抢占任务失败，任务id{}", taskId);
                        return;
                    }
                    //从minio获取文件
                    File file = mediaFileService.downloadFileFromMinIO(bucket, filePath);
                    if(file == null){
                        log.debug("下载视频出错,任务id:{},bucket:{},objectName:{}", taskId, bucket, filePath);
                        //保存任务处理失败的结果
                        mediaFileProcessService.saveProcessFinishStatus(taskId, "3", fileId, null, "下载视频到本地失败");
                        return;
                    }
                    //转码
                    String video_path = file.getAbsolutePath(); //源avi视频的路径
                    String mp4_name = fileId + ".mp4";//转换后mp4文件的名称
                    File mp4File = null;//转换后mp4文件的路径
                    //先创建一个临时文件，作为转换后的文件
                    try {
                        mp4File = File.createTempFile("minio", ".mp4");
                    } catch (IOException e) {
                        log.debug("创建临时文件异常,{}", e.getMessage());
                        //保存任务处理失败的结果
                        mediaFileProcessService.saveProcessFinishStatus(taskId, "3", fileId, null, "创建临时文件异常");
                        return;
                    }
                    String mp4_path = mp4File.getAbsolutePath();
                    Mp4VideoUtil mp4VideoUtil = new Mp4VideoUtil(ffmpegpath, video_path, mp4_name, mp4_path);
                    String result = mp4VideoUtil.generateMp4();
                    if(!"success".equals(result)){
                        log.debug("视频转码失败,原因:{},bucket:{},objectName:{}",result,bucket,filePath);
                        //保存任务处理失败的结果
                        mediaFileProcessService.saveProcessFinishStatus(taskId, "3", fileId, null, result);
                        return;
                    };
                    //将转码文件存储到minio
                    if(!mediaFileService.addMediaFilesToMinIO(mp4_path, "video/mp4", bucket, filePath)){
                        log.debug("转码视频上传minio失败,taskid:{}", taskId);
                        mediaFileProcessService.saveProcessFinishStatus(taskId, "3", fileId, null, "转码视频上传minio失败");
                        return;
                    }
                    //更新处理结果
                    String url = "/" + bucket + "/" +mediaFileService.getFilePathBymd5(fileId, ".mp4");
                    mediaFileProcessService.saveProcessFinishStatus(taskId,"2",fileId,url,null);
                } finally {
                    //计算器减去1
                    countDownLatch.countDown();
                }
            });
        });
        //阻塞,指定最大限制的等待时间，阻塞最多等待一定的时间后就解除阻塞
        countDownLatch.await(30, TimeUnit.MINUTES);
    }

}
