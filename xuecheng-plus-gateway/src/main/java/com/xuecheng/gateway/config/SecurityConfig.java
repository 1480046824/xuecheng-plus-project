package com.xuecheng.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

/**
 * <p>
 *安全管理配置
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/5
 */
@EnableWebFluxSecurity//启用Spring Security的WebFlux支持
@Configuration
public class SecurityConfig {
    //安全拦截配置
    @Bean
    public SecurityWebFilterChain webFluxSecurityFilterChain(ServerHttpSecurity http) {

        return http.authorizeExchange()
                .pathMatchers("/**").permitAll()//配置匹配所有路径的请求都被允许访问,不需要任何身份验证
                .anyExchange().authenticated()
                .and().csrf().disable().build();//禁用CSRF保护
    }
}
