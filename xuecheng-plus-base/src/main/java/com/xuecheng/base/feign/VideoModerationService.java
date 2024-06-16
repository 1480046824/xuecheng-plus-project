package com.xuecheng.base.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 通过鉴黄接口(https://www.aliyun.com/product/lvwang?spm=5176.19720258.J_3207526240.51.e93976f4rSq796 审核视频
 *
 */

@FeignClient(name = "videoModeration-service",url = "http://localhost:8070/course",configuration = FeignClientConfiguration.class ,fallback = VideoModerationServiceFallback.class)
public interface VideoModerationService {
    @GetMapping("/videoModeration")
    String videoModeration(@RequestParam Long id);
}
