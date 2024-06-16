package com.xuecheng.media.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.j256.simplemagic.ContentInfo;
import com.j256.simplemagic.ContentInfoUtil;
import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.base.model.RestResponse;
import com.xuecheng.media.mapper.MediaFilesMapper;
import com.xuecheng.media.mapper.MediaProcessMapper;
import com.xuecheng.media.mapper.MinioStorageMapper;
import com.xuecheng.media.model.MediaFiles;
import com.xuecheng.media.model.MediaProcess;
import com.xuecheng.media.model.MinioStorage;
import com.xuecheng.media.model.dto.EditMediaFileDto;
import com.xuecheng.media.model.dto.QueryMediaParamsDto;
import com.xuecheng.media.model.dto.UploadFileParamsDto;
import com.xuecheng.media.model.dto.UploadFileResultDto;
import com.xuecheng.media.service.MediaFilesService;
import io.minio.*;
import io.minio.messages.DeleteError;
import io.minio.messages.DeleteObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 媒资信息 服务实现类
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
@Service
@RefreshScope//开启动态刷新
@Slf4j
public class MediaFilesServiceImpl extends ServiceImpl<MediaFilesMapper, MediaFiles> implements MediaFilesService {

    @Autowired
    private MinioStorageMapper minioStorageMapper;
    @Autowired
    private MediaProcessMapper mediaProcessMapper;
    @Autowired
    private MediaFilesService currentProxy;
    @Autowired
    MinioClient minioClient;
    @Autowired
    private MediaFilesMapper mediaFilesMapper;
    //存储普通文件
    @Value("${minio.bucket.files}")
    public String bucket_mediafiles;
    //存储视频
    @Value("${minio.bucket.videofiles}")
    public String bucket_video;


    @Override
    public PageResult<MediaFiles> queryList(Long companyId, PageParams pageParams, QueryMediaParamsDto queryMediaParamsDto) {
        //构建查询条件
        LambdaQueryWrapper<MediaFiles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(companyId!= null,MediaFiles::getCompanyId, companyId);
        queryWrapper.eq(queryMediaParamsDto.getAuditStatus() != null, MediaFiles::getAuditStatus, queryMediaParamsDto.getAuditStatus());
        queryWrapper.like(queryMediaParamsDto.getFilename() != null, MediaFiles::getFilename, queryMediaParamsDto.getFilename());
        queryWrapper.eq(queryMediaParamsDto.getFileType() != null, MediaFiles::getFileType, queryMediaParamsDto.getFileType());
        //分页查询
        Page<MediaFiles> page = mediaFilesMapper.selectPage(new Page<>(pageParams.getPageNo(), pageParams.getPageSize()), queryWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal(), page.getCurrent(), page.getSize());
    }

    @Override
    public UploadFileResultDto uploadFile(Long companyId, UploadFileParamsDto uploadFileParamsDto, String localFilePath, String objectName) {
        //文件名
        String filename = uploadFileParamsDto.getFilename();
        //先得到扩展名
        String extension = filename.substring(filename.lastIndexOf("."));
        //得到mimeType
        String mimeType = getMimeType(extension);
        //子目录
        String defaultFolderPath = getDefaultFolderPath();
        //文件的md5值
        String fileMd5 = getFileMd5(new File(localFilePath));
        if (StringUtils.isEmpty(objectName)) {
            objectName = defaultFolderPath + fileMd5 + extension;
        }
        //上传文件到minio
        boolean result = addMediaFilesToMinIO(localFilePath, mimeType, bucket_mediafiles, objectName);
        //保存媒资信息到数据库
        MediaFiles mediaFiles = currentProxy.addMediaFilesToDb(companyId, fileMd5, uploadFileParamsDto, bucket_mediafiles, objectName);
        if(!result || mediaFiles == null){
            XueChengPlusException.cast("上传文件失败");
        }
        //准备返回的对象
        UploadFileResultDto uploadFileResultDto = new UploadFileResultDto();
        BeanUtils.copyProperties(mediaFiles,uploadFileResultDto);
        //向minio_storage添加文件上传记录并记录文件完成时间
        MinioStorage minioStorage = new MinioStorage();
        minioStorage.setCreateDate(LocalDateTime.now())
                .setFinishDate(LocalDateTime.now())
                .setBucket(bucket_mediafiles)
                .setFileId(fileMd5)
                .setFilePath(objectName);
        saveMinioStorage(minioStorage);
        return uploadFileResultDto;
    }

    @Override
    public RestResponse<Boolean> checkFile(String fileMd5) {
        //判断数据库是否存在文件
        MediaFiles mediaFiles = mediaFilesMapper.selectById(fileMd5);
        if (mediaFiles == null) {
            return RestResponse.success(false);
        }
        //判断minio中是否存在文件
        GetObjectArgs getObjectArgs = GetObjectArgs.builder()
                .bucket(mediaFiles.getBucket())
                .object(mediaFiles.getFilePath())
                .build();
        try {
            InputStream response = minioClient.getObject(getObjectArgs);
            if (response == null) {
                return RestResponse.success(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("从minio获取文件失败,bucket:{},objectName:{},message:{}", mediaFiles.getBucket(), mediaFiles.getFilePath(), e.getMessage());
            return RestResponse.success(false);
        }
        return RestResponse.success(true);
    }

    @Override
    public RestResponse<Boolean> checkChunk(String fileMd5, int chunk) {
        String chunkFileFolderPath = getChunkFileFolderPath(fileMd5) + chunk;
        GetObjectArgs getObjectArgs = GetObjectArgs.builder()
                .object(chunkFileFolderPath)
                .bucket(bucket_video)
                .build();
        try {
            InputStream response = minioClient.getObject(getObjectArgs);
            if (response == null) {
                return RestResponse.success(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("从minio获取文件失败,bucket:{},objectName:{},message:{}", bucket_video, chunkFileFolderPath, e.getMessage());
            return RestResponse.success(false);
        }
        return RestResponse.success(true);
    }

    @Override
    public RestResponse uploadChunk(String fileMd5, int chunk, String absolutePath) {
        //向minio上传分块文件
        String chunkFileFolderPath = getChunkFileFolderPath(fileMd5) + chunk;
        String mimeType = getMimeType(null);
        if (!addMediaFilesToMinIO(absolutePath, mimeType, bucket_video, chunkFileFolderPath)) {
            return RestResponse.validfail("上传文件失败", false);
        }
        //向minio_storage添加文件上传记录
        MinioStorage minioStorage = new MinioStorage();
        minioStorage.setCreateDate(LocalDateTime.now())
                .setBucket(bucket_mediafiles)
                .setFileId(fileMd5)
                .setFilePath(chunkFileFolderPath);
        saveMinioStorage(minioStorage);
        return RestResponse.success(true);
    }

    private boolean saveMinioStorage(MinioStorage minioStorage) {
        if(StringUtils.isEmpty(minioStorage.getFileId())){
            log.debug("向minio存储记录表添加数据时fildId不能为空");
            return false;
        }
        LambdaQueryWrapper<MinioStorage> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MinioStorage::getFileId,minioStorage.getFileId());
        MinioStorage selectOne = minioStorageMapper.selectOne(queryWrapper);
        if(selectOne == null){
            //向minio_storage添加数据
            minioStorageMapper.insert(minioStorage);
        }else{
            //向minio_storage修改数据
            LambdaUpdateWrapper<MinioStorage> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(MinioStorage::getId,selectOne.getId());
            minioStorageMapper.update(minioStorage,updateWrapper);
        }
        return true;
    }

    @Override
    public RestResponse mergechunks(Long companyId, String fileMd5, int chunkTotal, UploadFileParamsDto uploadFileParamsDto) {
        //找到所有分块文件
        String chunkFileFolderPath = getChunkFileFolderPath(fileMd5);//分块文件所在目录
        List<ComposeSource> collect = Stream.iterate(0, i -> ++i).limit(chunkTotal).map(i -> ComposeSource.builder().bucket(bucket_video).object(chunkFileFolderPath + i).build()).collect(Collectors.toList());
        //合并分块文件
        String filename = uploadFileParamsDto.getFilename();//源文件名称
        String extension = filename.substring(filename.indexOf("."));
        String filePathBymd5 = getFilePathBymd5(fileMd5, extension);//合并后文件的objectname
        ComposeObjectArgs composeObjectArgs = ComposeObjectArgs.builder()
                .sources(collect)
                .bucket(bucket_video)
                .object(filePathBymd5)
                .build();
        try {
            minioClient.composeObject(composeObjectArgs);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("合并文件出错bucket{},objectName{}", bucket_video, filePathBymd5);
        }
        //校验合并文件
        File file = downloadFileFromMinIO(bucket_video, filePathBymd5);
        String mergeFileMd5 = getFileMd5(file);
        if (!fileMd5.equals(mergeFileMd5)) {
            return RestResponse.validfail("文件检验失败", false);
        }
        //合并文件入库
        uploadFileParamsDto.setFileSize(file.length());
        MediaFiles mediaFiles = currentProxy.addMediaFilesToDb(companyId, mergeFileMd5, uploadFileParamsDto, bucket_video, filePathBymd5);
        if (mediaFiles == null) {
            return RestResponse.validfail("文件入库失败", false);
        }
        //添加待处理视频
        addWaitingTask(mediaFiles);
        //清理分块文件
        clearChunkFiles(chunkFileFolderPath, chunkTotal);
        //向minio_storage记录文件完成时间
        MinioStorage minioStorage = new MinioStorage();
        minioStorage.setFileId(fileMd5)
                .setFilePath(filePathBymd5)
                .setFinishDate(LocalDateTime.now());
        saveMinioStorage(minioStorage);
        return RestResponse.success("合并文件成功");
    }

    //添加待处理任务
    private void addWaitingTask(MediaFiles mediaFiles) {
        //获取文件名
        String filename = mediaFiles.getFilename();
        //获取后缀名
        String exension = filename.substring(filename.lastIndexOf("."));
        String mimeType = getMimeType(exension);
        //如果是avi视频添加到视频待处理表
        if ("video/x-msvideo".equals(mimeType)) {
            MediaProcess mediaProcess = new MediaProcess();
            BeanUtils.copyProperties(mediaFiles, mediaProcess);
            mediaProcess.setStatus("1");
            if (mediaProcessMapper.insert(mediaProcess) < 1) {
                XueChengPlusException.cast("保存视频到待处理表失败");
            }
        }
    }

    //清理分块文件
    private void clearChunkFiles(String chunkFileFolderPath, int chunkTotal) {
        Iterable<DeleteObject> collect = Stream.iterate(0, i -> ++i).limit(chunkTotal).map(i -> new DeleteObject(chunkFileFolderPath + i)).collect(Collectors.toList());
        RemoveObjectsArgs removeObjectsArgs = RemoveObjectsArgs.builder()
                .objects(collect)
                .bucket(bucket_video)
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

    /**
    *   下载文件
    * @param bucket 桶
	* @param filePath 子目录
    * @return java.io.File
    */
    public File downloadFileFromMinIO(String bucket, String filePath) {
        //临时文件
        File minioFile = null;
        FileOutputStream outputStream = null;
        GetObjectArgs getObjectArgs = GetObjectArgs.builder()
                .bucket(bucket)
                .object(filePath)
                .build();
        try {
            InputStream stream = minioClient.getObject(getObjectArgs);
            //创建临时文件
            minioFile = File.createTempFile("minio", ".merge");
            outputStream = new FileOutputStream(minioFile);
            IOUtils.copy(stream, outputStream);
            return minioFile;
        } catch (Exception e) {
            e.printStackTrace();
            log.error("从minio获取文件失败,bucket:{},objectName:{},message:{}", bucket, filePath, e.getMessage());
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    /**
     * 上传文件到minio
     *
     * @param localFilePath 临时本地文件路径
     * @param mimeType      媒体类型
     * @param bucket        桶
     * @param objectName    对象名
     * @return boolean
     */
    public boolean addMediaFilesToMinIO(String localFilePath, String mimeType, String bucket, String objectName) {
        try {
            UploadObjectArgs uploadObjectArgs = UploadObjectArgs.builder()
                    .bucket(bucket)
                    .filename(localFilePath)
                    .object(objectName)
                    .contentType(mimeType)
                    .build();
            minioClient.uploadObject(uploadObjectArgs);
            log.debug("上传文件到minio成功,bucket:{},objectName:{}", bucket, objectName);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            log.error("上传文件出错,bucket:{},objectName:{},错误信息:{}", bucket, objectName, e.getMessage());
        }
        return false;
    }

    @Override
    @Transactional
    public MediaFiles addMediaFilesToDb(Long companyId, String fileMd5, UploadFileParamsDto uploadFileParamsDto, String bucket, String objectName) {
        MediaFiles mediaFiles = mediaFilesMapper.selectById(fileMd5);
        if (mediaFiles == null) {
            mediaFiles = new MediaFiles()
                    .setFileId(fileMd5)
                    .setCompanyId(companyId)
                    .setFilename(uploadFileParamsDto.getFilename())
                    .setFileType(uploadFileParamsDto.getFileType())
                    .setFileId(fileMd5)
                    .setBucket(bucket)
                    .setUrl("/" + bucket + "/" + objectName)
                    .setFilePath(objectName)
                    .setStatus("1")
                    .setAuditStatus("002003");
            int insert = mediaFilesMapper.insert(mediaFiles);
            if (insert <= 0) {
                log.debug("向数据库保存文件失败,bucket:{},objectName:{}", bucket, objectName);
                return null;
            }
            return mediaFiles;
        }
        return mediaFiles;
    }

    @Override
    public void editMediaFiles(EditMediaFileDto editMediaFileDto) {
        if(mediaFilesMapper.updateById(editMediaFileDto) < 1){
            XueChengPlusException.cast("媒资信息修改失败");
        }
    }


    /**
     * 根据扩展名取出mimeType
     *
     * @param extension 扩展名
     * @return java.lang.String
     */
    private String getMimeType(String extension) {
        if (extension == null) {
            extension = "";
        }
        //根据扩展名取出mimeType
        ContentInfo extensionMatch = ContentInfoUtil.findExtensionMatch(extension);
        String mimeType = MediaType.APPLICATION_OCTET_STREAM_VALUE;//通用mimeType，字节流
        if (extensionMatch != null) {
            mimeType = extensionMatch.getMimeType();
        }
        return mimeType;
    }

    //获取文件默认存储目录路径 年/月/日/
    public String getDefaultFolderPath() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String folder = sdf.format(new Date()).replace("-", "/") + "/";
        return folder;
    }

    //获取分块文件存储目录路径   md5(0,1)/md5(1,2)/fileMd5/'chunk'/
    public String getChunkFileFolderPath(String fileMd5) {
        return fileMd5.substring(0, 1) + "/" + fileMd5.substring(1, 2) + "/" + fileMd5 + "/" + "chunk" + "/";
    }

    //获取合并文件objectName  md5(0,1)/md5(1,2)/fileMd5/fileMd5.fileExt
    public String getFilePathBymd5(String fileMd5, String fileExt) {
        return fileMd5.substring(0, 1) + "/" + fileMd5.substring(1, 2) + "/" + fileMd5 + "/" + fileMd5 + fileExt;
    }

    //获取文件的md5
    private String getFileMd5(File file) {
        try (FileInputStream fileInputStream = new FileInputStream(file)) {
            String fileMd5 = DigestUtils.md5Hex(fileInputStream);
            return fileMd5;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
