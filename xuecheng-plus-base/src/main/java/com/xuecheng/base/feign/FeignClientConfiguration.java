package com.xuecheng.base.feign;

import feign.Logger;
import org.springframework.context.annotation.Bean;

/**
 * <p>
 *  openfeign配置类
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/6
 */
//@Configuration
public class  FeignClientConfiguration {
    // NONE：默认的，不显示任何⽇志----性能最好
    // BASIC：仅记录请求⽅法、URL、响应状态码以及执⾏时间----⽣产问题追踪
    // HEADERS：在BASIC级别的基础上，记录请求和响应的header
    // FULL：记录请求和响应的header、body和元数据----适⽤于开发及测试环境定位问题
    //Feign的日志级别
    @Bean
    public Logger.Level feignLevel() {
        return Logger.Level.FULL;
    }
}
