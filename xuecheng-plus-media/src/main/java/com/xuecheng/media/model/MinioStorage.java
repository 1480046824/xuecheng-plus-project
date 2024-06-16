package com.xuecheng.media.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 *  minio存储记录表
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/14
 */
@Data
@TableName("minio_storage")
@Accessors(chain = true)
public class MinioStorage {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 文件标识
     */
    @TableField("file_id")
    private String fileId;

    /**
     * 文件名称
     */
    @TableField("filename")
    private String filename;

    /**
     * 存储桶
     */
    @TableField("bucket")
    private String bucket;

    /**
     * 存储路径
     */
    @TableField("file_path")
    private String filePath;
    /**
     * 上传时间
     */
    @TableField("create_date")
    private LocalDateTime createDate;


    /**
     * 完成时间
     */
    @TableField("finish_date")
    private LocalDateTime finishDate;

    /**
     * 状态,1:上传成功，0:上传中
     */
    @TableField("status")
    private String status;
}
