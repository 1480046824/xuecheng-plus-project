package com.xuecheng;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @CLassName :   ContentAppliction
 * @description :
 * @Date :  2024/5/19 21:40
 * @Created BxSmecta
 */
@SpringBootApplication
@EnableDiscoveryClient//服务注册
public class ContentAppliction {
    public static void main(String[] args) {
        SpringApplication.run(ContentAppliction.class,args);
    }

}
