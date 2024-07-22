package com.xuecheng.auth.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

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
@TableName("oauth_refresh_token")
public class OauthRefreshToken implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("token_id")
    private String tokenId;


    @TableField("token")
    private  byte[] token;
    @TableField("authentication")
    private  byte[] authentication;


}
