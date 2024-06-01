package com.xuecheng.content.model;

/**
 * @CLassName :   CourseCategory
 * @description : 课程分类
 * @Date :  2024/5/20 23:03
 * @Created BxSmecta
 */

import lombok.Data;

@Data
public class CourseCategory {
    /**
     * 主键
     */
    private String id;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 分类标签默认和名称一样
     */
    private String label;

    /**
     * 父结点id（第一级的父节点是0，自关联字段id）
     */
    private String parentid;

    /**
     * 是否显示
     */
    private Integer isShow;

    /**
     * 排序字段
     */
    private Integer orderby;

    /**
     * 是否叶子
     */
    private Integer isLeaf;
}
