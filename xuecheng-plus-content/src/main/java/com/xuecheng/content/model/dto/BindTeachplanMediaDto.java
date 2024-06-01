package com.xuecheng.content.model.dto;

import lombok.Data;

/**
 * @CLassName :   BindTeachplanMediaDto
 * @description : 教学计划-媒资绑定DTO
 * @Date :  2024/5/22 22:53
 * @Created BxSmecta
 */
@Data
public class BindTeachplanMediaDto {
    //"媒资文件id", required = true)
    private String mediaId;

    //"媒资文件名称", required = true)
    private String fileName;

    // "课程计划标识", required = true)
    private Long teachplanId;
}
