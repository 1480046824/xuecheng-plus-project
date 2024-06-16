package com.xuecheng.media.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.base.model.RestResponse;
import com.xuecheng.media.model.MediaFiles;
import com.xuecheng.media.model.dto.EditMediaFileDto;
import com.xuecheng.media.model.dto.QueryMediaParamsDto;
import com.xuecheng.media.model.dto.UploadFileParamsDto;
import com.xuecheng.media.model.dto.UploadFileResultDto;

/**
 * <p>
 * 媒资信息 服务类
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
public interface MediaFilesService extends IService<MediaFiles> {

    /**
    *   查询媒资信息
    * @param companyId 机构id
	* @param pageParams 分页请求参数
	* @param queryMediaParamsDto 媒资请求参数
    * @return com.xuecheng.base.model.PageResult<com.xuecheng.media.model.MediaFiles>
    */
    PageResult<MediaFiles> queryList(Long companyId ,PageParams pageParams, QueryMediaParamsDto queryMediaParamsDto);
    /**
    *   上传图片
    * @param companyId 机构id
	* @param uploadFileParamsDto 上传文件请求参数dto
	* @param localFilePath 本地临时文件路径
	* @param objectName 对象名 放在子目录下
    * @return com.xuecheng.media.model.dto.UploadFileResultDto
    */
    UploadFileResultDto uploadFile(Long companyId, UploadFileParamsDto uploadFileParamsDto, String localFilePath, String objectName);

    /**
     * 文件上传前检查文件
     * @param fileMd5 文件md5值
     * @return com.xuecheng.base.model.RestResponse<java.lang.Boolean>
     */
    RestResponse<Boolean> checkFile(String fileMd5);
    /**
     * 分块文件上传前检查分块
     * @param fileMd5 文件md5
     * @param chunk 当前分块数
     * @return com.xuecheng.base.model.RestResponse<java.lang.Boolean>
     */
    RestResponse<Boolean> checkChunk(String fileMd5, int chunk);

    /**
    *上传分块文件
    * @param fileMd5 合并文件md5
	* @param chunk 当前分块数
	* @param absolutePath 临时文件路径;
    * @return com.xuecheng.base.model.RestResponse
    */
    RestResponse uploadChunk(String fileMd5, int chunk, String absolutePath);

    /**
    *   合并分块文件
    * @param companyId 机构id
	* @param fileMd5 文件md5
	* @param chunkTotal 分块总数
	* @param uploadFileParamsDto 上传文件请求参数dto
    * @return com.xuecheng.base.model.RestResponse
    */
    RestResponse mergechunks(Long companyId, String fileMd5, int chunkTotal, UploadFileParamsDto uploadFileParamsDto);

    /**
    * 添加媒资信息到数据库
    * @param companyId 机构id
	* @param fileMd5 文件md5值
	* @param uploadFileParamsDto 上传文件请求参数
	* @param bucket 桶
	* @param objectName 对象名 放在子目录下
    * @return com.xuecheng.media.model.MediaFiles
    */
    MediaFiles addMediaFilesToDb(Long companyId, String fileMd5, UploadFileParamsDto uploadFileParamsDto, String bucket, String objectName);

    /**
     * 修改媒资信息
     * @param editMediaFileDto 修改媒资信息dto
    * @return void
    */
    void editMediaFiles(EditMediaFileDto editMediaFileDto);

}
