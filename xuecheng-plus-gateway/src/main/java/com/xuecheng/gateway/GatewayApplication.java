package com.xuecheng.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @CLassName :   GatewayApplication
 * @description :
 * @Date :  2024/5/24 23:23
 * @Created BxSmecta
 */
@SpringBootApplication
@EnableDiscoveryClient//服务注册
public class GatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class,args);
    }
}
