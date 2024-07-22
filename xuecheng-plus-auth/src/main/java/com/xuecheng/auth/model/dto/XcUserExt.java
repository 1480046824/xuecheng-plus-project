package com.xuecheng.auth.model.dto;

import com.xuecheng.auth.model.XcUser;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/5
 */
@Data
public class XcUserExt extends XcUser {
    //用户权限
    List<String> permissions = new ArrayList<>();
}
