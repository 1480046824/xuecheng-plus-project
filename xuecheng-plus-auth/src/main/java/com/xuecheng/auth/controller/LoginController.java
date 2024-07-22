package com.xuecheng.auth.controller;

import com.xuecheng.base.model.RestResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/4
 */
@RestController
@RequestMapping("/auth")
public class LoginController {
    @GetMapping
    @PreAuthorize("hasAuthority('xc_teachmanager_course_list')")//拥有
    public RestResponse<Boolean> login(){
    return RestResponse.success(true);
}

}
