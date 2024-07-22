package com.xuecheng.auth.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/13
 */
@FeignClient(value = "checkcode",fallbackFactory = CheckCodeClientFactory.class)
public interface CheckCodeClient {

    @PostMapping(value = "/checkcode/verify")
    Boolean  verify(String key, String code);
}
