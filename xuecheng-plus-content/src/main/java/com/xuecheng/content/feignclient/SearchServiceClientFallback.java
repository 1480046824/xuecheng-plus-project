package com.xuecheng.content.feignclient;

import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.CourseIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/3
 */
@Component
@Slf4j
public class SearchServiceClientFallback implements FallbackFactory<SearchServiceClient>{
    @Override
    public SearchServiceClient create(Throwable throwable) {
        return new SearchServiceClient() {
            @Override
            public RestResponse<Boolean> add(CourseIndex courseIndex) {
                log.error("添加课程索引发生熔断,索引信息:{},熔断异常:{}",courseIndex,throwable.toString(),throwable);
                return RestResponse.validfail("",false);
            }
        };
    }
}
