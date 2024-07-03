package com.xuecheng;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @CLassName :   ContentAppliction
 * @description :
 * @Date :  2024/5/19 21:40
 * @Created BxSmecta
 */
@SpringBootApplication
@MapperScan(value = "com.xuecheng.content.mapper")//mapper包扫描
@EnableDiscoveryClient//服务注册
@EnableFeignClients(basePackages = {"com.xuecheng.base.feign","com.xuecheng.content.feignclient"})//开启远程调用feign
public class ContentAppliction {
    public static void main(String[] args) {
        SpringApplication.run(ContentAppliction.class,args);
    }

}
