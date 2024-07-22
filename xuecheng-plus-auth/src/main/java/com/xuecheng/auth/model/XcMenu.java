package com.xuecheng.auth.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author LiBoxing
 * @since 2024-07-04
 */
@Getter
@Setter
@TableName("xc_menu")
public class XcMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /**
     * 菜单编码
     */
    @TableField("code")
    private String code;

    /**
     * 父菜单ID
     */
    @TableField("p_id")
    private String pId;

    /**
     * 名称
     */
    @TableField("menu_name")
    private String menuName;

    /**
     * 请求地址
     */
    @TableField("url")
    private String url;

    /**
     * 是否是菜单
     */
    @TableField("is_menu")
    private String isMenu;

    /**
     * 菜单层级
     */
    @TableField("level")
    private Integer level;

    /**
     * 菜单排序
     */
    @TableField("sort")
    private Integer sort;

    @TableField("status")
    private String status;

    @TableField("icon")
    private String icon;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;


}
