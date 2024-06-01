package com.xuecheng.base.model;

import lombok.Data;

import javax.validation.constraints.Min;

/**
 * @CLassName :   PageParams
 * @description : 分页请求参数
 * @Date :  2024/5/19 19:26
 * @Created BxSmecta
 */
@Data
public class PageParams {
    //当前页码默认值
    public static final long DEFAULT_PAGE_CURRENT = 1L;
    //每页记录数默认值
    public static final long DEFAULT_PAGE_SIZE = 10L;

    //当前页码
    @Min(value = 1,message = "当前页码不合法",groups = {})
    private  Long pageNo = DEFAULT_PAGE_CURRENT;
    //每页记录数默认值
    @Min(value = 1,message = "当前页码不合法",groups = {})
    private  Long pageSize = DEFAULT_PAGE_SIZE;

    public PageParams() {
    }

    public PageParams(Long pageNo, Long pageSize) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
    }
}
