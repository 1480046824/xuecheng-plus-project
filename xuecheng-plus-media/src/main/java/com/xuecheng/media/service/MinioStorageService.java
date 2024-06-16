package com.xuecheng.media.service;

import com.xuecheng.media.model.MinioStorage;

import java.util.List;

public interface MinioStorageService {
    /**
    * 查找所有minio上传超时视频
    * @param
    * @return java.util.List<com.xuecheng.media.model.MinioStorage>
    */
    List<MinioStorage> queryTimeOutUpdateVideo();
}
