package com.xuecheng.base.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @CLassName :   PageResult
 * @description : 分页返回结果类
 * @Date :  2024/5/19 19:34
 * @Created BxSmecta
 */
@Data
@Accessors(chain = true) //开启链式编程
public class PageResult<T> {
    // 数据列表
    private List<T> items;

    //总记录数
    private long counts;

    //当前页码
    private long page;

    //每页记录数
    private long pageSize;

    public PageResult() {
    }

    public PageResult(List<T> items, long counts, long page, long pageSize) {
        this.items = items;
        this.counts = counts;
        this.page = page;
        this.pageSize = pageSize;
    }
}
