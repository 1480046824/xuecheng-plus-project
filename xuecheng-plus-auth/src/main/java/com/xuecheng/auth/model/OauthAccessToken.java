package com.xuecheng.auth.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author LiBoxing
 * @since 2024-07-04
 */
@Data
@TableName("oauth_access_token")
public class OauthAccessToken implements Serializable {

    private static final long serialVersionUID = 11893791273L;

    @TableField("token_id")
    private String tokenId;

    @TableField("token")
    private  byte[] token;

    @TableId("authentication_id")
    private String authenticationId;

    @TableField("user_name")
    private String userName;

    @TableField("client_id")
    private String clientId;

    @TableField("authentication")
    private  byte[] authentication;

    @TableField("refresh_token")
    private String refreshToken;


}
