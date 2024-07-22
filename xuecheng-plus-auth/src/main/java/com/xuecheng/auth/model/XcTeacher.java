package com.xuecheng.auth.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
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
@TableName("xc_teacher")
public class XcTeacher implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /**
     * 用户id
     */
    @TableField("user_id")
    private String userId;

    /**
     * 称呼
     */
    @TableField("name")
    private String name;

    /**
     * 个人简介
     */
    @TableField("intro")
    private String intro;

    /**
     * 个人简历
     */
    @TableField("resume")
    private String resume;

    /**
     * 老师照片
     */
    @TableField("pic")
    private String pic;


}
