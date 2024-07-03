package com.xuecheng.base.feign;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "courseModeration-service",url = "http://localhost:8070/course",configuration = FeignClientConfiguration.class ,fallback = VideoModerationServiceFallback.class)
public interface CourseModerationService {
    @GetMapping("/videoModeration")
    String courseModeration(@RequestParam Long id);
}
