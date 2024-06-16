package com.xuecheng.media.service.jobhandler;

import com.xuecheng.media.model.MinioStorage;
import com.xuecheng.media.service.MinioStorageService;
import com.xuecheng.media.service.impl.MediaFilesServiceImpl;
import com.xxl.job.core.handler.annotation.XxlJob;
import io.minio.MinioClient;
import io.minio.RemoveObjectsArgs;
import io.minio.Result;
import io.minio.messages.DeleteError;
import io.minio.messages.DeleteObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * minio上传超时任务补偿机制
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/5
 */
@Slf4j
@Component
@RefreshScope//开启动态刷新
public class MinioTimeoutProcessTask {

    @Autowired
    private MediaFilesServiceImpl mediaFilesService;
    @Autowired
    private MinioStorageService minioStorageService;
    @Autowired
    private MinioClient minioClient;

    /**
     * 视频处理任务 TODo 未经过测试
     */
    @XxlJob("MinioTimeoutProcessHandler")
    public void MinioTimeoutProcessHandler() throws Exception {
        //查找所有minio上传超时视频
        List<MinioStorage> minioStorages = minioStorageService.queryTimeOutUpdateVideo();
        //清除所有超时视频
        clearFiles(minioStorages);
    }

    //清理分块文件
    private void clearFiles(List<MinioStorage> minioStorages) {
        List<DeleteObject> deleteObjects = minioStorages.stream().map(minioStorage -> new DeleteObject(minioStorage.getFilename())).collect(Collectors.toList());
        RemoveObjectsArgs removeObjectsArgs = RemoveObjectsArgs.builder()
                .objects(deleteObjects)
                .bucket(mediaFilesService.bucket_mediafiles)
                .build();
        Iterable<Result<DeleteError>> results = minioClient.removeObjects(removeObjectsArgs);
        //要想真正删除
        results.forEach(f -> {
            try {
                DeleteError deleteError = f.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

}
