package com.xuecheng.media.controller;

import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.base.model.RestResponse;
import com.xuecheng.media.model.MediaFiles;
import com.xuecheng.media.model.dto.EditMediaFileDto;
import com.xuecheng.media.model.dto.QueryMediaParamsDto;
import com.xuecheng.media.model.dto.UploadFileParamsDto;
import com.xuecheng.media.model.dto.UploadFileResultDto;
import com.xuecheng.media.service.MediaFilesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * <p>
 * 媒资信息 前端控制器
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
@RestController
@RequestMapping("/mediaFiles")
public class MediaFilesController {
    @Autowired
    MediaFilesService mediaFileService;

    /**
    *   媒资列表查询接口
    * @param pageParams 分页请求参数
	* @param queryMediaParamsDto 查询媒资请求参数
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.media.model.MediaFiles>
    */
    @PostMapping("/list")
    public RestResponse<PageResult<MediaFiles>> queryList(@Validated PageParams pageParams, @RequestBody(required = false) QueryMediaParamsDto queryMediaParamsDto){
        Long companyId = 1232141425L;
        return RestResponse.success(mediaFileService.queryList(companyId,pageParams,queryMediaParamsDto));
    }

    /**
    *  上传图片
    * @param filedata 图片
	* @param objectName 对象名
    * @return com.xuecheng.media.model.dto.UploadFileResultDto
    */
    @RequestMapping(value = "/upload/coursefile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public RestResponse<UploadFileResultDto> upload(@RequestPart("filedata") MultipartFile filedata, @RequestParam(value = "objectName",required = false) String objectName) throws IOException {
        Long companyId = 1232141425L;
        //准备上传文件的信息
        UploadFileParamsDto uploadFileParamsDto = new UploadFileParamsDto();
        //原始文件名称
        uploadFileParamsDto.setFilename(filedata.getOriginalFilename());
        //文件大小
        uploadFileParamsDto.setFileSize(filedata.getSize());
        //文件类型
        uploadFileParamsDto.setFileType("001001");
        //创建一个临时文件
        File tempFile = File.createTempFile("minio", ".temp");
        filedata.transferTo(tempFile);
        //文件路径
        String localFilePath = tempFile.getAbsolutePath();
        UploadFileResultDto uploadFileResultDto = mediaFileService.uploadFile(companyId, uploadFileParamsDto, localFilePath, objectName);
        return RestResponse.success(uploadFileResultDto);
    }

    /**
    * 文件上传前检查文件
    * @param fileMd5 文件md5值
    * @return com.xuecheng.base.model.RestResponse<java.lang.Boolean>
    */
    @GetMapping("/upload/checkfile")
    public RestResponse<Boolean> checkFile(@RequestParam("fileMd5") String fileMd5) throws Exception {
        RestResponse<Boolean> restResponse = mediaFileService.checkFile(fileMd5);
        return restResponse;
    }

    /**
    * 分块文件上传前检查分块
    * @param fileMd5 文件md5
	* @param chunk 当前分块数
    * @return com.xuecheng.base.model.RestResponse<java.lang.Boolean>
    */
    @GetMapping("/upload/checkchunk")
    public RestResponse<Boolean> checkChunk(@RequestParam("fileMd5") String fileMd5, @RequestParam("chunk") int chunk) {
        RestResponse<Boolean> restResponse = mediaFileService.checkChunk(fileMd5, chunk);
        return restResponse;
    }
    /**
    *   上传分块文件
    * @param file 分块文件
	* @param fileMd5  合并文件md5
	* @param chunk 当前分块数
    * @return com.xuecheng.base.model.RestResponse
    */
    @PostMapping("/upload/uploadchunk")
    public RestResponse uploadChunk(@RequestParam("file") MultipartFile file, @RequestParam("fileMd5") String fileMd5, @RequestParam("chunk") int chunk) throws IOException {
        File tempFile = File.createTempFile("minio", ".temp");
        file.transferTo(tempFile);
        RestResponse restResponse = mediaFileService.uploadChunk(fileMd5, chunk, tempFile.getAbsolutePath());
        return restResponse;
    }

    /**
    * 合并分块文件
    * @param fileMd5 合并文件md5
	* @param fileName 文件名称
	* @param chunkTotal 分块总数
    * @return com.xuecheng.base.model.RestResponse
    */
    @PostMapping("/upload/mergechunks")
    public RestResponse mergeChunks(@RequestParam("fileMd5") String fileMd5, @RequestParam("fileName") String fileName, @RequestParam("chunkTotal") int chunkTotal) {
        Long companyId = 1232141425L;
        UploadFileParamsDto uploadFileParamsDto = new UploadFileParamsDto();
        uploadFileParamsDto.setFilename(fileName);
        uploadFileParamsDto.setFileType("001002");
        uploadFileParamsDto.setTags("视频文件");
        RestResponse response = mediaFileService.mergechunks(companyId, fileMd5, chunkTotal, uploadFileParamsDto);
        return response;
    }

    /**
    * 修改媒资信息
    * @param editMediaFileDto 修改媒资信息dto
    * @return com.xuecheng.base.model.RestResponse
    */
    @PutMapping("/edit")
    public RestResponse editMediaFiles(@RequestBody EditMediaFileDto editMediaFileDto){
        mediaFileService.editMediaFiles(editMediaFileDto);
        return RestResponse.success(null);
    }
}
