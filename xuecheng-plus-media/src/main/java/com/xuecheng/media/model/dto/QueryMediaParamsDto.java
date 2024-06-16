package com.xuecheng.media.model.dto;

import lombok.Data;

/**
 * <p>
 * 媒资文件查询请求模型类
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/2
 */
@Data
public class QueryMediaParamsDto {
//    @ApiModelProperty("媒资文件名称")
    private String filename;
//    @ApiModelProperty("媒资类型")
    private String fileType;
//    @ApiModelProperty("审核状态")
    private String auditStatus;
}
