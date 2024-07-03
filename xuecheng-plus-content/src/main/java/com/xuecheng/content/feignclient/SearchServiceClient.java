package com.xuecheng.content.feignclient;

import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.CourseIndex;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "search",fallbackFactory = MediaServiceClientFallback.class)
public interface SearchServiceClient {

    @PostMapping("/search/index/course")
    RestResponse<Boolean> add(@RequestBody CourseIndex courseIndex);
}
