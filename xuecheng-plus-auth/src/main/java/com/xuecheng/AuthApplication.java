package com.xuecheng;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.OkHttp3ClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/4
 */
@SpringBootApplication
//@MapperScan("com.xuecheng.auth.mapper")
@EnableDiscoveryClient//开启服务注册
@EnableFeignClients(basePackages = {"com.xuecheng.base.feign","com.xuecheng.auth.feignclient"})//开启远程调用feign
public class AuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class,args);
    }

    @Bean
    RestTemplate restTemplate(){
        RestTemplate restTemplate = new RestTemplate(new OkHttp3ClientHttpRequestFactory());
        return  restTemplate;
    }
}
