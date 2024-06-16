package com.xuecheng.media.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xuecheng.media.mapper.MinioStorageMapper;
import com.xuecheng.media.model.MinioStorage;
import com.xuecheng.media.service.MinioStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/16
 */
@Service
public class MinioStorageServiceImpl implements MinioStorageService {
    @Autowired
    private MinioStorageMapper minioStorageMapper;

    @Override
    public List<MinioStorage> queryTimeOutUpdateVideo() {
        LambdaQueryWrapper<MinioStorage> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.lt(MinioStorage::getCreateDate, LocalDateTime.now().minusMinutes(30));
        return minioStorageMapper.selectList(queryWrapper);
    }
}
